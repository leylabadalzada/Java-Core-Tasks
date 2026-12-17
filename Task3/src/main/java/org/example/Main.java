package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        int[] arr = {23, 41, 12, 56, 32, 2, 34, 5, 7};

        System.out.println("Original array:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        int temp = 0;
//        //Task 1. Verilmis array-i artan ve azalan qaydada sirala.
//
//        //azalan sira
        System.out.println("\nDescending");
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] < arr[j]){
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
//        //artan sira
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
//
        System.out.println("\nAscending");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

//
//        //Task 3. Indexe gore swap
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter two indices");
        int targ = 0, index1 = sc.nextInt(), index2 = sc.nextInt();

        if((index1 > arr.length) || (index1 < 0) || (index2 > arr.length) || (index2 < 0)) System.out.println("Out of Index");
        targ = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = targ;

        System.out.println("\nSwaped indexes");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        //Task 4. Yalniz cutleri saxla tekleri sil.
        //a. size is constant, buna gore ya tekleri 0-laya bilerem
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] % 2 != 0) arr[i] = 0;
//        }

        //b. alternativ yeni array yarada bilerem.
        int counter = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0) counter++;
        }
        int index = 0,  evenArr[] = new int[counter];
        for(int element : arr){
            if(element % 2 == 0){
                evenArr[index++] = element;
            }
        }


        System.out.println("\n");
        for(int i = 0; i < evenArr.length; i++){
            System.out.print(evenArr[i] + " ");
        }
    }

}
