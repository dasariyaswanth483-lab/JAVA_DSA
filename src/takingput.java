import java. util.Scanner;
public class takingput {
    static void main(){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter fistnum: ");
        int fistnum=sc.nextInt();
        System.out.println("second num: ");
        int secondnum=sc.nextInt();

        int ans=fistnum+secondnum;
        System.out.println("answer is: "+ans);
    }
}