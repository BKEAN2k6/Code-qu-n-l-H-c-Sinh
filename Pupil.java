package HocSinh;

import java.util.Date;public class Pupil extends  Person {
  protected   String level;
  protected   double scored;


public Pupil(String id, String name, Date birthDay, boolean gender, String level, double scored){
    super(id,  name, birthDay, gender);
    this.level = level;
    this.scored = scored;
}

    public void setLevel(String level) {
        this.level = level;
    }
    public void setScored(double scored) {
        this.scored = scored;
    }
    public String getLevel() {
        return level;
    }
    public double getScored() {
        return scored;
    }
public String toString(){
    return "[" + getLevel() + "," + getScored() + "]";

}
public String evaluate() {
        if (scored >= 8.0){
            return "GIỎI";
        }
        if (scored >= 5.0) {
            return "KHÁ";
        }
       
        return "YẾU";
}

}