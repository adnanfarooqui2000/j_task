import java.util.Scanner;
class lcm{
public static void main(String args[]){
int a,b;
 int sum=0;
Scanner S=new Scanner(System.in);
System.out.println("enter digit :");
a=S.nextInt();
b=S.nextInt();
sum=a/b;
if(b%2==0){
System.out.println("LCM :");
          }
else{
System.out.println("NO LCM :");
          }
 }
}