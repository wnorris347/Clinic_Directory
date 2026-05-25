package CyHealth.Notifications;

import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import jakarta.websocket.*;

import CyHealth.Events.Event;
import CyHealth.Users.User;
import CyHealth.Users.UserRepository;
import CyHealth.UsersInfo.UserType;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 *
 * @author Will Norris
 *
 */

@Controller
@ServerEndpoint(value = "/users/{id}/notify")
public class Notification {
    private static NotificationMessageRepository notifyRepo;
    private static UserRepository userRepo;
    @Autowired
    public void setNotificationRepository(NotificationMessageRepository repo){notifyRepo = repo;}

    @Autowired
    public void setUserRepository(UserRepository repo){userRepo = repo;}

    private static Map<Session, User> sessionUsersMap = new Hashtable<>();
    private static Map<User, Session> usersSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(Notification.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("id") String id) throws IOException {
        int userId = Integer.parseInt(id);
        User user = userRepo.findById(userId);

        logger.info("New Connection Established");

        sessionUsersMap.put(session, user);
        usersSessionMap.put(user, session);

        sendNotificationListToUser(user, user.getNotificationMessageList());
    }
    @OnMessage
    public void onMessage(Session session, String message) throws JsonProcessingException {
        logger.info("Message: " + message);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Event event = mapper.readValue(message, Event.class);

        User user = new User();

        if (event.getName().toLowerCase().contains("appointment")){
            for (int i = 0; i < event.getAttendeeIds().size(); i++){
                if (userRepo.findById((int) event.getAttendeeIds().get(i)).getUserInfo().getUserType() == UserType.PATIENT){
                    NotificationMessage notificationMessage = new NotificationMessage();
                    notificationMessage.setType("Appointment Created");
                    notificationMessage.setMessage("You have a new appointment at " + event.getTime().toString() + " on " + event.getDate().toString() + ".");
                    notifyRepo.save(notificationMessage);

                    user = userRepo.findById((int) event.getAttendeeIds().get(i));

                    notificationMessage.setUser(user);
                    user.addNotificationMessage(notificationMessage);
                    userRepo.save(user);
                    notifyRepo.save(notificationMessage);

                    if (usersSessionMap.containsKey(user)){
                        sendNotificationListToUser(user, user.getNotificationMessageList());
                    }
                }
                else if (userRepo.findById((int) event.getAttendeeIds().get(i)).getUserInfo().getUserType() == UserType.RECEPTIONIST){
                    NotificationMessage notificationMessage1 = new NotificationMessage();
                    notificationMessage1.setType("Appointment Requested");
                    notificationMessage1.setMessage("{user}" + " is requesting an appointment with " + "{doctor}" + " at " + event.getTime().toString() + " on " + event.getDate().toString() + ".");
                    notifyRepo.save(notificationMessage1);

                    user = userRepo.findById((int) event.getAttendeeIds().get(i));

                    notificationMessage1.setUser(user);
                    user.addNotificationMessage(notificationMessage1);
                    userRepo.save(user);
                    notifyRepo.save(notificationMessage1);

                    if (usersSessionMap.containsKey(user)){
                        sendNotificationListToUser(user, user.getNotificationMessageList());
                    }
                }
            }
        }
        else if (event.getName().toLowerCase().contains("lab")){
            for (int i = 0; i < event.getAttendeeIds().size(); i++){
                if (userRepo.findById((int) event.getAttendeeIds().get(i)).getUserInfo().getUserType() == UserType.PATIENT){
                    NotificationMessage notificationMessage2 = new NotificationMessage();
                    notificationMessage2.setType("New Lab Results");
                    notificationMessage2.setMessage("Your lab results from a recent appointment have been posted.");
                    notifyRepo.save(notificationMessage2);

                    user = userRepo.findById((int) event.getAttendeeIds().get(i));

                    notificationMessage2.setUser(user);
                    user.addNotificationMessage(notificationMessage2);
                    userRepo.save(user);
                    notifyRepo.save(notificationMessage2);

                    if (usersSessionMap.containsKey(user)){
                        sendNotificationListToUser(user, user.getNotificationMessageList());
                    }
                }
            }
        }
    }
    @OnClose
    public void onClose(Session session) throws IOException {
        logger.info("Closing session");
        User user = sessionUsersMap.get(session);
        sessionUsersMap.remove(session);
        usersSessionMap.remove(user);

    }
    @OnError
    public void onError(Session session, Throwable throwable){
        logger.info("Entered into Error");
        throwable.printStackTrace();
    }

    private void sendNotificationListToUser(User user, List<NotificationMessage> msgList) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            usersSessionMap.get(user).getBasicRemote().sendText(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(msgList));
        }
        catch (IOException e){
            logger.info("Exception: " + e.getMessage().toString());
        }
    }
}
