/*
 * Emilie VANDECASTEELE
 * Projet culture numérique : Jeu style mastermind
 */
package jeumastermind;

import java.util.Scanner;

/**
 *
 * @author emili
 */
public class JeuMastermind {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean rejouer = true;
            
            System.out.println("Bienvenue dans le Jeu Mastermind Couleurs ");
            
            while (rejouer) {
                CouleurMastermind partie = new CouleurMastermind(10);
                boolean victoire = false;
                
                afficherLegende();
                System.out.println("Trouvez la combinaison de " + CouleurMastermind.TAILLE + " couleurs. Vous avez 10 essais !");
                
                while (!partie.partieFinie(victoire)) {
                    System.out.println("\nEssais restants : " + partie.getEssaisRestants());
                    char[] proposition = lireProposition(scanner);
                    
                    System.out.println("Votre proposition : " + CouleurMastermind.formaterCombinaison(proposition));
                    int[] resultat = partie.evaluerProposition(proposition);
                    
                    System.out.println("Bien places : " + resultat[0] + " | Mal places : " + resultat[1]);
                    
                    if (partie.estVictoire(resultat)) {
                        victoire = true;
                        System.out.println("Bravo ! Vous avez trouve la combinaison secrete !");
                    }
                }
                
                if (!victoire) {
                    System.out.println("\nPerdu ! Le code secret etait : " + partie.getCodeSecretColore());
                }
                
                System.out.print("\nVoulez-vous rejouer ? (oui/non) : ");
                String reponse = scanner.next().trim().toLowerCase();
                rejouer = reponse.equals("oui") || reponse.equals("o");
            }
            
            System.out.println("Merci d'avoir joue !");
        }
    }

    private static void afficherLegende() {
        System.out.println("\nCouleurs disponibles :");
        System.out.println("  " + CouleurMastermind.colorerLettre('R') + " = Rouge | " + CouleurMastermind.colorerLettre('V') + " = Vert | " + CouleurMastermind.colorerLettre('B') + " = Bleu");
        System.out.println("  " + CouleurMastermind.colorerLettre('J') + " = Jaune | " + CouleurMastermind.colorerLettre('M') + " = Magenta | " + CouleurMastermind.colorerLettre('C') + " = Cyan");
    }

    private static char[] lireProposition(Scanner scanner) {
        char[] prop = new char[CouleurMastermind.TAILLE];
        boolean valide = false;

        while (!valide) {
            System.out.print("Entrez " + CouleurMastermind.TAILLE + " lettres separees par des espaces (ex: R V B J) : ");
            valide = true;

            for (int i = 0; i < CouleurMastermind.TAILLE; i++) {
                if (!scanner.hasNext()) {
                    valide = false;
                    break;
                }
                String token = scanner.next().trim();
                if (token.length() != 1 || !CouleurMastermind.estCouleurValide(token.charAt(0))) {
                    System.out.println("Entree invalide : utilisez uniquement R, V, B, J, M ou C et mettez un espace entre les lettres.");
                    scanner.nextLine();
                    valide = false;
                    break;
                }
                prop[i] = Character.toUpperCase(token.charAt(0));
            }
        }
        return prop;
    }  
}
