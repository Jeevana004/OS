import java.util.Scanner;
public class Mvt{
public static void main(String args[]){
int totalMemory,processSize,process;
Scanner sc=new Scanner(System.in);
System.out.print("Enter the Total Memory Available ");
totalMemory=sc.nextInt();
System.out.print("Enter no of process ");
process=sc.nextInt();
for(int i=1;i<=process;i++)
{
System.out.println("Enter memory Required for process "+i+":");
processSize=sc.nextInt();
if(processSize<=totalMemory){
System.out.println("Process "+i+" is allocated memory");
totalMemory=totalMemory-processSize;
System.out.println("Remaining MEmory: "+totalMemory);
}
else{
System.out.println("Process "+i+" Cannot be allocated memory");
}
}
}
}