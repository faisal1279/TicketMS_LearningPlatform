package OneLearningPlatform;

public class Certificate {
    private String certificateID;
    private String certificateName;
    private String text;

    public Certificate() {
    }

    public Certificate(String certificateID, String certificateName, String text) {
        this.certificateID = certificateID;
        this.certificateName = certificateName;
        this.text = text;
    }

    public String getCertificateID() {
        return certificateID;
    }

    public void setCertificateID(String certificateID) {
        this.certificateID = certificateID;
    }

    public String getCertificateName() {
        return certificateName;
    }

    public void setCertificateName(String certificateName) {
        this.certificateName = certificateName;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Certificate{" +
                "certificateID='" + certificateID + '\'' +
                ", certificateName='" + certificateName + '\'' +
                ", text='" + text + '\'' +
                '}';
    }
}
