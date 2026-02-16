package college_project;

public class Task
{
    public static void main(String[] args)
    {

        System.out.println("----------------------STUDENTS DETAILS ------------------------------");
        StudentInfo s1 = new StudentInfo("Kartik Adlak", 22, 101, "SIRT", "CSE",
                "2022", "Male", "8103647783",
                "kartik@gmail.com", "Eknath Adlak", "Devku Adlak");

        StudentInfo s2 = new StudentInfo("Anshuman Dawande ", 23, 102, "LNCT", "EX",
                "2022", "Male", "8083447783",
                "anshu123@gmail.com", "Pramod Dawande", "Premlata Dawande");

        s1.printStudentTable();
        s2.printStudentTable();

        System.out.println();
        System.out.println();
        System.out.println();


        System.out.println("-------------------TEACHER DETAILS-------------------------");
        TeacherInfo t1 = new TeacherInfo("Anshuman", 25, 501, "SIRT", "CSE",
                "Java Programmingn", 5, "M.Tech", "8523697845", "anshu@gmail.com");

        TeacherInfo t2 = new TeacherInfo("Anup", 29, 502, "LNCT", "AIML",
                "Machine Learning", 3, "Phd", "8894904743", "anup123@gmail.com");


           t1.printTeacherTable();
        System.out.println();
           t2.printTeacherTable();
    }
}
