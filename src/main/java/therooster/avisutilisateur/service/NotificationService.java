package therooster.avisutilisateur.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Validation;


@Service
@RequiredArgsConstructor
public class NotificationService {

    private final JavaMailSender javaMailSender;

    public void envoyer(Validation validation) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("no-reply@therooster.com");
        mailMessage.setTo(validation.getUtilisateur().getEmail());
        mailMessage.setSubject("Vode code d'activation");

        String content = String.format("Bonjour %s, <br/> vote code d'activation est  %s",
                validation.getUtilisateur().getNom(), validation.getCode());

        mailMessage.setText(content);

        javaMailSender.send(mailMessage);
    }
}
