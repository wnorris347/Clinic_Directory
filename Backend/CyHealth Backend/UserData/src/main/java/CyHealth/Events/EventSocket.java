package CyHealth.Events;

import CyHealth.Notifications.NotificationMessage;
import CyHealth.Notifications.NotificationMessageRepository;
import CyHealth.Users.User;
import CyHealth.Users.UserRepository;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.gilecode.reflection.ReflectionAccessUtils;
import com.gilecode.reflection.ReflectionAccessor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Will Norris
 *
 */

@Controller
@ServerEndpoint(value = "/patient/{id}/events")
public class EventSocket {

    private static EventRepository eventRepo;
    private static UserRepository userRepo;
    private static UserInfoRepository userInfoRepo;

    private static NotificationMessageRepository notifyRepo;
    @Autowired
    public void setNotificationRepository(NotificationMessageRepository repo){notifyRepo = repo;}
    @Autowired
    public void setEventRepository(EventRepository repo){eventRepo = repo;}

    @Autowired
    public void setUserRepository(UserRepository repo){userRepo = repo;}

    @Autowired
    public void setUserInfoRepository(UserInfoRepository repo){userInfoRepo = repo;}

    private static Map<Session, User> sessionUserMap = new Hashtable<>();
    private static Map<User, Session> userSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(EventSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("id") String id) throws IOException{

        int userId = Integer.parseInt(id);
        User user = userRepo.findById(userId);


        logger.info("Entered into Open");

        sessionUserMap.put(session, user);
        userSessionMap.put(user, session);

        sendEventsToUser(user, user.getUserInfo().getEvents());
    }

    @OnMessage
    public void onMessage(Session session, String message) throws JsonProcessingException {
        logger.info("Entered into Message: Got Message:" + message);

//        Gson gson = new Gson();
//        Event event = gson.fromJson(message, Event.class);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Event event = mapper.readValue(message, Event.class);

        for(int i = 0; i < event.getAttendeeIds().size(); i++) {
            userRepo.findById(event.getAttendeeIds().get(i)).ifPresent(user -> event.addAttendee(user.getUserInfo()));
        }
        eventRepo.save(event);

        for(int i = 0; i < event.getAttendeeIds().size(); i++){
            userRepo.findById(event.getAttendeeIds().get(i)).ifPresent(user -> {
                user.getUserInfo().addEvent(event);
                userInfoRepo.save(user.getUserInfo());
            });
        }

        if(event.getAttendeeIds().contains(sessionUserMap.get(session).getId())){
            User user = sessionUserMap.remove(session);
            userSessionMap.remove(user);

            sessionUserMap.put(session, userRepo.findById(user.getId()));
            userSessionMap.put(userRepo.findById(user.getId()), session);
        }

        if(event.getName().toLowerCase().contains("appointment") && sessionUserMap.get(session).getUserInfo().getUserType() == UserType.PATIENT){
            event.setEventStatus(EventStatus.PENDING);
        }else{
            event.setEventStatus(EventStatus.APPROVED);
        }
        eventRepo.save(event);


        sendEventsToUser(sessionUserMap.get(session), sessionUserMap.get(session).getUserInfo().getEvents());

        //code from the onMeesage method in Notification.java
        User patient = new User();

        if (event.getName().toLowerCase().contains("appointment")) {
            for (int i = 0; i < event.getAttendeeIds().size(); i++) {
                if (userRepo.findById((int) event.getAttendeeIds().get(i)).getUserInfo().getUserType() == UserType.PATIENT) {
                    NotificationMessage notificationMessage = new NotificationMessage();
                    notificationMessage.setType("Appointment Created");
                    notificationMessage.setMessage("You have a new appointment at " + event.getTime().toString() + " on " + event.getDate().toString() + ".");
                    notifyRepo.save(notificationMessage);

                    patient = userRepo.findById((int) event.getAttendeeIds().get(i));

                    notificationMessage.setUser(patient);
                    patient.addNotificationMessage(notificationMessage);
                    userRepo.save(patient);
                    notifyRepo.save(notificationMessage);

                    if (userSessionMap.containsKey(patient)) {
                        sendNotificationListToUser(patient, patient.getNotificationMessageList());
                    }
                } else if (userRepo.findById((int) event.getAttendeeIds().get(i)).getUserInfo().getUserType() == UserType.RECEPTIONIST) {
                    NotificationMessage notificationMessage1 = new NotificationMessage();
                    notificationMessage1.setType("Appointment Requested");
                    notificationMessage1.setMessage("{user}" + " is requesting an appointment with " + "{doctor}" + " at " + event.getTime().toString() + " on " + event.getDate().toString() + ".");
                    notifyRepo.save(notificationMessage1);

                    patient = userRepo.findById((int) event.getAttendeeIds().get(i));

                    notificationMessage1.setUser(patient);
                    patient.addNotificationMessage(notificationMessage1);
                    userRepo.save(patient);
                    notifyRepo.save(notificationMessage1);

                    if (userSessionMap.containsKey(patient)) {
                        sendNotificationListToUser(patient, patient.getNotificationMessageList());
                    }
                }
            }
        }
    }

    @OnClose
    public void onClose(Session session){
        logger.info("Entered into Close");

        User user = sessionUserMap.get(session);
        sessionUserMap.remove(session);
        userSessionMap.remove(user);
    }

    @OnError
    public void onError(Session session, Throwable throwable){
        logger.info("Entered into Error");
        throwable.printStackTrace();
    }

    private void sendEventsToUser(User user, List<Event> events){
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            userSessionMap.get(user).getBasicRemote().sendText(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(events));
        }
        catch (IOException e){
            logger.info("Exception: " + e.getMessage().toString());
        }
    }

    private void sendNotificationListToUser(User user, List<NotificationMessage> msgList) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            userSessionMap.get(user).getBasicRemote().sendText(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(msgList));
        }
        catch (IOException e){
            logger.info("Exception: " + e.getMessage().toString());
        }
    }
}
