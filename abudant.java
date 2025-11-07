//An Abundant number is a number for which the sum of its proper factors is greater than the number itself. Write a program to input a number and check and print whether it is an Abundant number or not.

import java.util.Scanner;
class abudant{
public static void main(String args[]){
int a;
int Sum=0;
Scanner S=new Scanner(System.in);
System.out.println("ENTER ANY NUMBER :");
a=S.nextInt();
for(int q=1; q<a;q++){
         if(a%q==0){
                Sum=Sum+q;
           System.out.println("SUM VALUE :"+q);
                    }
                      }
         if(Sum>a){
          System.out.println("THIS IS ABUDANT NUMBER :");
                  }
        else{
         System.out.println("NOT A ABUDANT NUMBER :");
             }
    }
}