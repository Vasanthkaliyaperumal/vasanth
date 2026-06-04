class student{
    static int marks;
}
public class Main{
    public static void main(String[] args){
       student s1 = new student();
       student s2 = new student();
       student s3 = new student();
       s1.marks = 98;
       s2.marks = 50;
       s3.marks = 100;
       student.marks = 82;
       System.out.println("s1 mark is :" + s1.marks);
       System.out.println("s2 mark is :" + s2.marks);
       System.out.println("s3 mark is :" + s3.marks);
    }
}
