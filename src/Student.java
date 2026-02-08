public class Student {
    private int studentId;
    private String name;
    private int age;
    private int score;

    public Student(int studentId, String name, int age, int score) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    @Override
    public String toString() {
        return studentId + " " + name + " " + age + " " + score;
    }
}
