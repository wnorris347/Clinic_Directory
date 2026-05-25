package CyHealth.Events;

import CyHealth.Administrators.Admin;
import CyHealth.Doctors.Doctor;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "EventController", description = "REST Apis related to event entities, providing endpoints for retrieval, creation, updating, and various operations involving events")
@RestController
public class EventController {

    @Autowired
    EventRepository eventRepository;

    @Autowired
    UserInfoRepository userInfoRepository;

    @ApiOperation(value = "Get list of Events in the System", response = Event.class, responseContainer = "List")
    @GetMapping(path = "/allEvents")
    public Iterable<Event> getAllEvents(){
        return eventRepository.findAll();
    }

    @ApiOperation(value = "Update information about a specific event in the system")
    @PutMapping(path = "/event/{id}")
    Event updateEvent(@PathVariable int id, @RequestBody Event request){
        Event event = eventRepository.findById(id);
        if(event == null){
            return null;
        }
        for(int i = 0; i < request.getAttendeeIds().size(); i++){
            UserInfo attendee = userInfoRepository.findById((int) request.getAttendeeIds().get(i));
            request.addAttendee(attendee);
        }
        eventRepository.save(request);
        for(UserInfo attendee : request.getAttendees()){
            attendee.addEvent(request);
            attendee.removeEvent(event);
            userInfoRepository.save(attendee);
        }
        return eventRepository.findById(id);
    }
}
