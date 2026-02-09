package com.flavien.objects;

import java.awt.Image;

import javax.swing.ImageIcon;

import com.flavien.jeuxMario.Main;

public class Piece extends Objet {

	//*****  variable *****//
    private int compteur=0;

	//***** constructeur *****//
	public Piece(int x,int y) {
		
		super(x,y,35,40);
		
		icoobjet= new ImageIcon(getClass().getResource("/image/piece3.png"));
		this.imgobjet= this.icoobjet.getImage();
	}
	
	//***** getteur *****//
	
	
	//***** setteur *****//
	
	
	//***** methode *****//

	 public Image affichagepiece( ){
	    	
	    	String str;
	    	ImageIcon ico;
	    	Image img;
	    	
	    	this.compteur++;
	    	if(compteur < 100 ) { str="/image/piece.png";}
	    	else if(compteur>=100 && compteur<200 ) {  str="/image/piece2.png";}
	    	else { 
	    		   str="/image/piece3.png";
	    	    	 if(compteur==300) {compteur=0;}
	    	     }    		
	    		  
	    	
	    	ico=new ImageIcon(getClass().getResource(str));
	        img=ico.getImage();
	        return img;
	    }
}



