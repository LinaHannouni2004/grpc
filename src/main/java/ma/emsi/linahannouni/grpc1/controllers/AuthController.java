package ma.emsi.linahannouni.grpc1.controllers;

import ma.emsi.linahannouni.grpc1.dtos.UtilisateurDto;
import ma.emsi.linahannouni.grpc1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stub.AuthenticationGrpc;
import stub.User;

@RestController
@RequestMapping("/api/user")
public class AuthController {
    @Autowired
    UserService userService;
    private final AuthenticationGrpc.AuthenticationBlockingStub userServiceStub;
    @Autowired
    public AuthController(AuthenticationGrpc.AuthenticationBlockingStub userServiceStub) {
        this.userServiceStub = userServiceStub;
    }
    @PostMapping("/login")
    public String login(@RequestBody UtilisateurDto utilisateur) {
        System.out.println("login");
        User.LoginRequest request = User.LoginRequest.newBuilder()
                .setUsername(utilisateur.username())
                .setPassword(utilisateur.password())
                .build();
        User.LoginResponse response = userServiceStub.login(request);
        return "Message: " + response.getMsgReponse() + ", ID: " + response.getIdResponse();
    }
}
