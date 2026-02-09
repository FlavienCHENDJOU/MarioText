package com.flavien.personnages;

import java.awt.Image;

import javax.swing.ImageIcon;
import com.flavien.objects.Objet;

public class Champ extends Personnages implements Runnable{
	
	//*****  variable *****//
	private ImageIcon iconchamp;
	private Image imgchamp;
	private final int PAUSE=15;
	private int dxchamp;
	
	//***** constructeur *****//
	public Champ(int x,int y) {
		
		super(x,y,92,100);
		super.setVersDroite(true);
		super.setMarche(true);

		this.dxchamp=1;
		this.iconchamp = new ImageIcon(getClass().getResource("/image/champdroitmarche.png"));
	    this.imgchamp = this.iconchamp.getImage();

	    Thread chronochamp= new Thread(this);
	    chronochamp.start();
	}
	
	//***** getteur *****//
	public Image getImgchamp() {return imgchamp;}

	//***** setteur *****//
	
	//***** methode *****//
    public void bouge() {
    	if(super.getVersDroite()==true) {this.dxchamp=1;}
    	else {this.dxchamp=-1;}
    	super.setX(super.getX()+ this.dxchamp);
    }
   
    @Override
	public void run() {
    	 try { Thread.sleep(20); }
    	 catch(InterruptedException e) {}
    	
    	while(true) { 
    	   if (this.getVivant()==true) {
  		   this.bouge();
  		try {  Thread.sleep(PAUSE);}
  		catch(InterruptedException e){}
    		} 
    	}
	}
    	
	
    //methode pour gerer le contact
  		public void contact(Objet objet ) {
  			
  			//contact horizontale
  			if(super.contactAvant(objet)==true && this.getVersDroite()==true ) {
  				this.setVersDroite(false);
  				this.dxchamp=-1;
  				}else if ( contactArrier(objet)==true && this.getVersDroite()==false) {
  					this.setVersDroite(true);
  	  				this.dxchamp=1;
  				}
  		}
    
        public void contactPer(Personnages personnage ) {
  	  		
  			if(super.contactAvantPer(personnage)==true && this.getVersDroite()==true ) {
  				this.setVersDroite(false);
  				this.dxchamp=-1;
  				}else if ( contactArrierPer(personnage)==true && this.getVersDroite()==false) {
  					this.setVersDroite(true);
  	  				this.dxchamp=1;
  				}
  		}
  		
        public Image meurt() {
			ImageIcon ico ;
			Image img;
		    ico= new ImageIcon(getClass().getResource("/image/champecrase.png"));
			img= ico.getImage();
			return img;
		}

		
	    
}


