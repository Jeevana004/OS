import java.util.Scanner;
public class Mft{
public static void main(String args[]){
int totalMemory,block,noOfBlocks,processSize,process;
Scanner sc=new Scanner(System.in);
System.out.print("Enter the Total Memory Size ");
totalMemory=sc.nextInt();
System.out.print("Enter Block Size ");
block=sc.nextInt();
noOfBlocks=totalMemory/block;
System.out.print("Enter no of process ");
process=sc.nextInt();
for(int i=1;i<=process;i++)
{
System.out.println("Enter memory Required for process "+i+":");
processSize=sc.nextInt();
if(processSize<=block && noOfBlocks>0){
System.out.println("Process "+i+" is allocated memory");
noOfBlocks--;
}
else{
System.out.println("Process "+i+" Cannot be allocated memory");
}
}
}
}