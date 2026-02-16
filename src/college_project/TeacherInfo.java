package college_project;

public class TeacherInfo
{
    String name;
    int age;
    int teacherId;
    String college;
    String department;
    String subject;
    int experience;
    String qualification;
    String phone;
    String email;

    static String university = "RGPV";
    static String state = "M.P";

    TeacherInfo(String n, int a, int id, String clg, String dept, String sub, int exp, String qual, String pho, String e)
    {
        name = n;
        age = a;
        teacherId = id;
        college = clg;
        department = dept;
        subject = sub;
        experience = exp;
        qualification = qual;
        phone = pho;
        email = e;

    }

    /*
    void displayTeacherDetails()
    {
        System.out.println("Teacher Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Teacher ID : " + teacherId);
        System.out.println("College : " + college);
        System.out.println("Department : " + department);
        System.out.println("Subject : " + subject);
        System.out.println("Experience : " + experience);
        System.out.println("Qualification : " +qualification);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
        System.out.println("University : " + university);
        System.out.println("State : " + state);
    }
     */


    void printTeacherTable()
    {
        System.out.println("---------------------------------------------------------------");
        System.out.println("                     TEACHER DETAILS TABLE                     ");
        System.out.println("---------------------------------------------------------------");

        System.out.printf("%-20s : %-30s\n", "Teacher Name", name);
        System.out.printf("%-20s : %-30d\n", "Age", age);
        System.out.printf("%-20s : %-30d\n", "Teacher ID", teacherId);
        System.out.printf("%-20s : %-30s\n", "College", college);
        System.out.printf("%-20s : %-30s\n", "Department", department);
        System.out.printf("%-20s : %-30s\n", "Subject", subject);
        System.out.printf("%-20s : %-30d\n", "Experience", experience);
        System.out.printf("%-20s : %-30s\n", "Qualification", qualification);
        System.out.printf("%-20s : %-30s\n", "Phone", phone);
        System.out.printf("%-20s : %-30s\n", "Email", email);
        System.out.printf("%-20s : %-30s\n", "University", university);
        System.out.printf("%-20s : %-30s\n", "State", state);

        System.out.println("---------------------------------------------------------------");
    }

}
