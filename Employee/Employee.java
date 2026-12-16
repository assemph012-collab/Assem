

import java.util.Scanner;

public class Employee {

    public static void main(String[] args) { // دي نقطة بداية تشغيل البرنامج

        Scanner input = new Scanner(System.in); // بنجهز أداة إدخال البيانات

        System.out.print("Enter Employee Name: "); // بنطلب اسم العامل
        String name = input.nextLine(); // بنخزن اسم العامل

        System.out.print("Enter Basic Salary: "); // بنطلب المرتب الأساسي
        double basicSalary = input.nextDouble(); // بنخزن المرتب الأساسي

        System.out.print("Enter Increase Percentage: "); // بنطلب نسبة الزيادة بالمية
        double increasePercentage = input.nextDouble(); // بنخزن نسبة الزيادة

        System.out.print("Enter Bonus: "); // بنطلب قيمة المكافأة
        double bonus = input.nextDouble(); // بنخزن قيمة المكافأة

        System.out.print("Enter Deduction Percentage: "); // بنطلب نسبة الخصم بالمية
        double deductionPercentage = input.nextDouble(); // بنخزن نسبة الخصم

        // بنتأكد إن المرتب والزيادة والمكافأة والخصم مش بالسالب
        // وكمان بنتأكد إن الخصم مش أكتر من 100%
        if (basicSalary < 0 || increasePercentage < 0 ||
                bonus < 0 || deductionPercentage < 0 ||
                deductionPercentage > 100) {

            System.out.println("Invalid Input!"); // بنظهر رسالة لو البيانات غلط

        } else {

            double increaseAmount = basicSalary * increasePercentage / 100;
            // بنحسب قيمة الزيادة الفعلية من المرتب الأساسي

            double salaryBeforeDeduction = basicSalary + increaseAmount + bonus;
            // بنجمع المرتب الأساسي والزيادة والمكافأة قبل الخصم

            double deductionAmount = salaryBeforeDeduction * deductionPercentage / 100;
            // بنحسب قيمة الخصم من إجمالي المرتب

            double netSalary = salaryBeforeDeduction - deductionAmount;
            // بنطرح الخصم عشان نعرف المرتب النهائي

            System.out.println("\n----- Salary Report -----"); // بنطبع عنوان التقرير

            System.out.println("Employee Name: " + name); // بنعرض اسم العامل

            System.out.printf("Basic Salary: %.2f%n", basicSalary);
            // بنعرض المرتب الأساسي برقمين بعد العلامة العشرية

            System.out.printf("Increase Amount: %.2f%n", increaseAmount);// بنعرض قيمة الزيادة

            System.out.printf("Bonus: %.2f%n", bonus);// بنعرض قيمة المكافأة

            System.out.printf("Salary Before Deduction: %.2f%n", salaryBeforeDeduction);
            // بنعرض المرتب بعد الزيادة والمكافأة وقبل الخصم

            System.out.printf("Deduction Amount: %.2f%n", deductionAmount);// بنعرض قيمة الخصم

            System.out.printf("Net Salary: %.2f%n", netSalary);// بنعرض المرتب النهائي اللي العامل هيستلمه

        }

        input.close(); // بنقفل Scanner بعد ما خلصنا استخدامه

    }

}
