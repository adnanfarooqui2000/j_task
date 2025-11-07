//Q1. Goldbach number Program
import java.util.Scanner;
class goldbach{
public static void main(String args[]){
int N;
int i=5;
Scanner S=new Scanner(System.in); 
System.out.println("Enter any Digit :");
N=S.nextInt();
while(i<=N){
           i++;
            }
if(N%10==0){
    System.out.println("Golden Bach Number");
           }
else{
    System.out.println("Not A Golden Bach Number");
           }
  }
}