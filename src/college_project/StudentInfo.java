package college_project;

public class StudentInfo
{
    String name;
    int age;
    int rollNumber;
    String college;
    String branch;
    String batchYear;
    String gender;
    String phone;
    String email;
    String fatherName;
    String motherName;

    static String university = "RGPV";
    static String state = "Madhya Pradesh";


    StudentInfo(String n, int a, int rn,
                String clg, String br, String by,
                String g, String pho, String e,
                String fn, String mn)
    {
        name = n;
        age = a;
        rollNumber = rn;
        college = clg;
        branch = br;
        batchYear = by;
        gender = g;
        phone = pho;
        email = e;
        fatherName = fn;
        motherName = mn;
    }

  /*
    void displayStudentDetail()
      {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("College : " + college);
        System.out.println("Branch : " + branch);
        System.out.println("Batch Year : " + batchYear);
        System.out.println("Gender : " + gender);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
        System.out.println("Father Name : " + fatherName);
        System.out.println("Mother Name : " + motherName);
        System.out.println("University : " + university);
        System.out.println("State : " + state);
    }
   */


    void printStudentTable()
    {
        System.out.println("---------------------------------------------------------------");
        System.out.println("                     STUDENT DETAILS TABLE                     ");
        System.out.println("---------------------------------------------------------------");

        System.out.printf("%-20s : %-30s\n", "Name", name);
        System.out.printf("%-20s : %-30d\n", "Age", age);
        System.out.printf("%-20s : %-30d\n", "Roll Number", rollNumber);
        System.out.printf("%-20s : %-30s\n", "College", college);
        System.out.printf("%-20s : %-30s\n", "Branch", branch);
        System.out.printf("%-20s : %-30s\n", "Batch Year", batchYear);
        System.out.printf("%-20s : %-30s\n", "Gender", gender);
        System.out.printf("%-20s : %-30s\n", "Phone", phone);
        System.out.printf("%-20s : %-30s\n", "Email", email);
        System.out.printf("%-20s : %-30s\n", "Father Name", fatherName);
        System.out.printf("%-20s : %-30s\n", "Mother Name", motherName);
        System.out.printf("%-20s : %-30s\n", "University", university);
        System.out.printf("%-20s : %-30s\n", "State", state);

        System.out.println("---------------------------------------------------------------");
    }

}
