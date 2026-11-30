class students{
    private int student_id;
    private String student_name;
    private double marks;
    public students(int student_id,String student_name,double marks){
        this.student_id=student_id;
        this.student_name=student_name;
        this.marks=marks;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println("Studentid:" + student_id);
        System.out.println("Studentname:" + student_name);
        System.out.println("Marks:" + marks);
    }
}
public class Student {
    public static void main(String[] args) {
        students d=new students(1,"chaithu",99.5);
        d.display();
    }
    
}
