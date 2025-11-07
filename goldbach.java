//Q1. Goldbach number Program
import java.util.Scanner;
class goldbach{
public static void main(String args[]){
int N;
int c=0;
int odd=3;
int sum=0;    
Scanner S=new Scanner(System.in); 
System.out.println("Enter any Digit :");
N=S.nextInt();
for(int i=0;i<=N;i++){
                    if(N%i==0){
                             c++;
                               }
                     }

if(N<=9||N>=50){
  System.out.println("Out Of Range");
        }
else if(N%2!=0){
  System.out.println("Number is Odd");
        }
else{
  System.out.println("Prime Pairs Are:");
        }
while
System.out.println(odd);
System.out.println(sum);
  }
}