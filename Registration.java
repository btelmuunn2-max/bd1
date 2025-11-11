package BD1;


import java.io.*;

public class Registration {
    public ArrayLinearList studentList;
    public ArrayLinearList subjectList;
    public ArrayLinearList majorList;

    public Registration() {
        studentList = new ArrayLinearList();
        subjectList = new ArrayLinearList();
        majorList = new ArrayLinearList();
    }

    public void loadSubjects(String fileName) {
        try {
            BufferedReader input = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                if (values.length == 3) {
                    String code = values[0].trim();
                    String name = values[1].trim();
                    float credit = Float.parseFloat(values[2].trim());

                    Subject subject = new Subject(code, name, credit);
                    subjectList.add(subject);
                }
            }
            input.close();
            System.out.println("Subjects loaded: " + subjectList.size());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
            e.printStackTrace();
        }
    }

    public void loadMajors(String fileName) {
        try {
            BufferedReader input = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                if (values.length == 2) {
                    String code = values[0].trim();
                    String name = values[1].trim();

                    Major major = new Major(code, name);
                    majorList.add(major);
                }
            }
            input.close();
            System.out.println("Majors loaded: " + majorList.size());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
            e.printStackTrace();
        }
    }

    public void loadExams(String fileName) {
        try {
            BufferedReader input = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                if (values.length == 3) {
                    String subjectCode = values[0].trim();
                    String studentCode = values[1].trim();
                    int score = Integer.parseInt(values[2].trim());

                    Student student = findStudent(studentCode);
                    if (student == null) {
                        student = new Student(studentCode);
                        studentList.add(student);
                    }

                    Subject subject = findSubject(subjectCode);
                    if (subject != null) {
                        Lessons lesson = new Lessons(subject, score);
                        student.lessons.add(lesson);
                    }
                }
            }
            input.close();

            for (int i = 0; i < studentList.size(); i++) {
                Student student = (Student) studentList.get(i);
                student.calculateGPA();
            }

            System.out.println("Exams loaded. Total students: " + studentList.size());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
            e.printStackTrace();
        }
    }

    public void loadStudents(String fileName) {
        try {
            BufferedReader input = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                if (values.length == 3) {
                    String code = values[0].trim();
                    String name = values[1].trim();
                    String password = values[2].trim();

                    Student student = new Student(code, name, password);
                    studentList.add(student);
                }
            }

            input.close();
            System.out.println("Students loaded: " + studentList.size());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
        }
    }


    public Student findStudent(String code) {
        for (int i = 0; i < studentList.size(); i++) {
            Student student = (Student) studentList.get(i);
            if (student.code.equals(code)) {
                return student;
            }
        }
        return null;
    }

    public Subject findSubject(String code) {
        for (int i = 0; i < subjectList.size(); i++) {
            Subject subject = (Subject) subjectList.get(i);
            if (subject.code.equals(code)) {
                return subject;
            }
        }
        return null;
    }

    public Major findMajor(String code) {
        for (int i = 0; i < majorList.size(); i++) {
            Major major = (Major) majorList.get(i);
            if (major.code.equals(code)) {
                return major;
            }
        }
        return null;
    }

    public void displayAllSubjects() {
        System.out.println("\n========== НИЙТ ХИЧЭЭЛҮҮДИЙН ЖАГСААЛТ ==========");
        for (int i = 0; i < subjectList.size(); i++) {
            Subject subject = (Subject) subjectList.get(i);
            System.out.println((i + 1) + ". " + subject);
        }
        System.out.println("===============================================\n");
    }

    public void displayAllMajors() {
        System.out.println("\n========== НИЙТ МЭРГЭЖЛҮҮДИЙН ЖАГСААЛТ ==========");
        for (int i = 0; i < majorList.size(); i++) {
            Major major = (Major) majorList.get(i);
            System.out.println((i + 1) + ". " + major);
        }
        System.out.println("===============================================\n");
    }

    public void displayAverageGPA() {
        if (studentList.size() == 0) {
            System.out.println("Оюутан байхгүй байна.");
            return;
        }

        float totalGPA = 0.0f;
        for (int i = 0; i < studentList.size(); i++) {
            Student student = (Student) studentList.get(i);
            totalGPA += student.GPA;
        }

        float averageGPA = totalGPA / studentList.size();
        System.out.println("\n========== НИЙТ ОЮУТНЫ ДУНДАЖ GPA ==========");
        System.out.println("Нийт оюутны тоо: " + studentList.size());
        System.out.println("Дундаж GPA: " + String.format("%.2f", averageGPA));
        System.out.println("===========================================\n");
    }

    public void displayFailingStudents() {
        System.out.println("\n========== ХАСАГДАХ ОЮУТНУУДЫН ЖАГСААЛТ ==========");
        System.out.println("(3-аас дээш хичээлд 'F' үнэлгээ авсан)");

        int count = 0;
        for (int i = 0; i < studentList.size(); i++) {
            Student student = (Student) studentList.get(i);
            int failCount = student.countFailedCourses();

            if (failCount >= 3) {
                count++;
                System.out.println(count + ". " + student + ", Failed courses: " + failCount);
            }
        }

        if (count == 0) {
            System.out.println("Хасагдах оюутан байхгүй.");
        }
        System.out.println("================================================\n");
    }

    public void displayStudentsBySubject() {
        System.out.println("\n========== ХИЧЭЭЛ БҮРЭЭР ОЮУТНУУДЫН ДҮН ==========");

        for (int i = 0; i < subjectList.size(); i++) {
            Subject subject = (Subject) subjectList.get(i);
            System.out.println("\nХичээл: " + subject);
            System.out.println("------------------------------------------------");

            int studentCount = 0;
            for (int j = 0; j < studentList.size(); j++) {
                Student student = (Student) studentList.get(j);

                for (int k = 0; k < student.lessons.size(); k++) {
                    Lessons lesson = (Lessons) student.lessons.get(k);
                    if (lesson.learned.code.equals(subject.code)) {
                        studentCount++;
                        System.out.println("  " + student.code + ": " +
                                lesson.score + " (" + lesson.getGrade() + ")");
                        break;
                    }
                }
            }

            if (studentCount == 0) {
                System.out.println("  Оюутан байхгүй.");
            }
        }
        System.out.println("=================================================\n");
    }

    public void displayStudentsByMajor() {
        System.out.println("\n========== МЭРГЭЖИЛ БҮРЭЭР ОЮУТНУУДЫН ДҮН ==========");

        for (int i = 0; i < majorList.size(); i++) {
            Major major = (Major) majorList.get(i);
            System.out.println("\nМэргэжил: " + major);
            System.out.println("--------------------------------------------------");

            int studentCount = 0;
            for (int j = 0; j < studentList.size(); j++) {
                Student student = (Student) studentList.get(j);

                if (student.getMajorCode().equals(major.code)) {
                    studentCount++;
                    System.out.println("  " + student);

                    for (int k = 0; k < student.lessons.size(); k++) {
                        Lessons lesson = (Lessons) student.lessons.get(k);
                        System.out.println("    - " + lesson);
                    }
                }
            }

            if (studentCount == 0) {
                System.out.println("  Оюутан байхгүй.");
            }
        }
        System.out.println("===================================================\n");
    }


}
