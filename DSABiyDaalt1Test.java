package BD1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class DSABiyDaalt1Test {

    private ArrayLinearList arrayList;
    private Chain chain;
    private Student student;
    private Subject subject;
    private Registration registration;

    @BeforeEach
    public void setUp() {
        arrayList = new ArrayLinearList();
        chain = new Chain();
        student = new Student("CYS24D001", "Энхбилэг Доржсэмбэ", "CYS24D001");
        subject = new Subject("F.CSM202", "Object Oriented Programming", 3);
        registration = new Registration();
    }

    @Test
    public void testArrayLinearList() {
        arrayList.add("Test1");
        arrayList.add("Test2");
        arrayList.add("Test3");

        assertEquals(3, arrayList.size(), "ArrayLinearList хэмжээ буруу");
        assertEquals("Test1", arrayList.get(0), "0 индекс буруу");
        assertEquals("Test2", arrayList.get(1), "1 индекс буруу");
        assertEquals("Test3", arrayList.get(2), "2 индекс буруу");

        System.out.println("ТЕСТ 1 АМЖИЛТТАЙ: ArrayLinearList зөв ажиллаж байна");
    }

    @Test
    public void testChain() {
        chain.add("Apple");
        chain.add("Banana");
        chain.add("Cherry");

        assertEquals(3, chain.size(), "Chain хэмжээ буруу");
        assertEquals("Apple", chain.get(0), "Chain 0 индекс буруу");
        assertEquals("Banana", chain.get(1), "Chain 1 индекс буруу");
        assertEquals("Cherry", chain.get(2), "Chain 2 индекс буруу");

        System.out.println("ТЕСТ 2 АМЖИЛТТАЙ: Chain зөв ажиллаж байна");
    }

    @Test
    public void testStudentGPA() {
        Subject subject1 = new Subject("F.CSM202", "OOP", 3);
        Subject subject2 = new Subject("F.CSM203", "Data Structures", 3);

        Lessons lesson1 = new Lessons(subject1, 91);
        Lessons lesson2 = new Lessons(subject2, 88);

        student.lessons.add(lesson1);
        student.lessons.add(lesson2);
        student.calculateGPA();

        assertEquals(3.55f, student.GPA, 0.1, "GPA буруу тооцоологдсон");

        System.out.println("ТЕСТ 3 АМЖИЛТТАЙ: Student GPA зөв тооцоологдож байна");
    }

    @Test
    public void testLessonsGrade() {

        Lessons lesson1 = new Lessons(subject, 96);
        assertEquals("A", lesson1.getGrade(), "96 оноо A байх ёстой");

        Lessons lesson2 = new Lessons(subject, 95);
        assertEquals("A-", lesson2.getGrade(), "95 оноо A- байх ёстой");

        Lessons lesson3 = new Lessons(subject, 88);
        assertEquals("B+", lesson3.getGrade(), "88 оноо B+ байх ёстой");

        Lessons lesson4 = new Lessons(subject, 84);
        assertEquals("B", lesson4.getGrade(), "84 оноо B байх ёстой");

        Lessons lesson5 = new Lessons(subject, 50);
        assertEquals("F", lesson5.getGrade(), "50 оноо F байх ёстой");

        System.out.println("ТЕСТ 4 АМЖИЛТТАЙ: Lessons үсгэн дүн зөв гарч байна");
    }

    @Test
    public void testRegistrationFindStudent() {
        Student student1 = new Student("CYS24D001", "Доржсэмбэ", "pass1");
        Student student2 = new Student("AIH24D002", "Болд", "pass2");

        registration.studentList.add(student1);
        registration.studentList.add(student2);

        Student found = registration.findStudent("CYS24D001");
        assertNotNull(found, "Оюутан олдох ёстой");
        assertEquals("CYS24D001", found.code, "Оюутны код буруу");
        assertEquals("Доржсэмбэ", found.name, "Оюутны нэр буруу");

        Student notFound = registration.findStudent("XXX99D999");
        assertNull(notFound, "Байхгүй оюутан null байх ёстой");

        System.out.println("ТЕСТ 5 АМЖИЛТТАЙ: Registration оюутан хайлт зөв ажиллаж байна");
    }
}
