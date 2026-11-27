

// برنامج: يحسب درجه الطالب ومقدار نجاحه

import java.util.Scanner;
public class Student{
    public static void main(String [] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");// بياخد اسم الطالب
        String name = input.nextLine();//مكان تخزين اسم الطالب

        System.out.print("Enter grade: ");//بياخد درجه الطالب
        double grade = input.nextDouble();//مكان تخزين درجة الطالب

        System.out.println("===== Student Information =====");// جملة تبان علي الشاشه تعرف المستخدم ان دي معلومات الطالب
        System.out.println("Student Name: " + name );//طباعه علي الشاشه اسم الطالب
        System.out.println("Student Grade: " + grade );// طباعه علي الشاشه درجة الطالب

        if( grade >= 50  && grade <= 65 ) {  // لو درجة الطالب مابين 50 الي 65 تطبعلي انه مقبول
            System.out.println("Result: Acceptable");}// مقبول

         else if( grade <= 66  && grade >= 75 ){  // لو درجة الطالب مابين 66 الي 75 تطبعلي انه جيد
             System.out.println("Result: Good");} // جيد

          else if( grade >= 76 && grade <= 85 ){  // لو درجة الطالب مابين 76 الي 85 تطبعلي انه جيد جدا
                System.out.println("Result: Very Good");} // جيد جدا

            else if( grade >= 86 && grade <= 100 ){  // لو درجة الطالب مابين 86 الي 100 تطبعلي انه ممتاز
                System.out.println("Result: Excellent");} // ممتاز

       else {   // لو متحققش كل اللي فوق دا نفز الالس دي.... وان الطالب راسيب
            System.out.println("Result: Precipitate"); // راسب
        }

       input.close();

    }
}