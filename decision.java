import java.util.Scanner;
class decision {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    
    System.out.println("enter age:");
    int age=sc.nextInt();
    
    if(age>19)
        System.out.println("Eligible ");
    else
        System.out.println("Not Eligible");
}
    
}