//write a java Program to print spy number?
import java.util.Scanner;
class spy{
public static void main(String args[]){
int t;
Scanner S=new Scanner(System.in);
System.out.println("Enter Any Number :");
t=S.nextInt();
int sum=0;
int m=1;
int num=t;
while(num>0){
      int rm=num%10;
         sum=sum+rm;
           m=m*rm;
          num=num/10;
            }
System.out.println("Sum of digits :"+sum);
System.out.println("Multliplication of digits :"+m);
if(sum==m){
   System.out.println(t+"this is spy number");
          }
else{
  System.out.println("this is not spy number");
    }
  }
}