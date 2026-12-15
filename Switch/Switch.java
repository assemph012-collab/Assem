

// برنامج للتفاعل مع المستخدم من خلاله يتحكم اي عملية تنفز الجمع الطرح الضرب

import java.util.Scanner;
public class SWITCH {
    public static void main (String [] args){

        Scanner input = new Scanner (System.in);

        System.out.print(" Enter number1 Add \n OR \n Enter number2 Nge \n OR \n Enter number3 Mul \n \n    \\\\\\\\\\\\ \"Enter The Number\": ");
        //السطر دا بيقول للمستخدم دخل الرقم واحد او اتنين او تلاته وكل رقم ليه عملية معينه سواء جمع او طرق او ضرب

        int grade = input.nextInt();//بياخد القيمة اللي المستخدم دخلها ويحفظها عندو

        int num1 , num2;
        /*بعرف متغيريب من نوع int لان هستخدمهم اكثر من مره داخل البرنامج
        ...علشان مش ينفع استخدم متغيرين او اسمين ;متشابهين زي بعض كذي مره في Switch*/
        switch (grade){

            case 1: //لو المستخدم ادخل رقم واحد هينفس الCESE دي
                System.out.print("Enter num1: "); //بقول للمستخدم ادخل الرقم الاول
                num1 = input.nextInt(); //احفظلي قيمة الرقم الاول هنا
                System.out.print("Enter num2: "); //ادخل الرقم الثاني
                num2 = input.nextInt(); //احفظلي قيمة الرقم الثاني هنا
                System.out.println(num1+num2);  break; //اجمعلي الرقم الاول والثاني اللي انت دخلتهم

            case 2: //لو المستخدم ادخل رقم اثنين هينفس الCESE دي
                System.out.print("Enter num1: ");//بقول للمستخدم ادخل الرقم الاول
                num1 = input.nextInt();//احفظلي قيمة الرقم الاول هنا
                System.out.print("Enter num2: ");//ادخل الرقم الثاني
                num2 = input.nextInt();//احفظلي قيمة الرقم الثاني هنا
                System.out.println(num1-num2);  break;//اجمعلي الرقم الاول والثاني اللي انت دخلتهم

            case 3://لو المستخدم ادخل رقم ثلاثه هينفس الCESE دي
                System.out.print("Enter num*: "); //بقول للمستخدم ادخل الرقم اللي عاوز تضربه في نفسه
                int num = input.nextInt();//احفظلي قيمة الرقم هنا
                // int num2 = input,nextInt();

                if (num > 0) //هنا بحطله شرط وبقوله لو الرقم اللي انت دخلته دا اكبر من الصفر اطبع .. ياعني من الاخر هو عاوز الرقم يكون موجب
                    System.out.println(num*num);  break;


            default ://لو مفيش اي حاجه اتنفذت من اللي فوق دا كله اطبع للمستخدم لااااا
                System.out.println("Noooo");


        }

    }
}