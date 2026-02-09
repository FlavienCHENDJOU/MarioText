package com.flavien.personnages;

import java.awt.Image;
import javax.swing.ImageIcon;

import com.flavien.jeuxMario.Main;
import com.flavien.objects.Objet;
import com.flavien.objects.Piece;

public class Mario extends Personnages{
	
	 
		//*****  variable *****?//
		private Image imgmario;
		private ImageIcon iconmario;
		private Boolean saut;
		private Boolean sebaisse;
		private int compteur;
		private int compteurMort;
		
		
		//****** constructeur *****//
		public Mario(int x , int y) {

			super (x , y , 49, 80);
			this.saut=false;
			this.sebaisse=false;
			this.compteur=0;
			this.iconmario = new ImageIcon(getClass().getResource("/image/mariodroitmarche.png"));
		    this.imgmario = this.iconmario.getImage();
		    this.compteurMort=0;
		}


		// ***** getteur *****//
		public Image getImgmario() {return imgmario; }

		public Boolean getSaut() {return saut;}
		
		public Boolean getSebaisse() {return sebaisse;}
		
		// *****  setteur *****//
		public void setSaut(Boolean saut) {this.saut = saut;}
	
		public void setSebaisse(Boolean sebaisse) {this.sebaisse= sebaisse;}
		
		// ***** methodes *****//
				public Image saute() {  //methode pour le saut
					ImageIcon ico ;
					Image img;		
					String str;
					
					this.compteur++;
					
					if(this.compteur <= 35) {
						//monte du saut
						if(this.getY() > Main.scene.getYsol()) {this.setY(this.getY()-6);}
						else {this.compteur=36;}
						if(this.getVersDroite()==true) {str="/image/mariodroitsaut.png";}
						else { str="/image/mariogauchesaut.png";}
						
						//descente du saut
					} else if(this.getY()+ this.getHauteur() < Main.scene.getXsol()) {this.setY(this.getY()+1);   
						if(this.getVersDroite()==true) {str="/image/mariodroitsaut.png";}
						else { str="/image/mariogauchesaut.png";}
						
						// saut termine
					}else {
						if(this.getVersDroite()==true) {str="/image/mariogauche.png";}
						else { str="/image/mariogauchesaut.png";}
						this.saut=false;
						this.compteur=0;
										
					}
					
				 ico= new ImageIcon(getClass().getResource(str));
					img= ico.getImage();
					return img;
					
				}	
					
				public Image seBaisser() {
				    ImageIcon ico;
				    Image img;
				    String str;

				    if (this.sebaisse == true) {
				        // Si la touche BAS est enfoncée, on utilise l'image "écrasée"
				        str = "/image/mariomeurt.png";
				    } else {
				        // Si on relâche la touche, il se relève et reprend son image normale selon sa direction
				        if (this.getVersDroite() == true) {
				            str = "/image/mariodroit.png";
				        } else {
				            str = "/image/mariogauche.png";
				        }
				    }

				    // Chargement de l'image
				    ico = new ImageIcon(getClass().getResource(str));
				    img = ico.getImage();
				    return img;
				}
				

	    //methode pour gerer le contact
		public void contact(Objet objet ) {
			
			//contact horizontale
			if((super.contactAvant(objet)==true && this.getVersDroite()==true ) || ( contactArrier(objet)==true && this.getVersDroite()==false)){
				Main.scene.setDx(0);
				this.setMarche(false);
				}
			
			//contact en dessous
			if(super.contactDessous(objet)==true  && this.saut==true){
				Main.scene.setXsol(objet.getY()-10);
				}else if(super.contactDessous(objet)==false ) {
					Main.scene.setXsol(310);	
					if(this.saut==false) {this.setY(230);}
				}
			
			//contact au dessus
			if(super.contactDessus(objet)==true ){
				Main.scene.setYsol(objet.getY()+objet.getHauteur());
				}else if(super.contactDessus(objet)==false && this.saut==false) {
					Main.scene.setYsol(0);	
				}
		}	
		
		public boolean contactPiece(Piece piece) {
			if(this.contactArrier(piece)==true || this.contactAvant(piece)==true || this.contactDessous(piece)==true
					|| this.contactDessus(piece)==true ) {
				return true;
			}else { return false;}
		}

		
		public void contactPer(Personnages personnage) { ;
		
			 if(super.contactDessousPer(personnage)==true ){
				personnage.setMarche(false);
			    personnage.setVivant(false);
			    } 
			if(personnage.getMarche()==true) {
			   if(super.contactArrierPer(personnage)==true  || super.contactAvantPer(personnage)==true  ){
					this.setMarche(false);
					this.setVivant(false);
			  
			      }
			 }
			 
		}

		public Image meurt() {  //methode pour le saut
			ImageIcon ico ;
			Image img;		
			String str;
			
			str= "/image/boom.png";
			this.compteurMort++;
			if(this.compteurMort >100) {
				str="/image/mariomeurt.png";
				this.setY(this.getY()-1);
				}
			
			ico= new ImageIcon(getClass().getResource(str));
			img= ico.getImage();
			return img;
		}

		
}