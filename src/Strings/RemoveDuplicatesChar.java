package Strings;

public class RemoveDuplicatesChar {
    public static void main(String args[]){
        System.out.println("removing duplictes character from a String");
        String str = "success";
        String result = "";
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(result.indexOf(ch)==-1){
                result = result+ch;
            }
        }
        System.out.println("Original String: "+str);
        System.out.println("After remove duplicates: " +result);
    }
}
