// public class Spattern {
//     public static void main(String[] args) {
//         for (int i = 1; i <= 5; i++) {
//             for (int j = 1; j <= 5; j++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }


import java.util.Scanner;
public class Spattern{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the n value:  ");
        int n = s.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i*j < 10){
                    System.out.print("0");
                }
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }
}

