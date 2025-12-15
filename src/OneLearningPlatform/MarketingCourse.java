package OneLearningPlatform;

public class MarketingCourse extends Course {


    public MarketingCourse() {
    }

    public MarketingCourse(String courseId, String title, int durationInHour, Instructor instructor) {
        super(courseId, title, durationInHour, instructor);
    }

    @Override
    public void deliveryStyle() {
        System.out.println("marketing Delivery Marketing Course.");
    }

    @Override
    public Certificate generateCertificate() {
        Certificate certificate = new Certificate("121","Design MasterClass","Some text");
        System.out.println(certificate);
        return certificate;
    }
}
