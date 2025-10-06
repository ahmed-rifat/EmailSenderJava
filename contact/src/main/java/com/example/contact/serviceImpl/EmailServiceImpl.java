package com.example.contact.serviceImpl;

import com.example.contact.model.ContactRequest;
import com.example.contact.service.EmailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.file.Files;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendContactEmail(ContactRequest request) {
        try {
            ClassPathResource resource = new ClassPathResource("templates/contact-email.html");
            String htmlContent = Files.readString(resource.getFile().toPath());
            htmlContent = htmlContent.replace("{{name}}", request.getName())
                    .replace("{{email}}", request.getEmail())
                    .replace("{{phoneNo}}", request.getPhoneNo())
                    .replace("{{subject}}", request.getSubject())
                    .replace("{{message}}", request.getMessage());

            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            helper.setTo("rifatbafsc@gmail.com");
            helper.setSubject(request.getSubject());
            helper.setText(htmlContent, true);

            mailSender.send(mimeMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
