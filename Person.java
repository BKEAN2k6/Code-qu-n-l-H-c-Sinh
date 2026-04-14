package HocSinh;

import java.util.Date;


public class Person {
    protected     String id;
   protected  String name;
  protected   Date birthDay;
   protected  boolean gender;



    public Person() {
    }
    public Person(String id, String name, Date birthDay, boolean gender){
        this.id = id;
        this.name = name;
        this.birthDay = birthDay;
        this.gender = gender;
    }

 public String getId() {
    return id;
}
    public String getName() {
        return name;
    }
    public Date getBirthDay() {
        return birthDay;
    }
   public boolean   getGender(){
    return gender;
   }


public void setId(String id) {
    this.id = id;
}
public void setName(String name) {
    this.name = name;
}
public void setBirthDay(Date birthDay) {
    this.birthDay = birthDay;
}
public void setGender(boolean gender) {
    this.gender = gender;
}
}
