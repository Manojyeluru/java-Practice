import java.util.Scanner;
public class reverse{
    static String reverse(String s)
    {
        String t ="";
        for(int i=s.length()-1 ; i>=0 ; i--){
            t=t+s.charAt(i);
        }
        return t;
    } public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.println(reverse(s)); 
    }
}



//whats is this concept and explain each and every line 