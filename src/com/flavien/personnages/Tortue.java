package com.flavien.personnages;

import java.awt.Image;

import javax.swing.ImageIcon;

import com.flavien.jeuxMario.Main;
import com.flavien.objects.Objet;

public class Tortue extends Personnages implements Runnable{
	
	//*****  variable *****//
	private ImageIcon icontortue;
	private Image imgtortue;
	
	private final int PAUSE=30;
	private int dxtortue;
	
	//***** constructeur *****//
	public Tortue(int x,int y) {
		
		super(x,y,42,52);
		super.setVersDroite(true);
		super.setMarche(true);

		this.dxtortue=1;
		this.icontortue = new ImageIcon(getClass().getResource("/image/tortuedroitmarche.png"));
	    this.imgtortue = this.icontortue.getImage();

	    Thread chronochamp= new Thread(this);
	    chronochamp.start();
	}
	
	//***** getteur *****//
	public Image getImgtortue() {return imgtortue;}

	//***** setteur *****//
	
	//***** methode *****//
    public void bouge() {
    	if(super.getVersDroite()==true) {this.dxtortue=1;}
    	else {this.dxtortue=-1;}
    	super.setX(super.getX()+ this.dxtortue);
    }
   
    @Override
	public void run() {
    	 try { Thread.sleep(20); }
    	 catch(InterruptedException e) {}
    	
    	while(true) {
    		if (this.getVivant()==true){
  		   this.bouge();
  		try {  Thread.sleep(PAUSE);}
  		catch(InterruptedException e){}
    		} 
    	}
	}
	
    //methode pour gerer le contact
  		public void contact(Objet objet ) {
  		
  			if(super.contactAvant(objet)==true && this.getVersDroite()==true ) {
  				this.setVersDroite(false);
  				this.dxtortue=-1;
  				}else if ( contactArrier(objet)==true && this.getVersDroite()==false) {
  					this.setVersDroite(true);
  	  				this.dxtortue=1;
  				}
  		}

  		public void contactPer(Personnages personnage ) {
  	  		
  			if((super.contactAvantPer(personnage)==true && this.getVersDroite()==true )) {
  				this.setVersDroite(false);
  				this.dxtortue=-1;
  				}else if ( contactArrierPer(personnage)==true && this.getVersDroite()==false) {
  					this.setVersDroite(true);
  	  				this.dxtortue=1;
  				}
  		}
  	   public Image meurt() {
  				ImageIcon ico ;
  				Image img;
  				
  			    ico= new ImageIcon(getClass().getResource("/image/tortueecrase.png"));
  				img= ico.getImage();
  				return img;
  			}
  		    
  	
}
