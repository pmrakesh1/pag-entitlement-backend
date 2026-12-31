package com.pag.entitlement.models.dtos.requests;

public class GrievanceSubmitRequest {
    private String subject;
    private String description;
    private String attachmentPath;

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAttachmentPath() { return attachmentPath; }
    public void setAttachmentPath(String attachmentPath) { this.attachmentPath = attachmentPath; }
}
