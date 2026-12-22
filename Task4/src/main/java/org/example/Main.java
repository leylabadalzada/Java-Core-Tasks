package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //Task 1. Arraylar
        //İkinci ən böyük element: Tam ədədlərdən ibarət array verilib.
        // Arrayı sıralamadan ikinci ən böyük elementi tapın.

        int max = 0, numbers[] = {12, 31, 12, 45, 9, 77, 34, 32, 45, 9, 7};


        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] < numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        System.out.println(numbers[1]);


        //Task 2.Dublikatları silmək: Sıralanmış arraydan təkrarlanan elementləri silin
        // və yalnız unikal elementlərdən ibarət yeni array qaytarın
        System.out.println("\n");
        //birinci taskda onsuz sortlamisam
        int uniqueCount = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (i == 0 || numbers[i] != numbers[i - 1]) {
                uniqueCount++;
            }
        }

        int[] uniqueNumbers = new int[uniqueCount];
        int index = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (i == 0 || numbers[i] != numbers[i - 1]) {
                uniqueNumbers[index] = numbers[i];
                index++;
            }
        }

        for (int number : uniqueNumbers) {
            System.out.print(number + " ");
        }

        System.out.println("\n");
        //Task 3.
        System.out.println(add(2, 4));
        ;

        //Task 4.
        System.out.println(isEven(2));
        System.out.println(isEven(3));
        System.out.println(isEven(0));

        //Task 5.
        System.out.println("Max is " + max(3, 4, 2));
        System.out.println("Max is " + max(3, 3, 2));
        System.out.println("Max is " + max(3, 2, 2));

        //Task 6. Faktorial
        System.out.println("Faktorial is: " + faktorial(4));

        //Task 7.
        System.out.println(toUpper("salam"));
    }

    //Task 3. Methodlar
    //İki ədəd qəbul edib onların cəmini qaytaran add(a, b) metodu yazın.

    static int add(int a, int b) {
        return a + b;
    }

    //Task 4. Verilmiş ədədin cüt olub-olmadığını yoxlayan və
    // boolean qaytaran isEven(n) metodu yazın.
    static boolean isEven(int number) {
        return number != 0 ? number % 2 == 0 : false;
    }

    //Task 5. Üç ədəddən ən böyüyünü qaytaran max(a, b, c) metodu yazın.

    static int max(int a, int b, int c) {
        return (a >= b && a >= c) ? a : (b >= a && b >= c) ? b : c;
    }

    //Task 6. Faktorial: n ədədinin faktorialını qaytaran factorial(n) metodunu əvvəl dövrlə, sonra rekursiya ilə yazın.
    static long result = 1;
    static long faktorial(int n){

//        if(n > 0) {
//             result *= n;
//            faktorial(n-1);
//        }
//        return result;

        return n > 0 ? n * faktorial(n-1) : 1;
    }

    //Task 7. Böyük hərflə çap: İstifadəçidən söz alın və onu tam böyük hərflərlə çap edin. (Məsələn, "salam" → "SALAM")
    static String toUpper(String word){
        return word.toUpperCase();
    }

    //Task 8. Simvolun sayı: Verilmiş sözdə müəyyən bir simvolun (məsələn, 'a') neçə dəfə işləndiyini tapın.


}

