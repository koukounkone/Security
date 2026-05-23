import com.nulabinc.zxcvbn.Zxcvbn;
import com.nulabinc.zxcvbn.Strength;
import java.util.Scanner;



public class security {
   public static void main(String[] args){
        //Entrer du mot de passe par l'utilisateur
       Scanner entrer= new Scanner(System.in);
       System.out.println("Entrer la longueur du mot de passe : ");
       int longueur= entrer.nextInt();
       entrer.nextLine();

       System.out.println("Entrez un mot de passe svp : ");

       // Lecture et detection du niveau de fiabilité
       String motDPass = entrer.nextLine();

       // Vérification de la longueur
       while(motDPass.length() != longueur){

           System.out.println("Erreur : le mot de passe ne contient pas "
                   + longueur + " caractères.");

           System.out.print("Entrez à nouveau votre mot de passe : ");

           motDPass = entrer.nextLine();
       }


       Zxcvbn verifie = new Zxcvbn();

       Strength result = verifie.measure(motDPass);

       int niveau = result.getScore();

       //condition de Verification du niveau de fiabiliter du mot de passe
       if(niveau<3){
           System.out.println("Le Mot de passe est faible");
       }
       else {
           System.out.println("Le Mot de passe est robuste: ");
       }
       System.out.println("Temps mis pour casser le mot de passe :");

       System.out.println(result.getCrackTimesDisplay());



   }

}