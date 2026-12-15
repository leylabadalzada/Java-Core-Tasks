package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        //Task 1. 1-den 20-e qeder olan butun ededleri cap et.
        System.out.println("Task 1:");
        for(int i = 1; i <= 20; i++){
            System.out.print(i + " ");
        }

        System.out.println("\n");
        System.out.println("\nTask 2:");
        //Task 2. 1-den 100-e qeder olan cut ededlerin cemini tapin ve ekrana cixarin
        int sum = 0;
        for(int i = 2; i <= 100; i += 2){
            sum += i;
        }
        System.out.println(sum);

        //Task 3. 1-den 100-e qeder olan tek ededlerin hasilini tapin ve ekrana cixarin.
        System.out.println("\nTask 3:");
        long mult1 = 1;
        for(int i = 1; i <= 100; i += 2){
            mult1 *= i;
        }
        System.out.println(mult1);

        //Task 4. 10-dan 1-e qeder ededleri azalan sirada cap edin.
        System.out.println("\nTask 4:");
        for(int i = 10; i >= 1; i--){
            System.out.print(i + " ");
        }

        System.out.println("\n");
        //Task 5. 1-den 100-e qeder olan ededlerin kvadratlari cemini hesabla
        System.out.println("\nTask 5:");
        int sum1 = 0;
        for(int i = 1; i <= 100; i++){
            sum1 += (i * i);
        }
        System.out.println(sum1);

        //Task 6. Istifadeciden n inputu alinsin ve n! hesablansin.
        System.out.println("\nTask 6:");
        System.out.print("Enter the digit: ");

        Scanner sc = new Scanner(System.in);
        var n = sc.nextInt();
        int mult2 = 1;
        for (int i = 1; i <= n; i++){
            mult2 *= i;
        }
        System.out.println(mult2);
    }
}//var digit = Console.ReadLine()
