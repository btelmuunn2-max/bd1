package BD1;


public class Student {
    public String code;
    public String name;
    public String password;
    public float GPA;
    public Chain lessons;

    public Student(String code, String name, String password) {
        this.code = code;
        this.name = name;
        this.password = password;
        this.lessons = new Chain();
        this.GPA = 0.0f;
    }

    public Student(String studentCode) {
        this.code = studentCode;
        this.name = studentCode;
        this.password = studentCode;
        this.GPA = 0.0f;
        this.lessons = new Chain();
    }

    public void calculateGPA() {
        if (lessons.size() == 0) {
            GPA = 0.0f;
            return;
        }

        float totalPoints = 0.0f;
        float totalCredits = 0.0f;
        for (int i = 0; i < lessons.size(); i++) {
            Lessons lesson = (Lessons) lessons.get(i);
            totalPoints += lesson.getGPA() * lesson.learned.credit;
            totalCredits += lesson.learned.credit;
        }

        if (totalCredits > 0) {
            GPA = totalPoints / totalCredits;
        } else {
            GPA = 0.0f;
        }
    }

    public int countFailedCourses() {
        int count = 0;
        for (int i = 0; i < lessons.size(); i++) {
            Lessons lesson = (Lessons) lessons.get(i);
            if (lesson.getGrade().equals("F")) {
                count++;
            }
        }
        return count;
    }

    public String getMajorCode() {
        if (code.length() >= 3) {
            return code.substring(0, 3);
        }
        return "";
    }

    @Override
    public String toString() {
        return "Student Code: " + code + ", Name: " + name + ", GPA: " + String.format("%.2f", GPA);
    }
}
