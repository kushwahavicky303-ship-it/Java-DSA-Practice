package Strings;

public class CountDigitLettersSpecial {
    public static void main(String args[]){
        System.out.println("Count Letters, Digits and Special Characters");
        String str = "java@234#programming! ";
        int letters =0;
        int special =0;
        int spaces =0;
        int digits =0;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                letters++;
            }
            else if((ch>='0' && ch<='9')){
                digits++;
            }
            else if (ch==' ') {
                spaces++;
            }
            else{
                special++;
            }
        }
        System.out.println("letters: " +letters);
        System.out.println("digits: " +digits);
        System.out.println("spaces: " +spaces);
        System.out.println("special: " +special);
    }
}
