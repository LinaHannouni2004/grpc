package ma.emsi.linahannouni.grpc1.services;

import io.grpc.stub.StreamObserver;
import ma.emsi.linahannouni.grpc1.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stub.AuthenticationGrpc;
import stub.User;

@Service

public class UserService extends AuthenticationGrpc.AuthenticationImplBase {
    UtilisateurRepository utilisateurRepository;

    @Autowired
    public UserService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public void login(User.LoginRequest request, StreamObserver<User.LoginResponse>
            responseObserver) {
        String username = request.getUsername();
        String password = request.getPassword();
        User.LoginResponse.Builder reponse = User.LoginResponse.newBuilder();
        if (utilisateurRepository.findByUserNameAndPassWord(username, password) != null) {

            reponse.setMsgReponse("Success").setIdResponse(1);
        } else {
            reponse.setMsgReponse("Fail").setIdResponse(-1);
        }
        responseObserver.onNext(reponse.build());
        responseObserver.onCompleted();
    }
}