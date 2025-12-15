package OneLearningPlatform;

public class Main {
    public static void main(String[] args) {

        Instructor instructor1 = new Instructor("Mr. xyz","Graphic design",6);

        Instructor instructor2 = new Instructor("Mr. xyz","Programmer design",8);

        Instructor instructor3 = new Instructor("Mr. xyz","Marketer design",7);

        Course designCourse = new DesignCourse("c-1","Design MasterClass",120,instructor1);

        Course programmingCourse = new  ProgrammingCourse("c-2","Programming Course",180,instructor2);

        Course marketingCourse = new  MarketingCourse("c-3","Marketing Course",100,instructor2);

        Student student = new Student("s-1","student-1");


        student.enrollCourse(designCourse);
        student.enrollCourse(programmingCourse);
        student.enrollCourse(marketingCourse);
        student.viewCourseDetails(designCourse.getCourseId());
        student.viewCourseDetails(programmingCourse.getCourseId());
        student.viewCourseDetails(marketingCourse.getCourseId());
        student.requestedCertificate(designCourse.getCourseId());
        student.requestedCertificate(programmingCourse.getCourseId());
        student.requestedCertificate(marketingCourse.getCourseId());

        designCourse.deliveryStyle();
    }
}
