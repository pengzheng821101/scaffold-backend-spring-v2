package cn.edu.zsc.scaffold.module.system.domain;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class AttachmentBuilder {
    public String id;
    public String filename;
    public String mimeType;
    public Attachment.Type type = Attachment.Type.其他;
    public LocalDateTime uploadAt;
    public String url;

    private AttachmentBuilder() {
        this.id = randomAlphabetic(40);
        this.filename = randomAlphabetic(5) + ".pdf";
        this.mimeType = "application/pdf";
        this.uploadAt = LocalDateTime.now();
    }

    public static AttachmentBuilder anAttachment() {
        return new AttachmentBuilder();
    }

    public AttachmentBuilder id(String id) {
        this.id = id;
        return this;
    }

    public AttachmentBuilder filename(String filename) {
        this.filename = filename;
        return this;
    }

    public AttachmentBuilder mimeType(String mimeType) {
        this.mimeType = mimeType;
        return this;
    }

    public AttachmentBuilder type(Attachment.Type type) {
        this.type = type;
        return this;
    }

    public AttachmentBuilder uploadAt(LocalDateTime uploadAt) {
        this.uploadAt = uploadAt;
        return this;
    }

    public Attachment build() {
        Attachment attachment = new Attachment();
        attachment.setId(id);
        attachment.setFilename(filename);
        attachment.setMimeType(mimeType);
        attachment.setType(type);
        attachment.setUploadAt(uploadAt);
        return attachment;
    }
}
