package com.oursdingo.book_network.service;

import com.oursdingo.book_network.enumeration.EmailTemplateName;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;


import java.nio.charset.StandardCharsets;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;
    private final SpringTemplateEngine templateEngine;

    @Async
    public void sendEmail(String to, String username, String subject, EmailTemplateName emailTemplate, String confirmationUrl, String activationCode) {
      String templateName;
      if (emailTemplate == null){
          templateName = "Confirmation-Email";
      }
      else {
          templateName = emailTemplate.name();
      }
        MimeMessage message = javaMailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED, UTF_8.name());
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setFrom("sawadogosharif20@gmail.com");

            Map<String, Object> variables = Map.of(
                    "username", username,
                    "confirmationUrl", confirmationUrl,
                    "activation_code", activationCode
            );
            Context context = new Context();
            context.setVariables(variables);

            String template = templateEngine.process(templateName, context);
            helper.setText(template, true);
            javaMailSender.send(message );

        } catch (MessagingException e) {
            // Handle exception - log it or rethrow as a custom exception
            e.printStackTrace();

      }
    }
}
