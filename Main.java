package BD1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Registration registration = new Registration();
        Scanner scanner = new Scanner(System.in);

        System.out.println("========== ӨГӨГДӨЛ АЧААЛЛАХ ==========");
        registration.loadSubjects("src/BD1/Subjects.txt");
        registration.loadMajors("src/BD1/Professions.txt");
        registration.loadStudents("src/BD1/Students.txt");
        registration.loadStudents("src/BD1/Teachers.txt");
        registration.loadExams("src/BD1/Exams.txt");
        System.out.println("======================================\n");

        boolean running = true;
        while (running) {
            System.out.println("\n========== ОЮУТНЫ ДҮН БҮРТГЭЛИЙН СИСТЕМ ==========");
            System.out.println("1. Нийт хичээлүүдийн жагсаалтыг харуулах");
            System.out.println("2. Нийт мэргэжлүүдийн жагсаалтыг харуулах");
            System.out.println("3. Нийт оюутны дундаж голч дүнг харуулах");
            System.out.println("4. Хасагдах оюутны жагсаалт хэвлэх");
            System.out.println("5. Хичээл бүрээр оюутнуудын дүнгийн жагсаалтыг харуулах");
            System.out.println("6. Мэргэжил бүрээр оюутнуудын дүнгийн жагсаалтыг харуулах");
            System.out.println("7. Оюутан нэвтрэх");
            System.out.println("8. Багш нэвтрэх");
            System.out.println("9. Админ нэвтрэх (Сургалтын алба)");
            System.out.println("0. Гарах");
            System.out.println("==================================================");
            System.out.print("Сонголт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    registration.displayAllSubjects();
                    break;
                case 2:
                    registration.displayAllMajors();
                    break;
                case 3:
                    registration.displayAverageGPA();
                    break;
                case 4:
                    registration.displayFailingStudents();
                    break;
                case 5:
                    registration.displayStudentsBySubject();
                    break;
                case 6:
                    registration.displayStudentsByMajor();
                    break;
                case 7:
                    studentLogin(registration, scanner);
                    break;
                case 8:
                    teacherLogin(registration, scanner);
                    break;
                case 9:
                    adminLogin(registration, scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Системээс гарлаа.");
                    break;
                default:
                    System.out.println("Буруу сонголт!");
            }
        }
        scanner.close();
    }

    private static void studentLogin(Registration registration, Scanner scanner) {
        System.out.println("\n========== ОЮУТАН НЭВТРЭХ ==========");
        System.out.print("Оюутны код: ");
        String studentCode = scanner.nextLine().trim();
        System.out.print("Нууц үг: ");
        String password = scanner.nextLine().trim();

        Student student = registration.findStudent(studentCode);

        if (student == null) {
            System.out.println("Оюутан олдсонгүй!");
            return;
        }

        if (!password.equals(student.password)) {
            System.out.println("Нууц үг буруу!");
            return;
        }

        System.out.println("Амжилттай нэвтэрлээ!");
        System.out.println("Тавтай морилно уу, " + student.name + "!\n");
        studentMenu(student, registration, scanner);
    }


    private static void studentMenu(Student student, Registration registration, Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n========== ОЮУТНЫ ЦЭС ==========");
            System.out.println("1. Миний мэдээлэл харах");
            System.out.println("2. Миний үзэж байгаа хичээлүүд");
            System.out.println("3. Миний дүнгүүд");
            System.out.println("4. Миний голч дүн (GPA)");
            System.out.println("0. Буцах");
            System.out.println("================================");
            System.out.print("Сонголт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayStudentInfo(student, registration);
                    break;
                case 2:
                    displayStudentCourses(student);
                    break;
                case 3:
                    displayStudentGrades(student);
                    break;
                case 4:
                    System.out.println("\n Миний голч дүн: " + String.format("%.2f", student.GPA));
                    break;
                case 0:
                    loggedIn = false;
                    System.out.println("Оюутны цэснээс гарлаа.");
                    break;
                default:
                    System.out.println("Буруу сонголт!");
            }
        }
    }


    private static void displayStudentInfo(Student student, Registration registration) {
        System.out.println("\n========== МИНИЙ МЭДЭЭЛЭЛ ==========");
        System.out.println("Оюутны код: " + student.code);
        System.out.println("Овог нэр: " + student.name);

        String majorCode = student.getMajorCode();
        Major major = registration.findMajor(majorCode);
        if (major != null) {
            System.out.println("Мэргэжил: " + major.name + " (" + major.code + ")");
        }

        System.out.println("Голч дүн: " + String.format("%.2f", student.GPA));
        System.out.println("Үзэж байгаа хичээл: " + student.lessons.size());
        System.out.println("Унасан хичээл: " + student.countFailedCourses());
        System.out.println("====================================");
    }


    private static void displayStudentCourses(Student student) {
        System.out.println("\n========== МИНИЙ ХИЧЭЭЛҮҮД ==========");
        if (student.lessons.size() == 0) {
            System.out.println("Үзэж байгаа хичээл байхгүй.");
            return;
        }

        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            System.out.println((i + 1) + ". " + lesson.learned.name +
                    " (" + lesson.learned.code + ") - " +
                    lesson.learned.credit + " кредит");
        }
        System.out.println("=====================================");
    }

    private static void displayStudentGrades(Student student) {
        System.out.println("\n========== МИНИЙ ДҮНГҮҮД ==========");
        if (student.lessons.size() == 0) {
            System.out.println("Дүн байхгүй.");
            return;
        }

        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            System.out.printf("%d. %s - Оноо: %d, Үсэг: %s, GPA: %.1f\n",
                    (i + 1),
                    lesson.learned.name,
                    lesson.score,
                    lesson.getGrade(),
                    lesson.getGPA());
        }
        System.out.println("===================================");
    }

    private static void teacherLogin(Registration registration, Scanner scanner) {
        System.out.println("\n========== БАГШ НЭВТРЭХ ==========");

        System.out.println("\nЗааж байгаа хичээлүүд:");
        for (int i = 0; i < registration.subjectList.size(); i++) {
            Subject subject = (Subject) registration.subjectList.get(i);

            int studentCount = 0;
            for (int j = 0; j < registration.studentList.size(); j++) {
                Student student = (Student) registration.studentList.get(j);
                for (int k = 0; k < student.lessons.size(); k++) {
                    Lessons lesson = (Lessons) student.lessons.get(k);
                    if (lesson.learned.code.equals(subject.code)) {
                        studentCount++;
                        break;
                    }
                }
            }

            System.out.println((i + 1) + ". " + subject.name + " (" + subject.code +
                    ") - " + studentCount + " оюутан");
        }

        System.out.print("\nХичээлийн дугаар: ");
        int subjectChoice = scanner.nextInt();
        scanner.nextLine();

        if (subjectChoice < 1 || subjectChoice > registration.subjectList.size()) {
            System.out.println("Буруу сонголт!");
            return;
        }

        Subject selectedSubject = (Subject) registration.subjectList.get(subjectChoice - 1);

        System.out.print("Нууц үг: ");
        String password = scanner.nextLine().trim();

        if (!password.equals(selectedSubject.code)) {
            System.out.println("Нууц үг буруу!");
            return;
        }

        System.out.println("Амжилттай нэвтэрлээ!\n");
        teacherMenu(selectedSubject, registration, scanner);
    }

    private static void teacherMenu(Subject subject, Registration registration, Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n========== БАГШИЙН ЦЭС ==========");
            System.out.println("Хичээл: " + subject.name + " (" + subject.code + ")");
            System.out.println("1. Миний оюутнуудыг харах");
            System.out.println("2. Оюутан нэмэх");
            System.out.println("3. Оюутан хасах");
            System.out.println("4. Дүн оруулах/засах");
            System.out.println("5. Дүн устгах");
            System.out.println("0. Буцах");
            System.out.println("=================================");
            System.out.print("Сонголт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayTeacherStudents(subject, registration);
                    break;
                case 2:
                    addStudentToSubject(subject, registration, scanner);
                    break;
                case 3:
                    removeStudentFromSubject(subject, registration, scanner);
                    break;
                case 4:
                    updateStudentGrade(subject, registration, scanner);
                    break;
                case 5:
                    deleteStudentGrade(subject, registration, scanner);
                    break;
                case 0:
                    loggedIn = false;
                    System.out.println("Багшийн цэснээс гарлаа.");
                    break;
                default:
                    System.out.println("Буруу сонголт!");
            }
        }
    }


    private static void displayTeacherStudents(Subject subject, Registration registration) {
        System.out.println("\n========== " + subject.name + " - ОЮУТНУУД ==========");
        int count = 0;

        for (int i = 0; i < registration.studentList.size(); i++) {
            Student student = (Student) registration.studentList.get(i);

            for (int j = 0; j < student.lessons.size(); j++) {
                Lessons lesson = (Lessons) student.lessons.get(j);

                if (lesson.learned.code.equals(subject.code)) {
                    count++;
                    System.out.printf("%d. %s - Оноо: %d, Үсэг: %s, GPA: %.1f\n",
                            count,
                            student.code,
                            lesson.score,
                            lesson.getGrade(),
                            lesson.getGPA());
                    break;
                }
            }
        }

        if (count == 0) {
            System.out.println("Оюутан байхгүй.");
        }
        System.out.println("=============================================");
    }

    private static void addStudentToSubject(Subject subject, Registration registration, Scanner scanner) {
        System.out.print("\nОюутны код: ");
        String studentCode = scanner.nextLine().trim();

        Student student = registration.findStudent(studentCode);
        if (student == null) {
            System.out.println("Оюутан олдсонгүй! Шинэ оюутан үүсгэх үү? (y/n): ");
            String create = scanner.nextLine().trim();
            if (create.equalsIgnoreCase("y")) {
                student = new Student(studentCode);
                registration.studentList.add(student);
                System.out.println("Шинэ оюутан үүсгэлээ.");
            } else {
                return;
            }
        }

        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            if (lesson.learned.code.equals(subject.code)) {
                System.out.println("Энэ оюутан аль хэдийн бүртгэлтэй байна!");
                return;
            }
        }

        System.out.print("Дүн оруулах: ");
        int score = scanner.nextInt();
        scanner.nextLine();

        Lessons newLesson = new Lessons(subject, score);
        student.lessons.add(newLesson);
        student.calculateGPA();

        System.out.println("Оюутан амжилттай нэмэгдлээ!");
    }

    private static void removeStudentFromSubject(Subject subject, Registration registration, Scanner scanner) {
        System.out.print("\nХасах оюутны код: ");
        String studentCode = scanner.nextLine().trim();

        Student student = registration.findStudent(studentCode);
        if (student == null) {
            System.out.println("Оюутан олдсонгүй!");
            return;
        }

        boolean removed = false;
        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            if (lesson.learned.code.equals(subject.code)) {
                student.lessons.remove(i);
                student.calculateGPA();
                removed = true;
                break;
            }
        }

        if (removed) {
            System.out.println("Оюутан амжилттай хасагдлаа!");
        } else {
            System.out.println("Энэ оюутан хичээлд бүртгэлгүй байна!");
        }
    }

    private static void updateStudentGrade(Subject subject, Registration registration, Scanner scanner) {
        System.out.print("\nОюутны код: ");
        String studentCode = scanner.nextLine().trim();

        Student student = registration.findStudent(studentCode);
        if (student == null) {
            System.out.println("Оюутан олдсонгүй!");
            return;
        }

        boolean found = false;
        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            if (lesson.learned.code.equals(subject.code)) {
                System.out.println("Одоогийн дүн: " + lesson.score);
                System.out.print("Шинэ дүн: ");
                int newScore = scanner.nextInt();
                scanner.nextLine();

                lesson.score = newScore;
                student.calculateGPA();
                found = true;
                System.out.println("Дүн амжилттай шинэчлэгдлээ!");
                break;
            }
        }

        if (!found) {
            System.out.println("Энэ оюутан хичээлд бүртгэлгүй байна!");
        }
    }

    private static void deleteStudentGrade(Subject subject, Registration registration, Scanner scanner) {
        System.out.print("\nОюутны код: ");
        String studentCode = scanner.nextLine().trim();

        Student student = registration.findStudent(studentCode);
        if (student == null) {
            System.out.println("Оюутан олдсонгүй!");
            return;
        }

        boolean found = false;
        for (int i = 0; i < student.lessons.size(); i++) {
            Lessons lesson = (Lessons) student.lessons.get(i);
            if (lesson.learned.code.equals(subject.code)) {
                lesson.score = 0;
                student.calculateGPA();
                found = true;
                System.out.println("Дүн амжилттай устгагдлаа (0 болсон)!");
                break;
            }
        }

        if (!found) {
            System.out.println("Энэ оюутан хичээлд бүртгэлгүй байна!");
        }
    }

    private static void adminLogin(Registration registration, Scanner scanner) {
        System.out.println("\n========== АДМИН НЭВТРЭХ ==========");
        System.out.print("Нууц үг: ");
        String password = scanner.nextLine().trim();

        if (!password.equals("admin")) {
            System.out.println("Нууц үг буруу!");
            return;
        }

        System.out.println("Амжилттай нэвтэрлээ!\n");
        adminMenu(registration, scanner);
    }

    private static void adminMenu(Registration registration, Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n========== СУРГАЛТЫН АЛБАНЫ ЦЭС ==========");
            System.out.println("1. Хичээл удирдах");
            System.out.println("2. Мэргэжил удирдах");
            System.out.println("3. Оюутан удирдах");
            System.out.println("4. Дүн удирдах");
            System.out.println("5. Тайлан харах");
            System.out.println("0. Буцах");
            System.out.println("==========================================");
            System.out.print("Сонголт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    manageSubjects(registration, scanner);
                    break;
                case 2:
                    manageMajors(registration, scanner);
                    break;
                case 3:
                    manageStudents(registration, scanner);
                    break;
                case 4:
                    manageGrades(registration, scanner);
                    break;
                case 5:
                    viewReports(registration, scanner);
                    break;
                case 0:
                    loggedIn = false;
                    System.out.println("Админ цэснээс гарлаа.");
                    break;
                default:
                    System.out.println("Буруу сонголт!");
            }
        }
    }

    private static void manageSubjects(Registration registration, Scanner scanner) {
        System.out.println("\n1. Хичээл нэмэх");
        System.out.println("2. Хичээл устгах");
        System.out.println("3. Хичээл жагсаалт");
        System.out.print("Сонголт: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Хичээлийн код: ");
                String code = scanner.nextLine().trim();
                System.out.print("Хичээлийн нэр: ");
                String name = scanner.nextLine().trim();
                System.out.print("Кредит: ");
                float credit = scanner.nextFloat();
                scanner.nextLine();

                Subject newSubject = new Subject(code, name, credit);
                registration.subjectList.add(newSubject);
                System.out.println("Хичээл нэмэгдлээ!");
                break;
            case 2:
                registration.displayAllSubjects();
                System.out.print("Устгах хичээлийн дугаар: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index > 0 && index <= registration.subjectList.size()) {
                    registration.subjectList.remove(index - 1);
                    System.out.println("Хичээл устгагдлаа!");
                }
                break;
            case 3:
                registration.displayAllSubjects();
                break;
        }
    }

    private static void manageMajors(Registration registration, Scanner scanner) {
        System.out.println("\n1. Мэргэжил нэмэх");
        System.out.println("2. Мэргэжил устгах");
        System.out.println("3. Мэргэжил жагсаалт");
        System.out.print("Сонголт: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Мэргэжлийн код: ");
                String code = scanner.nextLine().trim();
                System.out.print("Мэргэжлийн нэр: ");
                String name = scanner.nextLine().trim();

                Major newMajor = new Major(code, name);
                registration.majorList.add(newMajor);
                System.out.println("Мэргэжил нэмэгдлээ!");
                break;
            case 2:
                registration.displayAllMajors();
                System.out.print("Устгах мэргэжлийн дугаар: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index > 0 && index <= registration.majorList.size()) {
                    registration.majorList.remove(index - 1);
                    System.out.println("Мэргэжил устгагдлаа!");
                }
                break;
            case 3:
                registration.displayAllMajors();
                break;
        }
    }

    private static void manageStudents(Registration registration, Scanner scanner) {
        System.out.println("\n1. Оюутан нэмэх");
        System.out.println("2. Оюутан устгах");
        System.out.println("3. Оюутан жагсаалт");
        System.out.print("Сонголт: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Оюутны код: ");
                String code = scanner.nextLine().trim();

                Student newStudent = new Student(code);
                registration.studentList.add(newStudent);
                System.out.println("Оюутан нэмэгдлээ!");
                break;
            case 2:
                System.out.print("Устгах оюутны код: ");
                String deleteCode = scanner.nextLine().trim();
                boolean removed = false;
                for (int i = 0; i < registration.studentList.size(); i++) {
                    Student s = (Student) registration.studentList.get(i);
                    if (s.code.equals(deleteCode)) {
                        registration.studentList.remove(i);
                        removed = true;
                        System.out.println("Оюутан устгагдлаа!");
                        break;
                    }
                }
                if (!removed) {
                    System.out.println("Оюутан олдсонгүй!");
                }
                break;
            case 3:
                registration.displayAverageGPA();
                break;
        }
    }

    private static void manageGrades(Registration registration, Scanner scanner) {
        System.out.println("\n1. Дүн нэмэх/засах");
        System.out.println("2. Дүн устгах");
        System.out.println("3. Бүх дүнгийн жагсаалт");
        System.out.print("Сонголт: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Оюутны код: ");
                String studentCode = scanner.nextLine().trim();
                Student student = registration.findStudent(studentCode);

                if (student == null) {
                    System.out.println("Оюутан олдсонгүй!");
                    return;
                }

                registration.displayAllSubjects();
                System.out.print("Хичээлийн дугаар: ");
                int subjectIndex = scanner.nextInt();
                scanner.nextLine();

                if (subjectIndex < 1 || subjectIndex > registration.subjectList.size()) {
                    System.out.println("Буруу сонголт!");
                    return;
                }

                Subject subject = (Subject) registration.subjectList.get(subjectIndex - 1);
                System.out.print("Дүн: ");
                int score = scanner.nextInt();
                scanner.nextLine();

                boolean found = false;
                for (int i = 0; i < student.lessons.size(); i++) {
                    Lessons lesson = (Lessons) student.lessons.get(i);
                    if (lesson.learned.code.equals(subject.code)) {
                        lesson.score = score;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    Lessons newLesson = new Lessons(subject, score);
                    student.lessons.add(newLesson);
                }

                student.calculateGPA();
                System.out.println("Дүн амжилттай хадгалагдлаа!");
                break;

            case 2:
                System.out.print("Оюутны код: ");
                String delStudentCode = scanner.nextLine().trim();
                Student delStudent = registration.findStudent(delStudentCode);

                if (delStudent == null) {
                    System.out.println("Оюутан олдсонгүй!");
                    return;
                }

                displayStudentGrades(delStudent);
                System.out.print("Устгах дүнгийн дугаар: ");
                int lessonIndex = scanner.nextInt();
                scanner.nextLine();

                if (lessonIndex > 0 && lessonIndex <= delStudent.lessons.size()) {
                    delStudent.lessons.remove(lessonIndex - 1);
                    delStudent.calculateGPA();
                    System.out.println("Дүн устгагдлаа!");
                }
                break;

            case 3:
                registration.displayStudentsBySubject();
                break;
        }
    }

    private static void viewReports(Registration registration, Scanner scanner) {
        System.out.println("\n1. Мэргэжлээр статистик харах");
        System.out.println("2. Хичээлээр статистик харах");
        System.out.println("3. Дундаж голч дүн харах");
        System.out.print("Сонголт: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                registration.displayStudentsByMajor();
                break;
            case 2:
                registration.displayStudentsBySubject();
                break;
            case 3:
                registration.displayAverageGPA();
                break;
        }
    }
}
