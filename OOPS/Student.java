package OOPS;

public class Student {
    String name;
    int rno;
    int percent;
    static  int noOfStudents;

    public Student(String name, int rno, int percent){
        this.name = name;
        this.rno = rno;
        this.percent = percent;
        noOfStudents++;
    }

    public int getRno(){
      return   rno;
    }

    public void setRno(int rno){
        this.rno = rno;
    }

    public Student(){

    }
}

