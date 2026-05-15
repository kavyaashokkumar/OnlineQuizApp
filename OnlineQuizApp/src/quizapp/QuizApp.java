package quizapp;

import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("===== ONLINE QUIZ APPLICATION =====");
        System.out.println();

        // Question 1
        System.out.println("Q1. What does CPU stand for?");
        System.out.println("A. Central Process Unit");
        System.out.println("B. Central Processing Unit");
        System.out.println("C. Computer Personal Unit");
        System.out.println("D. Central Processor Utility");

        System.out.print("Enter your answer: ");
        char answer1 = sc.next().charAt(0);

        if(answer1 == 'B' || answer1 == 'b') {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer!");
        }

        System.out.println();

        // Question 2
        System.out.println("Q2. Which language is used for Android development?");
        System.out.println("A. Java");
        System.out.println("B. Python");
        System.out.println("C. HTML");
        System.out.println("D. C");

        System.out.print("Enter your answer: ");
        char answer2 = sc.next().charAt(0);

        if(answer2 == 'A' || answer2 == 'a') {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer!");
        }

        System.out.println();

        // Final Score
        System.out.println("===== QUIZ COMPLETED =====");
        System.out.println("Your Score: " + score + "/2");

        sc.close();
    }
}