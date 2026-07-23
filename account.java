import java.util.Scanner;
class account{
   public static void main(String[] args){
   Scanner s = new Scanner(System.in);
   int balance = s.nextInt();
   if(balance>=10000)
     System.out.println("premium account withdrawal allowed");
   else if (balance>=1000)
     System.out.println("withdrawal allowed");
   else
     System.out.println("withdrawal not allowed");
}
}