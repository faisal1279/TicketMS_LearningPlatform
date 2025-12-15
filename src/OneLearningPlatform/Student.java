package OneLearningPlatform;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String name;
    private List<Course> enrolledCourses;

    public Student() {
    }

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;

    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public void viewCourseDetails(String courseId) {
        Course requestedCourse = null;
        for (Course course : enrolledCourses) {
            if (courseId.equals(course.getCourseId())) {
                requestedCourse = course;
            }
        }
        if (requestedCourse == null){
            System.out.println("Course not found");
        }else{
            requestedCourse.printCourseDetails();
        }
    }

    public void requestedCertificate(String courseId) {
        Course requestedCourse = null;
        for (Course course : enrolledCourses) {
            if (courseId.equals(course.getCourseId())) {
                requestedCourse = course;
            }
        }
        if (requestedCourse == null){
            System.out.println("Course not found");
        }else{
            System.out.println("Certificate requested successfully");
            requestedCourse.generateCertificate();
        }
    }

    public void enrollCourse(Course course) {
        if(enrolledCourses == null){
            enrolledCourses = new ArrayList<>();
        }
        enrolledCourses.add(course);
    }
}
