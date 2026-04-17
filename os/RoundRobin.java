import java.util.Scanner;
public class RoundRobin{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("enter number of processes:");
int n=sc.nextInt();
int[] bt=new int[n];
int[] rt=new int[n];
int[] wt=new int[n];
int[] tat=new int[n];
System.out.println("enter burst time for each process:");
for(int i=0;i<n;i++)
{
bt[i]=sc.nextInt();
rt[i]=bt[i];
}
System.out.println("enter time quantum:");
int quantum=sc.nextInt();
int time=0;
boolean done;
do{
 done=true;
for(int i=0;i<n;i++){
if(rt[i]>0){
done=false;
if(rt[i]>quantum){
time+=quantum;
rt[i]-=quantum;
}else{
time+=rt[i];
wt[i]=time-bt[i];
rt[i]=0;
}
}
}
}while(!done);
for(int i=0;i<n;i++){
tat[i]=bt[i]+wt[i];
}
System.out.println("\nP\tBT\tWT\tTAT");
for(int i=0;i<n;i++){
System.out.println((i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
sc.close();
}
}