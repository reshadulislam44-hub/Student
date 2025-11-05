import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.Scanner;

class rec {
    String name;
    int roll;
    int [] marks= new int[3];


 rec(String name ,int roll){
     this .name= name ;
     this .roll= roll;

 }
 void show (){
     System.out.println(name);
     System.out.println(roll);
     for (int a:marks){
         System.out.println("marks :" +a);
     }
 }

}



public class studentrecord {
    public static void main(String[] args) {
      rec s =  new rec ("reshad",12);
 Scanner input = new Scanner(System.in);
        System.out.println("enter the marks :");
        int i=0;
        for (i=0;i<s.marks.length;i++){
            s.marks [i]=  input.nextInt();

        }
        s.show();




    }


}
