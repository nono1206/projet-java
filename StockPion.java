//Sneha
import javax.swing.*;
import java.awt.*;

public class StockPion extends JPanel {
    private Case[][] monStockPion;
    private CouleurPion couleur;

    public StockPion(CouleurPion couleur) {
    	this.couleur=couleur;
    	setLayout(new GridLayout(6,2));
    	this.monStockPion=new Case[6][2];
    	
    	for(int i=0; i<6; i++) {
            for(int j=0; j<2; j++) {
            	Case c= new Case(Color.pink, j, i, 1);   //créer une case vide c
            	Pion p= new Pion(couleur);               //créer un pion p de la couleur utilisé plus haut 
            	c.setPion(p);                            //mettre le pion p dans la case c
            	monStockPion[i][j]= c;                   //mettre la case vide dans le tableau 
            	add(c);                                  //afficher les cases
            }
        }
    }
}
