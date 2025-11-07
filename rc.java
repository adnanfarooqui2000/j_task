//Write a java program to print row wise & column wise sum
import java.util.Scanner;
class rc{
public static void main(String args[]){
int a[][]=new[3][3];
Scanner S=new Scanner(System.in);
int r,c;
for(r=0;r<a[0].length;r++){
         for(c=0;c<a[0].length;c++){
                       System.out.println("Enter Element Index of"+r+c+": ");
   a[r][c]=S.nextInt();
                                    }
                          }
for(r=0;r<a[0].length;r++){
         for(c=0;c<a[0].length;c++){
                       System.out.printf("\t%d",a[r][c]);
   System.out.println("");
                                    }
                          }
  }
}
