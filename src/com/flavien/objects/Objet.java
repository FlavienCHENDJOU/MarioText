package com.flavien.objects;

import java.awt.Image;

import javax.swing.ImageIcon;

import com.flavien.jeuxMario.Main;

public class Objet {

	//*****  variable *****//
	private int x , y;
	private int hauteur , largeur;
	
	protected ImageIcon icoobjet;
	protected Image imgobjet;

	//***** constructeur *****//
	public Objet(int x, int y , int largeur, int hauteur ) {
		
		this.x=x;
		this.y=y;
		this.largeur=largeur;
		this.hauteur=hauteur;
		
		
	}

	//***** getteur *****//
	public int getX() {return x;}
	
	public int getY() {return y;}
	
	public int getHauteur() {return hauteur;}
	
	public int getLargeur() {return largeur;}

	public Image getImgObjet() { return this.imgobjet;}

    
	//***** setteur *****//
    public void setX(int x) {this.x = x;}
    
    public void setY(int y) {this.y = y;}
	
    public void setHauteur(int hauteur) {this.hauteur = hauteur;}
    
    public void setLargeur(int largeur) {this.largeur = largeur;}

 
    //***** methodes *****//
    public void deplacement() {
    
    	if(Main.scene.getXpos()>=0) { this.x= this.x - Main.scene.getDx();}
    }
    
}
