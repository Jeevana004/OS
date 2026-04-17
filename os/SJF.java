import java.util.*;
public class SJF{
public static void main(String[]args){
int bt[]={9,4,3};
Arrays.sort(bt);
int n=bt.length;
int wt[]=new int[n];
int tat[]=new int[n];
wt[0]=0;
for(int i=1;i<n;i++)
wt[i]=wt[i-1]+bt[i-1];
for(int i=0;i<n;i++)
tat[i]=wt[i]+bt[i];
System.out.println("BT\tWT\tTAT");
for(int i=0;i<n;i++)
System.out.println(bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
}