package creational.builder;

import java.util.List;

public class EmailBuilder {

    private String to;
    private String from;
    private String subject;
    private String cc;
    private String bcc;
    private String body;
    private List<String> attachments;

    public EmailBuilder builder() {
        return new EmailBuilder();
    }

    public String getTo() {
        return to;
    }

    public EmailBuilder setTo(String to) {
        this.to = to;
        return this;
    }

    public String getFrom() {
        return from;
    }

    public EmailBuilder setFrom(String from) {
        this.from = from;
        return this;
    }

    public String getSubject() {
        return subject;
    }

    public EmailBuilder setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    public String getCc() {
        return cc;
    }

    public EmailBuilder setCc(String cc) {
        this.cc = cc;
        return this;
    }

    public String getBcc() {
        return bcc;
    }

    public EmailBuilder setBcc(String bcc) {
        this.bcc = bcc;
        return this;
    }

    public String getBody() {
        return body;
    }

    public EmailBuilder setBody(String body) {
        this.body = body;
        return this;
    }

    public List<String> getAttachments() {
        return attachments;
    }

    public EmailBuilder setAttachments(List<String> attachments) {
        this.attachments = attachments;
        return this;
    }

    public Email build() {
        return new Email(this);
    }
}
