package college_project;

public class DepartmentInfo
{
    int deptId;
    String deptName;
    String hodName;
    int totalTeachers;
    int totalStudents;
    String college;

    static String university = "RGPV";

    DepartmentInfo(int id, String name, String hod, int teachers, int students, String clg)
    {
        deptId = id;
        deptName = name;
        hodName = hod;
        totalTeachers = teachers;
        totalStudents = students;
        college = clg;
    }

    void displayDepartmentDetails()
    {
        System.out.println("Department ID : " + deptId);
        System.out.println("Department Name : " + deptName);
        System.out.println("HOD Name : " + hodName);
        System.out.println("Total Teachers : " + totalTeachers);
        System.out.println("Total Students : " + totalStudents);
        System.out.println("College : " + college);
        System.out.println("University : " + university);

    }
}
