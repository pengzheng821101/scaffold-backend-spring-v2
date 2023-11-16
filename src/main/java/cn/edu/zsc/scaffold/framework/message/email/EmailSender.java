package cn.edu.zsc.scaffold.framework.message.email;


import cn.edu.zsc.scaffold.module.notice.domain.Message;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.service.AttachmentService;
import cn.hutool.core.util.ObjectUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.AllArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Objects;
import java.util.Set;


/**
 * @author pegnzheng
 */
@AllArgsConstructor
@Component
public class EmailSender {

    private final static String template = "message.ftl";

    private final EmailProperties config;
    private final Configuration freemarkerConfig;
    private final JavaMailSender sender;
    private final AttachmentService attachmentService;

    @Async
    public void send(String email, Message message) {
        if (ObjectUtil.isEmpty(email)) {
            return;
        }
        InternetAddress to;
        try {
            to = new InternetAddress(email);
            to.validate();
        } catch (AddressException e) {
            return;
        }
        send(new InternetAddress[]{to}, message);
    }

    @Async
    public void send(Set<String> emails, Message message) {
        InternetAddress[] to = emails.stream().filter(Objects::nonNull).map(email ->
        {
            try {
                return new InternetAddress(email);
            } catch (AddressException e) {
                return null;
            }
        }).filter(Objects::nonNull).filter(internetAddress -> {
            try {
                internetAddress.validate();
            } catch (AddressException e) {
                return false;
            }
            return true;
        }).toArray(InternetAddress[]::new);
        if (to.length == 0) {
            return;
        }
        send(to, message);
    }

    private void send(InternetAddress[] to, Message message) {
        try {
            MimeMessage mimeMessage = sender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
            helper.setTo(to);
            helper.setFrom(config.username);
            helper.setSubject(message.getTitle());
            if (message.isHtml()) {
                StringWriter sw = new StringWriter();
                Template tp = freemarkerConfig.getTemplate(template, "UTF-8");
                tp.process(message, sw);
                helper.setText(sw.toString(), true);
            } else {
                helper.setText(message.content);
            }
            if (ObjectUtil.isNotEmpty(message.attachments)) {
                for (Attachment attachment : message.attachments) {
                    helper.addAttachment(attachment.filename,
                        attachmentService.loadAsResource(attachment.id), attachment.mimeType);
                }
            }
            sender.send(mimeMessage);
        } catch (MessagingException | IOException | TemplateException e) {
            e.printStackTrace();
        }
    }
}
