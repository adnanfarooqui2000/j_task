//Circular prime number
import java.util.Scanner;
class circular{
public static void main(String args[]){
int c,d;
c=0;
Scanner S=new Scanner(System.in);
System.out.println("enter any digit :");
d=S.nextInt();
while(c!=1){
          d=c/10;
           c++;    
            }
if(c%10!=0){
   System.out.println("this is circular prime number");
           }
else{
   System.out.println("this is not circular prime number");
           }
    }
 }