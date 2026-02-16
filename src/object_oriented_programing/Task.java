package object_oriented_programing;

public class Task
{
    public static void main(String[] args)
    {
        StudentInfo s1 = new StudentInfo("Kartik", 20, 101, "SIRT",
                "CSE", "2025", "Bhopal", "Male",
                "8103647783", "kartik@gmail.com");

        StudentInfo s2 = new StudentInfo("Anshuman", 21, 102, "LNCT",
                "IT", "2024", "Indore", "Male",
                "9876543210", "anshu@gmail.com");

        StudentInfo s3 = new StudentInfo("Sachin", 22, 103, "TIT",
                "ECE", "2023", "Jabalpur", "Male",
                "8956472135", "sachin@gmail.com");




        s1.displayDetails();
    }
}


class StudentInfo
{
    String name;
    int age;
    int rollNumber;
    String college;
    String branch;
    String batchYear;
    String city;
    String gender;
    String phone;
    String email;

    static String university = "RGPV";
    static String state = "M.P";



    public StudentInfo(String n, int a, int rn, String clg, String br, String by, String c, String g, String ph, String e)
    {
        name = n;
        age = a;
        rollNumber = rn;
        college = clg;
        branch = br;
        batchYear = by;
        city = c;
        gender = g;
        phone = ph;
        email = e;
    }

    void displayDetails()
    {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("College : " + college);
        System.out.println("Branch : " + branch);
        System.out.println("Batch Year : " + batchYear);
        System.out.println("City : " + city);
        System.out.println("Gender : " + gender);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
    }
}
