package CyHealth.Scheduling;

import CyHealth.Events.Event;
import CyHealth.Events.EventSocket;
import CyHealth.Users.User;
import CyHealth.Users.UserRepository;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Will Norris
 *
 */

@Controller
@ServerEndpoint(value = "/schedule/{id}")
public class ScheduleSocket {

    private static UserRepository userRepo;
    private static ShiftRepository shiftRepo;
    private static UserInfoRepository userInfoRepo;

    @Autowired
    public void setUserRepo(UserRepository repo){userRepo = repo;}

    @Autowired
    public void setShiftRepo(ShiftRepository repo){shiftRepo = repo;}

    @Autowired
    public void setUserInfoRepo(UserInfoRepository repo){
        userInfoRepo = repo;
    }

    private static Map<Session, User> sessionUserMap = new Hashtable<>();
    private static Map<User, Session> userSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(ScheduleSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("id") String id) throws IOException {

        int userId = Integer.parseInt(id);
        User user = userRepo.findById(userId);
        
        logger.info("Entered into Open");

        sessionUserMap.put(session, user);
        userSessionMap.put(user, session);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try{
            session.getBasicRemote().sendText(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(shiftRepo.findAll()));
        }catch(IOException e){
            logger.info("Exception: " + e.getMessage().toString());
        }
    }

    @OnMessage
    public void onMessage(Session session, String message) throws JsonProcessingException {
        logger.info("Entered into Message: Got Message:" + message);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Shift shift = mapper.readValue(message, Shift.class);

        UserInfo employee = userInfoRepo.findById(shift.getEmployeeId());

        shift.setEmployee(employee);
        shiftRepo.save(shift);

        employee.addShift(shift);
        userInfoRepo.save(employee);
        shiftRepo.save(shift);

        try{
            session.getBasicRemote().sendText(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(shiftRepo.findAll()));
        }catch(IOException e){
            logger.info("Exception: " + e.getMessage().toString());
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
}
