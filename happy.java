//Q1. Happy Number
//A happy number is a natural number in a given number base that eventually reaches 1
//when iterated over the perfect digital invariant function for. Those numbers that do not
//end in 1 are -unhappy numbers.

import java.util.Scanner;
class happy{
public static void main(String args[]){
int q;
int n=0;
int sum=0;

Scanner S=new Scanner(System.in);
System.out.println("Enter Any Digit :");
q=S.nextInt();
sum=q*q;
n=q;
while(n!=q){
System.out.println(n);
n++;
}
}
System.out.println("Sum :"+sum);
if(q%2==0){
   System.out.println("Happy Number");
          }
else{
   System.out.println("Unhappy Number");
          }

  }
}
