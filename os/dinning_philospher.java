import java.util.Scanner;
import java.util.concurrent.Semaphore;
public class dinning_philospher{
static int n=5;
static Semaphore[]fork=new Semaphore[n];
static void takefork(int i){
try{
fork[i].acquire();
fork[(i+1)%n].acquire();
System.out.println("phiosopher"+(i+1)+"is eating");
}catch(InterruptedException e){
e.printStackTrace();
}
}
static void putfork(int i){
fork[i].release();
fork[(i+1)%n].release();
System.out.println("philospher"+(i+1)+"finished eating and released forks");
}
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
for(int i=0;i<n;i++){
fork[i]=new Semaphore(1);
}
int choice,p;
while(true){
System.out.println("\n..Dining philospher menu..");
System.out.println("1.Philospher wants to eat");
System.out.println("2.philospher finished eating\n");
System.out.println("3.exit");
System.out.println("enter choice:");
choice=sc.nextInt();
switch(choice){
case 1:
System.out.println("enter philosopher number(1-5):");
p=sc.nextInt()-1;
takefork(p);
break;
case 2:
System.out.print("enter philospher number(1-5):");
p=sc.nextInt()-1;
putfork(p);
break;
case 3:
System.out.println("exiting program..");
System.exit(0);
default:
System.out.println("invalid choice!");
}
}
}
}