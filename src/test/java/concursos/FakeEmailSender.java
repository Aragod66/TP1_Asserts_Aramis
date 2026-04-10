package concursos;

import org.mailtrap.EmailSender;

public class FakeEmailSender implements EmailSender {

    public boolean seEnvio = false;

    @Override
    public void sendEmail(String to, String subject, String body) {
        seEnvio = true; // no hace nada real
    }
}
