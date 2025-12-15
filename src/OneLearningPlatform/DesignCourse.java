package OneLearningPlatform;

public class DesignCourse extends Course {
    public DesignCourse() {
        super();
    }

    public DesignCourse(String courseId, String title, int durationInHour, Instructor instructor) {
        super(courseId, title, durationInHour, instructor);
    }

    @Override
    public void deliveryStyle() {
        System.out.println("Delivery Design Course.");
    }

    @Override
    public Certificate generateCertificate() {
        Certificate certificate = new Certificate("111","Design MasterClass","Some text");
        System.out.println(certificate);
        return certificate;
    }
}
