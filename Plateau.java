//nosayba
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.String.valueOf;

public class Plateau extends JPanel {
 
    private Case[][] monPlateau;
    private Pion pionPris;
    private Case casePionPris;
    public Plateau() {
    	setLayout(new GridLayout(6, 5));
        monPlateau = new Case[6][5];
    	
    	for (int i = 0; i < 6; i++) {
    		for (int j = 0; j < 5; j++) {
    			Case c = new Case(Color.white,j, i, 0);
    			monPlateau[i][j] = c;
    			add(c);
    		}
    	}
	
    }

    
    public boolean isIn(Case c){
    	//n
    	for (int i =0;i < 6; i++) {
    		for (int j =0; j < 5; j++) {
    			if (monPlateau[i][j] == c) {
    				return true;
    			}
    		}
    	}
    	return false;
	
    }

    public int coupValide(Case dep, Case arr) {//Teste si la Pion qui est en dep peut de deplacer en arr : renvoie 0 si deplacement interdit, 1 si deplacement valide, 2 si prise valide
	// n
    	if (dep.getPion() == null || arr.getPion() != null) {
    		return 0; // pas de pion au départ ou arrivée occcupée 
    	} 
    	if (verifieDeplacementVert(dep, arr) || verifieDeplacementHor(dep, arr)){
    		
    		return 1;// déplacement
    	}
    	if (verifieDeplacementVertPrise(dep, arr) || verifieDeplacementHorPrise(dep, arr)) {
    		return 2;
    	}
    	return 0;
    
    	}
    
    
    //Sneha
    public boolean verifieDeplacementVertPrise(Case dep, Case arr){
    	if (!arr.isOccupe() && dep.isOccupe() && dep.getPion().getCouleur()== Yote.joueur && casePrise(dep, arr) != null && dep.getAbscisse() == arr.getAbscisse() && Math.abs(dep.getOrdonnee() - arr.getOrdonnee()) == 2) {
    		return true;
    	}
    	return false;
    }

    //Sneha
    public boolean verifieDeplacementHorPrise(Case dep, Case arr){
    	//vérifier que la case d'arrivé est vide, de dépare est ocupée et que c'est la couleur du joueur, que le pion du milieu est ennemie, vérifier que arr est sur la meme ligne et est à 2 cases de dep
    	if (!arr.isOccupe() && dep.isOccupe() && dep.getPion().getCouleur()== Yote.joueur && casePrise(dep, arr) != null && dep.getOrdonnee() == arr.getOrdonnee() && Math.abs(dep.getAbscisse() - arr.getAbscisse()) == 2){
        	return true;
        	}
    	return false;
    }

    //Sneha
    public boolean verifieDeplacementVert(Case dep, Case arr){
	if (!arr.isOccupe() && dep.isOccupe() && dep.getPion().getCouleur()== Yote.joueur && dep.getAbscisse() == arr.getAbscisse() && Math.abs(dep.getOrdonnee() - arr.getOrdonnee()) == 1) {
		return true;
	}
	return false;
    }

    //Sneha
    public boolean verifieDeplacementHor(Case dep, Case arr){
    	if (!arr.isOccupe() && dep.isOccupe() && dep.getPion().getCouleur()== Yote.joueur && dep.getOrdonnee() == arr.getOrdonnee() && Math.abs(dep.getAbscisse() - arr.getAbscisse()) == 1){     //vérifier que la case d'arrivé est vide, de dépare est ocupée et que c'est la couleur du joueur, vérifier que arr est sur la meme ligne et est  colée à dep
    	return true;
    	}
    	return false;
    }


    //Sneha
    public Case casePrise(Case dep, Case arr){
    	int v = Math.abs(dep.getAbscisse() - arr.getAbscisse());
        int w = Math.abs(dep.getOrdonnee() - arr.getOrdonnee());

        // Une prise = un saut de 2 cases en ligne droite
        boolean sautDroit = (v == 2 && w == 0) || (v == 0 && w == 2);
        if (!sautDroit || !dep.isOccupe()) {
            return null;
        }

        // coordonnées de la case du milieu par moyenne
        int x = (dep.getAbscisse() + arr.getAbscisse()) / 2;
        int y = (dep.getOrdonnee() + arr.getOrdonnee()) / 2;
        Case milieu = monPlateau[y][x]; // ligne colonne

        // milieu occupé d'un pion de couleur opposé a celui du jouheur
        if (milieu.isOccupe() && milieu.getPion().getCouleur() != dep.getPion().getCouleur()) {
            return milieu;
        }
        return null;
    }


   public boolean jouerCoupPrise(Case dep, Case arr) {
       //n
	   if (coupValide(dep, arr) != 2) {
   		return false;
	   }
	   Yote.casePrise = casePrise(dep, arr); // case du pion sauté 
	   Pion pris = Yote.casePrise.getPion();
	   pionPris = pris;
	   casePionPris = Yote.casePrise;
	   
	   arr.setPion(dep.getPion());  // déplacement
	   dep.setPion(null);
	   Yote.casePrise.setPion(null); // retrait du pion sauté 
	   
	   if (Yote.joueur == CouleurPion.blanc) {
		   Yote.nbPionNoir--;
	   }else {
		   Yote.nbPionBlanc--;
	   }
	   Yote.etat = 2;
	   repaint();
	   return true;
	   
	   }

    public  boolean jouerCoup(Case dep, Case arr){
    	
    	//n
    	if (arr.getPion() != null) {
    		return false;
    	}
    	
    	if (dep.getTypeCase() == 0 && coupValide(dep, arr) != 1) {
    		return false;
    	}
    	arr.setPion(dep.getPion());
 	   	dep.setPion(null);
 	   	pionPris = null;  // un deplacement ne prend rien 
 	   	
 	   	if (Yote.joueur == CouleurPion.blanc) {
 	   		Yote.joueur = CouleurPion.noir;
 	   	}else {
 	   		Yote.joueur = CouleurPion.blanc;
 	   	}
 	   		Yote.etat = 0;
 	   		repaint();
 	   		return true;
 	   		

    }

    public void annulerCoup(Case dep, Case arr) {
	// n
    if (arr.getPion() == null) {
    	return; // rien à annuler 
    }
    // Le pion revient à son point de départ 
    	Yote.joueur = arr.getPion().getCouleur();// ce joueur rejoue 
    	dep.setPion(arr.getPion());  //le pion revient au départ
    	arr.setPion(null);
    	
    // Si c'était une prise, on remet le pion capturé 
    	if (pionPris != null) { //c'était une prise
    		casePionPris.setPion(pionPris);
    		if (pionPris.getCouleur() == CouleurPion.noir) {
    			Yote.nbPionNoir++;
    		}else {
    			Yote.nbPionBlanc++;
    		}
    		pionPris = null;
    		
    	}
    	Yote.etat = 0 ;
    	repaint();
    	
    }

    public void reinitialiser() {
    	
	//n
    //1.On vide toutes les cases du plateau
    	for (int i =0; i < 6;i++) {
    		for (int j = 0; j < 5;j++) {
    			monPlateau[i][j].setPion(null);
    			monPlateau[i][j].setBorder(Yote.empty);
    			
    		}
    	}
    	
    	Yote.nbPionBlanc = 12;
    	Yote.nbPionNoir = 12;
    	Yote.joueur = CouleurPion.blanc;
    	Yote.etat = 0;
    	Yote.caseDep = null;
    	Yote.caseArr = null;
    	Yote.casePrise = null;
    	pionPris = null;
    	
    	//3.On redessine
    	repaint();
    }
    
}
