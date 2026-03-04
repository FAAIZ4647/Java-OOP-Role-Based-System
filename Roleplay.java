class SystemUser
{
    protected int id ;
    protected String name ;

    SystemUser( int id , String name )
    {
        this.id = id ;
        this.name = name ;
    }

    void showRole()
    {
        System.out.println( "System User" ) ;
    }

    void showDetails()
    {
        System.out.println( id + " " + name ) ;
    }
}

class Employee extends SystemUser
{
    double salary ;

    Employee( int id , String name , double salary )
    {
        super( id , name ) ;
        this.salary = salary ;
    }

    void showRole()
    {
        System.out.println( "Employee" ) ;
    }

    void paySalary()
    {
        System.out.println( "Salary : " + salary ) ;
    }
}

class Student extends SystemUser
{
    Course course ;
    Account account ;

    Student( int id , String name , Course course , Account account )
    {
        super( id , name ) ;
        this.course = course ;
        this.account = account ;
    }

    void showRole()
    {
        System.out.println( "Student" ) ;
    }

    void enroll()
    {
        System.out.println( "Course : " + course.courseName ) ;
    }

    void showBalance()
    {
        System.out.println( "Balance : " + account.balance ) ;
    }
}

class Course
{
    String courseName ;
    int duration ;

    Course( String courseName , int duration )
    {
        this.courseName = courseName ;
        this.duration = duration ;
    }
}

class Account
{
    int accNo ;
    double balance ;

    Account( int accNo , double balance )
    {
        this.accNo = accNo ;
        this.balance = balance ;
    }
}

public class Roleplay

{
    public static void main( String[] args )
    {
        SystemUser u1 = new Employee( 1 , "Ravi" , 30000 ) ;
        SystemUser u2 = new Student(
                2 ,
                "Aman" ,
                new Course( "Java" , 6 ) ,
                new Account( 101 , 15000 )
        ) ;

        u1.showRole() ;
        u1.showDetails() ;

        u2.showRole() ;
        u2.showDetails() ;

        Employee e = (Employee) u1 ;
        e.paySalary() ;

        Student s = (Student) u2 ;
        s.enroll() ;
        s.showBalance() ;
    }
}