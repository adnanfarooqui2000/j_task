//twisted prime number ?
import java.util.Scanner;
class twisted{
public static void main(String args[]){
int a,re,sum=0,t=0;
Scanner S=new Scanner(System.in);
System.out.println("ENTER ANY NUMBER :");
a=S.nextInt();
do{
re=a%10;
sum=sum*10+re;
a=a/10;
  }while(a!=0);
for(int q=2;q<=sum/2;q++){
                if((sum%q)==0){
                              t=1;
                               break;
                               }
System.out.println(q);
if(t==0){
System.out.println("Twisted Prime Number");
        }
else{
System.out.println("Not Twisted Prime Number");
    }
                         }
}

}