import java.util.Scanner;
public class FCFS{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of processes:");
        int n=sc.nextInt();
        System.out.println("Enter the arrival time of each process:");
        for(int i=0;i<n;i++){
            sc.nextInt();
        }
        int[] burstTime=new int[n];
        System.out.println("Enter the burst time of each process:");
        for(int i=0;i<n;i++){
            burstTime[i]=sc.nextInt();
        }
        int[] waitingTime=new int[n];
        waitingTime[0]=0;
        for(int i=1;i<n;i++){
            waitingTime[i]=waitingTime[i-1]+burstTime[i-1];
        }
        int[] turnAroundTime=new int[n];
        for(int i=0;i<n;i++){
            turnAroundTime[i]=waitingTime[i]+burstTime[i];
        }   
        System.out.println("Process\tBurst Time\tWaiting Time\tTurn Around Time");
        for(int i=0;i<n;i++){
            System.out.println((i+1)+"\t"+burstTime[i]+"\t\t"+waitingTime[i]+"\t\t"+turnAroundTime[i]);
        }
        
        
    }
}