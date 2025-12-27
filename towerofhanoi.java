import java.util.Scanner;

public class towerofhanoi{
    static void hanoi(int n,char source,char helper,char destination){
        if(n==1){
            System.out.println("move disk 1 from"+ source +"to"+ destination);
            return;
        }
        hanoi(n-1,source,helper,destination);
        System.out.println("move disk"+ n +"source" + source + "destination"+ destination);
        hanoi(n-1,destination,helper,source);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("enter the value of a disk:");
        hanoi(n,'A','B','C');
    }
}