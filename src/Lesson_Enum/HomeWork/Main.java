package Lesson_Enum.HomeWork;

import Lesson_Enum.enums.Days;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (Days value : Days.values()) {
            System.out.println(value);
        }

        while (true){

            System.out.println("Күндү тандаңыз (MONDAY, TUESDAY, ...):");
            String input = scanner.nextLine().toUpperCase();
            Days days = Days.valueOf(input);
            switch (days){
                case MONDAY:
                    System.out.println(Days.MONDAY.lessons());
                    break;
                case TUESDAY:
                    System.out.println(Days.TUESDAY.lessons());
                    break;
                case WEDNESDAY:
                    System.out.println(Days.WEDNESDAY.lessons());
                    break;
                case THURSDAY:
                    System.out.println(Days.THURSDAY.lessons());
                    break;
                case FRIDAY:
                    System.out.println(Days.FRIDAY.lessons());
                    break;
                case SATURDAY:
                    System.out.println(Days.SATURDAY.lessons());
                    break;
                case SUNDAY:
                    System.out.println(Days.SUNDAY.lessons());
                    break;
                default:
                    System.out.println("Gundor 1 - 7 cheyin bolushu kerek");
            }



        }



    }
}