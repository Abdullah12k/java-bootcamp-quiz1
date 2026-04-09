import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //Q1
        System.out.println("enter the first number to compare: ");
        int fNum = input.nextInt();
        System.out.println("enter the second number to compare: ");
        int secNum = input.nextInt();
        System.out.println("enter the third number to compare: ");
        int tNum = input.nextInt();

        if (fNum > secNum && fNum > tNum){
            System.out.println("largest number is: " + fNum);
        } else if (secNum > fNum && secNum > tNum){
            System.out.println("largest number is: " + secNum);
        } else {
            System.out.println("largest number is: " + tNum);
        }
        input.nextLine();
        //Q2
        System.out.println("enter a sentence: ");
        String sentence = input.nextLine();
        System.out.println("enter a number: ( between 0 and " + (sentence.length() -1) + " )");
        int number = input.nextInt();
        System.out.println(sentence.charAt(number));

        //Q3
        int total =0;
        while (true){
            System.out.println("enter a number: (enter '-1000' to quit)");
            int n = input.nextInt();
            if (n == -1000){
                break;
            }
            total += n;
        }
        System.out.println("the total of the numbers you entered is: " + total);

        //Q4
        int[] arr = {10,-21,30,31,-25};
        for (int num: arr){
            if (num < 0){
                System.out.println(num + " is a negative number");
            } else {
                System.out.println(num + " is a positive number");
            }
        }

        //Q5
        String[] wordArray = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
        String shortestWord = wordArray[0];
        for (int i = 1; i < wordArray.length; i++){
            if (wordArray[i].length() < shortestWord.length() ){
                shortestWord = wordArray[i];
            }
        }
        System.out.println(shortestWord);
    }
}
