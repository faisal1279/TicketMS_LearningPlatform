package OneLearningPlatform;

public abstract class Course {
    private String courseId;
    private String title;
    private int durationInHour;
    private Instructor instructor;
    private Certificate certificate;


    public Course() {
    }
    public Course(String courseId, String title, int durationInHour, Instructor instructor) {
        this.courseId = courseId;
        this.title = title;
        this.durationInHour = durationInHour;
        this.instructor = instructor;
        this.certificate = generateCertificate();
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationInHour() {
        return durationInHour;
    }

    public void setDurationInHour(int durationInHour) {
        this.durationInHour = durationInHour;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Certificate getCertificate() {
        return certificate;
    }

    public void setCertificate(Certificate certificate) {
        this.certificate = certificate;
    }



    public void printCourseDetails(){
        System.out.println("Course Details:");
        System.out.println("Course ID: " + courseId);
        System.out.println("Title: " + title);
        System.out.println("Duration in hour: " + durationInHour);
        System.out.println("Instructor: " + instructor);

    }

    public abstract void deliveryStyle();
    public abstract Certificate generateCertificate();

}
