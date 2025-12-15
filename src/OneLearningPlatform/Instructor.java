package OneLearningPlatform;

public class Instructor {
    private String name;
    private String expertise;
    private int experienceYears;

    public Instructor() {
    }

    public Instructor(String name, String expertise, int experienceYears) {
        this.name = name;
        this.expertise = expertise;
        this.experienceYears = experienceYears;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "name='" + name + '\'' +
                ", expertise='" + expertise + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}
