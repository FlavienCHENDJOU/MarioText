package com.flavien.personnages;

import java.awt.Image;

import javax.swing.ImageIcon;

import com.flavien.jeuxMario.Main;
import com.flavien.objects.Objet;

public class Personnages {


	//*****  variable *****?//
	private int hauteur , largeur;
	private int x , y;
	private boolean marche;
	private boolean VersDroite;
	private int compteur;
	private boolean vivant;
	
	//***** constructeur *****//
	public Personnages(int x, int y , int largeur, int hauteur ) {
		
		this.x=x;
		this.y=y;
		this.largeur=largeur;
		this.hauteur=hauteur;
		this.compteur=0;
		this.VersDroite=true;
		this.marche=false;
		this.vivant= true;
		
	}

	//***** getteur *****//
	public int getX() {return x;}
	
	public int getY() {return y;}
	
	public int getHauteur() {return hauteur;}
	
	public int getLargeur() {return largeur;}
    
	public boolean getVersDroite() {return VersDroite;}
	
	public boolean getMarche() {return marche;}
    
	public int getCompteur() {return compteur;}
  
    public boolean getVivant() {return vivant ;}
    
	//***** setteur *****//
    public void setX(int x) {this.x = x;}
    
    public void setY(int y) {this.y = y;}
	
    public void setHauteur(int hauteur) {this.hauteur = hauteur;}
    
    public void setLargeur(int largeur) {this.largeur = largeur;}
    
    public void setMarche(boolean marche) {this.marche = marche;}
    
    public void setVersDroite(boolean versDroite) {VersDroite = versDroite;}
    
    public void setCompteur(int compteur) {this.compteur = compteur;}
    
    public void setVivant(boolean vivant) {this.vivant=vivant;}
	
    //***** methodes *****//
    public Image marche( String nom , int frequence){
    	
    	String str;
    	ImageIcon ico;
    	Image img;
    	
    	if(this.marche==false  ) { 
    		if(this.VersDroite==true) { str="/image/"+nom+"droit.png";}
    		                   else {  str="/image/"+nom+"gauche.png";}
    	}else {
    		this.compteur++;
    		  if(this.compteur/frequence==0) {
    			  if(this.VersDroite==true) { str="/image/"+nom+"droit.png";}
                                       else {  str="/image/"+nom+"gauche.png";}
    		  }else {
    			  if(this.VersDroite==true) { str="/image/"+nom+"droitmarche.png";}
                                      else {  str="/image/"+nom+"gauchemarche.png";}
    		  }
    		  if(this.compteur/frequence==2) this.compteur=0;
    	}
    	
    	ico=new ImageIcon(getClass().getResource(str));
        img=ico.getImage();
        return img;
    }

    public void deplacement() {
        
    	if(Main.scene.getXpos()>=0) { this.x= this.x - Main.scene.getDx();}
    }
    
    //contact des objet avec mario
    protected  Boolean contactAvant(Objet objet) {
    		if(this.x+this.largeur <  objet.getX()|| this.x+this.largeur > objet.getX()+5
    				||this.y+this.hauteur<=objet.getY()|| this.y >= objet.getY()+objet.getHauteur() ) {	return false;}
    		else { return true; }
    	}
    
    protected  Boolean contactArrier(Objet objet) {
    		if(this.x > objet.getX()+ objet.getLargeur() || this.x +this.largeur < objet.getX()+objet.getLargeur()-5
    				||this.y+this.hauteur<=objet.getY()|| this.y >= objet.getY()+objet.getHauteur() ) {	return false;}
    		else { return true; }
    	}
    protected boolean contactDessous(Objet objet) {
    	if(this.x+this.largeur< objet.getX()+5 || this.x  > objet.getX()+objet.getLargeur()-5
    			 ||this.y+ this.hauteur < objet.getY() || this.y+ this.hauteur > objet.getY()+5 ) { return false; }
    			else { return true; }
    		          	
    }
    
    protected  Boolean contactDessus(Objet objet) {
		if(this.x+this.largeur< objet.getX()+5 || this.x  > objet.getX()+objet.getLargeur()-5
		 ||this.y< objet.getY()+ objet.getHauteur()  || this.y > objet.getY()+ objet.getHauteur() +5 ) { return false; }
		else { return true; }
	   }
    
   
      public Boolean proche (Objet objet) {
		if(this.x> objet.getX()+objet.getLargeur()+10 || this.x+ this.largeur < objet.getX()-10 ) {	return false;}
		else { return true; }
      }
      
      //contact des objects entre eux
      protected  Boolean contactAvantPer(Personnages personnage) {
    	  if(this.getVersDroite()==true) {
  		           if(this.x+this.largeur <  personnage.getX()|| this.x+this.largeur > personnage.getX()+5
  				    ||this.y+this.hauteur<=personnage.getY()|| this.y >= personnage.getY()+personnage.getHauteur()  ) {	return false;}
  	            	else { return true; }
    	  } else {return false;}
  	  }
  
      protected  Boolean contactArrierPer(Personnages personnage) {
    	  if(this.x > personnage.getX()+ personnage.getLargeur() || this.x +this.largeur < personnage.getX()+personnage.getLargeur()-5
    	    		||this.y+this.hauteur<=personnage.getY()|| this.y >= personnage.getY()+personnage.getHauteur()) {	return false;}
    		else { return true; }
    	}

      protected boolean contactDessousPer(Personnages personnage) {
      	if(this.x+this.largeur<personnage.getX()|| this.x  > personnage.getX()+personnage.getLargeur()
      			 ||this.y+ this.hauteur <personnage.getY() || this.y+ this.hauteur >personnage.getY() ) { return false; }
      			else {  return true; }
      		          	
      }
    
      public Boolean prochePer (Personnages personnage) {
  		if(this.x> personnage.getX()+personnage.getLargeur()+10 || this.x+ this.largeur < personnage.getX()-10   ) {	return false;}
  		else {  return true; }
        }

	
}
