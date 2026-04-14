package HocSinh;

public class Teacher extends Person {
   protected String subject;
  protected  double salary;
    public Teacher(String id, String name, Date birthDay, boolean gender, String subject, double salary){
        super(id, name, birthDay, gender);
        this.subject = subject;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void setSubject(String subject){
        this.subject = subject;
    }
    public double getSalary(){
        return salary;
    }
    public String getSubject(){
        return subject;
    }
    public String toString(){
        return "[" + getSubject() + "," + getSalary() + "]";
    }



}
