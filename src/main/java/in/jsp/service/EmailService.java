package in.jsp.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    public  boolean sendEmail(String subject,String Body,String to){
        MimeMessage mimeMessage =mailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
        try{
           mimeMessageHelper.setSubject(subject);
           mimeMessageHelper.setText(Body, true);
           mimeMessageHelper.setTo(to);
           mailSender.send(mimeMessage);
           return  true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
