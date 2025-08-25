package Lesson_Enum.Task2;

import Lesson_Enum.enums.Region;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        for (Region value : Region.values()) {
            System.out.println(value);
        }

        while (true){

            System.out.print("Бир сан кириниз: ");
            switch (new Scanner(System.in).nextInt()){
                case 1: System.out.println(Region.CHUY.featuresOfRegions());break;
                case 2: System.out.println(Region.TALAS.featuresOfRegions());break;
                case 3: System.out.println(Region.NARYN.featuresOfRegions());break;
                case 4: System.out.println(Region.YSSYK_KOL.featuresOfRegions());break;
                case 5: System.out.println(Region.JALALABAD.featuresOfRegions());break;
                case 6: System.out.println(Region.OSH.featuresOfRegions());break;
                case 7: System.out.println(Region.BATKEN.featuresOfRegions());break;
                default:
                    System.out.println("1 - 7 арасында сан тандай аласыз");
            }
        }
    }
}
