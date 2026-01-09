package rockpapers;
import java.util.Scanner;
import java.util.Random;
public class rockpapers {
    public static void main(String[] args) {
        System.out.println("Enter you move: 0:rocke 1:paper or 2:scissor:");
        Scanner sc = new Scanner(System.in);
        int usermove = sc.nextInt();
        Random rd= new Random();
        int computermove = rd.nextInt(3);
        if(usermove == computermove )
        {
            System.out.printf("tie");
        }
        else if((usermove== 0 && computermove ==2)||(usermove==1 && computermove==0)||(usermove==2&& computermove ==1))
        {
            System.out.println("You win");
        }
        else{
            System.out.println("computer wins");
        }
       System.out.println("computer move was:"+ computermove);
       if(computermove==0){
        System.out.println("rock");
       }
       else if(computermove==1)
       {
        System.out.println("paper");    
       }
       else if(computermove==2){
        System.out.println("scissors");
       }

        
}
}
