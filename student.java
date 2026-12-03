public class student {
    int registernumber ;
    String name ;
    int mark;
student(int r,String s,int m){
    registernumber=r;
    name=s;
    mark=m;
}
void display(){
    System.out.println("registernumber:"+registernumber);
    System.out.println("name:"+name);
    System.out.println("mark:"+mark);
}
void calculatemark(){
    int points=50;
    int totalmark = mark+points;
    System.out.println("totalmark:"+totalmark); 
}
public static void main(String[] args){
    student sc=new student(070,"krishnan",450);
    sc.display();
    sc.calculatemark();
}




    
}
