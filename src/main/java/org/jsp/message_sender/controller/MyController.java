package org.jsp.message_sender.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.internet.MimeMessage;

@Controller
public class MyController {

    @Autowired
    JavaMailSender mailSender;

    @Autowired
    TemplateEngine engine;

    @GetMapping("/")
    public String loadMain() {
        return "main.html";
    }

    @GetMapping("/email-send")
    public String emailSend(@RequestParam String to, @RequestParam String subject, @RequestParam String message,
            ModelMap map) {
        try {
            MimeMessage message2=mailSender.createMimeMessage();
            MimeMessageHelper helper=new MimeMessageHelper(message2);

            helper.setFrom("shekhanavarvishal@gmail.com","Email.sender");
            helper.setTo(to);
            helper.setSubject(subject);
            Context context=new Context();
            context.setVariable("message", message);
            String text= engine.process("message.html", context);
            helper.setText(text,true);
            mailSender.send(message2);
            map.put("message", "Email Sent Success");
            return "main.html";
        } catch (Exception e) {
            map.put("message", "Email Can not be Sent");
            return "main.html";
        }
    }

}
