package Strings.Stringbasics;

import java.util.Scanner;

public class String01 {
    public static void main(String args[]){
        System.out.println("String basics 01");
        System.out.println("Hello"+40+50);
        System.out.println(10+20+30+"Hello");
        char[] arr ={'a','b','c','d','e','f'};
        System.out.println(arr);
        String s = "hello world i am a java developer";
        System.out.println(s.length());

        //Taking Input
        Scanner sc = new Scanner(System.in);
        String x = sc.next();//it read the whole spring and print it
        System.out.println(x);
//        String str = sc.next();
//        System.out.println(str);it reads only before space

    }
}
