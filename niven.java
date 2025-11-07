//Write a program to input a number. Check and display whether it is a Niven number or not.
import java.util.Scanner;
class niven{
public static void main(String args[]){
int x,num,r;
int sum=0;
Scanner S=new Scanner(System.in);
System.out.println("ENTER ANY NUMBER");
x=S.nextInt();
num=x;
do{
r=num%10;
sum=sum+r;
num=num/10;
System.out.println("value :"+r);

  }while(num>0);
System.out.println("Sum Of Disites is :"+sum);
if(x%sum==0){
       System.out.println("NIVEN NUMBER");
            }
else{
System.out.println("NOT A NIVER NUMBER");
     }
  }
}