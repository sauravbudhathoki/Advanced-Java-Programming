package swingmail;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.File;
import java.util.Properties;

public class EmailService {

    public static boolean sendEmail(
            String to,
            String subject,
            String body,
            String attachmentPath
    ) {


        final String fromEmail = "javaguy77@gmail.com";
        final String password = "mcdd ssyz eebj xupd";

        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(
                props,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(fromEmail, password);
                    }
                }
        );

        try {

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(fromEmail));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(to)
            );

            message.setSubject(subject);

            // TEXT PART
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(body);

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);

            // ATTACHMENT PART
            if (attachmentPath != null && !attachmentPath.isEmpty()) {

                MimeBodyPart filePart = new MimeBodyPart();
                filePart.attachFile(new File(attachmentPath));
                multipart.addBodyPart(filePart);
            }

            message.setContent(multipart);

            Transport.send(message);

            System.out.println("Email sent successfully!");

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}