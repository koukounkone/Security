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

       //condition de Verification du niveau de fiabiliter du mot de passe
       if(scre<3){
           System.out.println("Le Mot de passe est faible");
       }
       else {
           System.out.println("Le Mot de passe est robuste: ");
       }
       System.out.println("Temps estimé de cassage :");

       System.out.println(result.getCrakTimesDisplay());



   }

}