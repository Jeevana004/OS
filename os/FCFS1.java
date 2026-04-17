import java.util.*;
class FCFS1{
public static void main(String[]args){
Scanner obj=new Scanner(System.in);
System.out.println("enter the no of elements");
int n=obj.nextInt();
int bt[]=new int[n];
System.out.println("enter"+n+"Burst times");
 for(int i=0;i<n;i++){
 bt[i]=obj.nextInt();
}
int wt[]=new int[n];
int tat[]=new int[n];
wt[0]=0;
for(int i=1;i<n;i++)
wt[i]=wt[i-1]+bt[i-1];
System.out.println("PID\tBT\tWT\tTAT");
   for(int i=0;i<n;i++)
System.out.println((i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
}