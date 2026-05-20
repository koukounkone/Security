import com.nulabinc.zxcvbn.Zxcvbn;
import java.util.Scanner;



public class security {
   public static void main(String[] args){
        //Entrer du mot de passe par l'utilisateur
       Scanner entrer= new Scanner(System.in);
       System.out.println("Entrez un mot de passe svp : ");

       // Lecture et detection du niveau de fiabilité
       String motDPass = entrer.nextLine();
       Zxcvbn verifie = new Zxcvbn();

       Strength result = zxcvbn.measure(motDPass);

       int niveau = result.getSore();




   }

}