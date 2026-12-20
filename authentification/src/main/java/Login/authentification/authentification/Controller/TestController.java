package Login.authentification.authentification.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins= "*", maxAge =  3600)
@RestController
@RequestMapping("/api/test")
public class TestController {
    @GetMapping("/all")
    public String allAccess(){
        return "Public Content";
    }
    @GetMapping("/user")
    @PreAuthorize("hasRole('ADMINISTRATEUR') or hasRole('AGENT') or hasRole('RH')or hasRole('ROOT')")
    public String userAccess(){
        return "User Content";
    }

    @GetMapping("/agent")
    @PreAuthorize("hasRole('AGENT')")
    public String agentAccess(){
        return "Agent Board";

    }

    @GetMapping("/rh")
    @PreAuthorize("hasRole('RH')")
    public String rhAccess(){
        return "Rh Board";
    }

    @GetMapping("/root")
    @PreAuthorize("hasRole('ROOT')")
    public String rootAccess(){return "ROOT Board";}

    @GetMapping("/administrateur")
    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    public String administrateurAccess(){return "ADMINISTRATEUR Board";}


}
