package Strings;

public class CountWords {
    public static void main(String args[]){
        System.out.println("Counting words:");
        String str = "You are a Good person ";
        String[] words = str.trim().split("\\s+");
        System.out.println("Total Words: " +words.length);
    }
}
