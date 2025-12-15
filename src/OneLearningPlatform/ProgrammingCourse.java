package OneLearningPlatform;

public class ProgrammingCourse extends Course {


    public ProgrammingCourse() {
    }

    public ProgrammingCourse(String courseId, String title, int durationInHour, Instructor instructor) {
        super(courseId, title, durationInHour, instructor);
    }

    @Override
    public void deliveryStyle() {
        System.out.println("programming Delivery Design Course.");
    }

    @Override
    public Certificate generateCertificate() {
        Certificate certificate = new Certificate("111","Design MasterClass","Some text");
        System.out.println(certificate);
        return certificate;
    }
}
