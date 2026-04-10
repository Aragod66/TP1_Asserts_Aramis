package org.mailtrap;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.*;

public class EmailService implements EmailSender {

    private final String host = "sandbox.smtp.mailtrap.io";
    private final int port = 587;
    private final String from = "no-reply@concursos.com";
    private final String username = "tu_username";
    private final String password = "tu_password";

    public void sendEmail(String to, String subject, String body) {


        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", String.valueOf(port));

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }
}