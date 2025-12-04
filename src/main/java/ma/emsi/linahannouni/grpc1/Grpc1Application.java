package ma.emsi.linahannouni.grpc1;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import ma.emsi.linahannouni.grpc1.model.Utilisateur;
import ma.emsi.linahannouni.grpc1.repositories.UtilisateurRepository;
import ma.emsi.linahannouni.grpc1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Grpc1Application implements CommandLineRunner {

    @Autowired
    UtilisateurRepository utilisateurRepository;
    @Autowired
    UserService userService;
    public static void main(String[] args) {
        SpringApplication.run(Grpc1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Utilisateur util1 = Utilisateur.builder()
                .username("admin")
                .password("password")
                .build();
        utilisateurRepository.save(util1);
        Utilisateur util2 = Utilisateur.builder()
                .username("user")
                .password("1234")
                .build();
        utilisateurRepository.save(util2);
        Server server = ServerBuilder.forPort(9091)
                .addService(userService)
                .build()
                .start();
        System.out.println("Server Started on port : " + server.getPort());
        server.awaitTermination();
    }
}
