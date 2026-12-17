package Strings;

public class RemoveSpaces {
    public static void main(String args[]){
        System.out.println("Removing spaces from Strings:");
        String str = "Java is very easy";
        String result = "";
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch!=' '){
                result = result+ch;
            }
        }
        System.out.println("Romoved Spaces: " +result);
    }
}
