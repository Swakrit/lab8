import java.util.Scanner;
public class string_functions {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string here : ");
        String str = sc.nextLine();
        System.out.println("Uppercase : " +str.toUpperCase());
        System.out.println("lowercase : " +str.toLowerCase());
        System.out.println("Reverse of the strng is : ");
        char ch , ch_2;
        for(int i = str.length() - 1; i >= 0 ; i-- ){
            ch = str.charAt(i);
            System.out.print(ch);
        }

        boolean pal = true;
        for(int i = 0; i < (str.length()/2) ; i++){
            ch = str.charAt((0+i));
            ch_2 = str.charAt((str.length()-1) - i);
            if(ch != ch_2){
                pal = false;
                break;
            }

        }
        if(pal == true){
            System.out.println("\nYour string is pallindrom ");
        }
        else{
            System.out.println("\nYour string is not pallindrom ");
        }
        System.out.println("\nEnter the character you want to search : ");
        char x = sc.next().charAt(0);
        System.out.println("character " +x +" found at (" +str.indexOf(x) +") ");
        System.out.println("Total numbers of words : " +str.length());
        int vowel = 0 , cons =0;

        for(int i = 0 ; i < str.length() ; i++){
            ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ){
                vowel++;
            }
            else{
                cons++;
            }


        }
        System.out.println("vowels : " +vowel);
        System.out.println("Consonants : " +cons);

    }
}