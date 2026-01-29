package creational.builder;

import java.util.List;

public class Email {

    private final String to;
    private final String from;
    private final String subject;
    private final String cc;
    private final String bcc;
    private final String body;
    private final List<String> attachments;

    public Email(EmailBuilder emailBuilder) {
        this.to = emailBuilder.getTo();
        this.from = emailBuilder.getFrom();
        this.subject = emailBuilder.getSubject();
        this.cc = emailBuilder.getCc();
        this.bcc = emailBuilder.getBcc();
        this.body = emailBuilder.getBody();
        this.attachments = emailBuilder.getAttachments();
    }

    public String getTo() {
        return to;
    }

    public String getFrom() {
        return from;
    }

    public String getSubject() {
        return subject;
    }

    public String getCc() {
        return cc;
    }

    public String getBcc() {
        return bcc;
    }

    public String getBody() {
        return body;
    }

    public List<String> getAttachments() {
        return attachments;
    }

    @Override
    public String toString() {
        return "Email{" +
                "to='" + to + '\'' +
                ", from='" + from + '\'' +
                ", subject='" + subject + '\'' +
                ", cc='" + cc + '\'' +
                ", bcc='" + bcc + '\'' +
                ", body='" + body + '\'' +
                ", attachments=" + attachments +
                '}';
    }
}
