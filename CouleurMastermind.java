/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeumastermind;

import java.util.Random;

/**
 *
 * @author emili
 */
public class CouleurMastermind {
    public static final String RESET = "\u001B[0m";
    public static final String ROUGE = "\u001B[31m";
    public static final String VERT = "\u001B[32m";
    public static final String JAUNE = "\u001B[33m";
    public static final String BLEU = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    
    public static final char [] COULEURS_DISPONIBLES = {'R', 'V', 'B', 'J', 'M', 'C'};
    public static final int TAILLE = 4;
    
    private final char[] codeSecret;
    private int essaisRestants;
    
    public CouleurMastermind(int essaisMax){
        this.codeSecret = new char[TAILLE];
        this.essaisRestants = essaisMax;
        genererCodeSecret();   
    }
    
    private void genererCodeSecret() {
        Random random = new Random();
        for (int i = 0; i < TAILLE; i++) {
            int index = random.nextInt(COULEURS_DISPONIBLES.length);
            codeSecret[i] = COULEURS_DISPONIBLES[index];
        }
    }
    
    public static String colorerLettre(char lettre) {
        char maj = Character.toUpperCase(lettre);
        return switch (maj) {
            case 'R' -> ROUGE + maj + RESET;
            case 'V' -> VERT + maj + RESET;
            case 'B' -> BLEU + maj + RESET;
            case 'J' -> JAUNE + maj + RESET;
            case 'M' -> MAGENTA + maj + RESET;
            case 'C' -> CYAN + maj + RESET;
            default -> String.valueOf(maj);
        };
    }
    
    public static String formaterCombinaison(char[] combinaison) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < combinaison.length; i++) {
            sb.append(colorerLettre(combinaison[i]));
            if (i < combinaison.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
    
    public int getEssaisRestants() {
        return essaisRestants;
    }

    public String getCodeSecretColore() {
        return formaterCombinaison(codeSecret);
    }
    
        public static boolean estCouleurValide(char c) {
        char maj = Character.toUpperCase(c);
        for (char autorisee : COULEURS_DISPONIBLES) {
            if (autorisee == maj) {
                return true;
            }
        }
        return false;
    }

    public int[] evaluerProposition(char[] proposition) {
        essaisRestants--;

        int bienPlaces = 0;
        int malPlaces = 0;

        boolean[] secretUtilise = new boolean[TAILLE];
        boolean[] propUtilisee = new boolean[TAILLE];

        // 1. Compter les lettres bien placees
        for (int i = 0; i < TAILLE; i++) {
            char p = Character.toUpperCase(proposition[i]);
            if (p == codeSecret[i]) {
                bienPlaces++;
                secretUtilise[i] = true;
                propUtilisee[i] = true;
            }
        }

        // 2. Compter les lettres mal placees (sans recompter deux fois la meme lettre)
        for (int i = 0; i < TAILLE; i++) {
            if (propUtilisee[i]) {
                continue;
            }
            char p = Character.toUpperCase(proposition[i]);
            for (int j = 0; j < TAILLE; j++) {
                if (!secretUtilise[j] && p == codeSecret[j]) {
                    malPlaces++;
                    secretUtilise[j] = true;
                    break;
                }
            }
        }
        return new int[]{bienPlaces, malPlaces};
    }

    public boolean estVictoire(int[] resultat) {
        return resultat[0] == TAILLE;
    }

    public boolean partieFinie(boolean victoire) {
        return victoire || essaisRestants <= 0;
    }
}
