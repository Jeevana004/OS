import java.util.Scanner;
class Process{
int id,bt,priority;
}
public class PriorityScheduling{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.print("enter number of processes:");
int n=sc.nextInt();
Process[]p=new Process[n];
for(int i=0;i<n;i++){
p[i]=new Process();
p[i].id=i+1;
System.out.print("enter burstTime for process"+(i+1)+":");
p[i].bt=sc.nextInt();
System.out.print("enter priority for process"+(i+1)+":");
p[i].priority=sc.nextInt();
}
//sorting based on priority
for(int i=0;i<n-1;i++){
for(int j=i+1;j<n;j++){
if(p[i].priority>p[j].priority){
Process temp=p[i];
p[i]=p[j];
p[j]=temp;
}
}
}
int[]waitingTime=new int[n];
int[]trunaroundTime=new int[n];
waitingTime[0]=0;
for(int i=1;i<n;i++){
waitingTime[i]=p[i-1].bt+waitingTime[i-1];
}
for(int i=0;i<n;i++){
trunaroundTime[i]=waitingTime[i]+p[i].bt;
}
System.out.println("\n Process \tPriority \tburstTime \twaitingTime \tturnaroundTime");
for(int i=0;i<n;i++){
System.out.println(p[i].id+"\t\t"+p[i].priority+"\t\t"+p[i].bt+"\t\t"+waitingTime[i]+"\t\t"+trunaroundTime[i]);
}
sc.close();
}
}