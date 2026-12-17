package Strings;

public class RemovedSpecialCharacter {
    public static void main(String args[]){
        System.out.println("removing speacial characters from String");
        String str = "Java@123#programming!";
        String result = "";
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')|| (ch>='0' && ch<='9')){
                result = result+ch;
            }
        }
        System.out.print("removed special character: "+result);
    }
}
