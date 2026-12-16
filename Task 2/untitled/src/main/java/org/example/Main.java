package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // Task 1. 10 olculu array yarat, elementlerini ekrana cap et
        int[] arr = {10, 25, 37, 40, 50, 61, 70, 85, 90, 100};
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("\n");

        //Task 2. Arrayin butun elementlerinin cemini ve ededi ortasini tap.
        int sum = 0;
        double avg = 0.0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        avg = (double) sum / arr.length;
        System.out.println("Sum: " + sum + "\nAverage: " + avg);

        System.out.println("\n");
        //Task 3. Arrayin nece cut, nece tek ededi oldugunu tap
        int oddCounter = 0, evenCounter = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 0) continue;
            else if(arr[i] % 2 == 0) evenCounter++;
            else oddCounter++;
        }

        System.out.println("Odd numbers: " + oddCounter + "\nEven numbers: " + evenCounter);

        System.out.println("\n");
        //Task 4. Arrayin en boyuk ve en kicik elementini tap.
        int min = arr[0], max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(max < arr[i]) max = arr[i];
            if(min > arr[i]) min = arr[i];
        }
        System.out.println("Min value: "+min + " Max value: "+max);

        //Task 5. Arrayin elementlerini sondan evvele dogru cap et.
        for(int i = arr.length - 1; i > 0; i--){
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n");

        //Task 6. Istifadeci bir eded daxil edir. Bu eded arraydadirsa indexsini yoxla, yoxdursa "Tapilmadi" yaz.
        System.out.print("Enter the digit: ");
        Scanner sc = new Scanner(System.in);
        var index = sc.nextInt();
        if((index == 0) || (index > arr.length - 1)) System.out.println("Tapilmadi");
        else System.out.println(index);
    }
}
