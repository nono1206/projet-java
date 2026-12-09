import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.String.valueOf;

public class Plateau extends JPanel {
 
    private Case[][] monPlateau;

    public Plateau() {
    	setLayout(new GridLayout(6, 5));
        monPlateau = new Case[6][5];
    	
    	for (int i = 0; i < 6; i++) {
    		for (int j = 0; j < 5; j++) {
    			Case c = new Case(Color.white,j, i, 1);
    			monPlateau[i][j] = c;
    			add(c);
    		}
    	}
	
    }

    public boolean isIn(Case c){
    	if (typeCase == 0){
    		return True;
    		}
    	else {
    		return False;
    	}
	
    }

    public int coupValide(Case dep, Case arr) {//Teste si la Pion qui est en dep peut de deplacer en arr : renvoie 0 si deplacement interdit, 1 si deplacement valide, 2 si prise valide
	// A completer
    	if (Case dep !=  Case arr) {
    		return 0;
    	}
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


    //Nos
    public Case casePrise(Case dep, Case arr){
	// A completer : renvoit la case du milieux
    }


   //Nos
   public void jouerCoupPrise(Case dep, Case arr) {
       if (){// A completer
    	   
       }
   }

   //Nos
    public void jouerCoup(Case dep, Case arr) {
	// A completer
    }


    //Nos
    public void annulerCoup(Case dep, Case arr) {
	// A completer
    }

    //Nos
    public void reinitialiser() {
	// A completer
    }

}
