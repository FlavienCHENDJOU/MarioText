package com.flavien.jeuxMario;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import com.flavien.affichage.CompteARebours;
import com.flavien.affichage.Score;
import com.flavien.objects.Block;
import com.flavien.objects.Objet;
import com.flavien.objects.Piece;
import com.flavien.objects.Tuyau;
import com.flavien.personnages.Champ;
import com.flavien.personnages.Mario;
import com.flavien.personnages.Tortue;

 @SuppressWarnings("serial")
 public class Scene extends JPanel {

	//*****  variable *****//
	private ImageIcon iconfond;
	private Image imagefond1;
	private Image imagefond2;

	private ImageIcon iconchateau;
	private Image imagechateau;
	private ImageIcon iconfleche;
	private Image imagefleche;

	private int xfond1;
	private int xfond2;
	private int dx;
	private int xpos;
	private int xsol;
	private int ysol;
	
	public Mario mario;
	
	public Champ champ1;
	public Champ champ2;
	public Champ champ3;
	public Champ champ4;
	public Champ champ5;
	public Champ champ6;
	public Champ champ7;
	
	public Tortue tortue1;
	public Tortue tortue2;
	public Tortue tortue3;
	public Tortue tortue4;
	public Tortue tortue5;
	public Tortue tortue6;
	public Tortue tortue7;
	
	
	public Block block1;
	public Block block2;
	public Block block3;
	public Block block4;
	public Block block5;
	public Block block6;
	public Block block7;
	public Block block8;
	public Block block9;
	public Block block10;
	public Block block11;
	public Block block12;
	public Block block13;
	public Block block14;
	public Block block15;
	
	public Tuyau tuyau1;
	public Tuyau tuyau2;
	public Tuyau tuyau3;
	public Tuyau tuyau4;
	public Tuyau tuyau5;
	public Tuyau tuyau6;
	public Tuyau tuyau7;
	public Tuyau tuyau8;
	
	public Piece piece1;
	public Piece piece2;
	public Piece piece3;
	public Piece piece4;
	public Piece piece5;
	public Piece piece6;
	public Piece piece7;
	public Piece piece8;
	public Piece piece9;
	public Piece piece10;
	public Piece piece11;
	public Piece piece12;
	public Piece piece13;
	
	private ImageIcon iconchateaufin;
	private Image imagechateaufin;
	private ImageIcon icondrapeau;
	private Image imagedrapeau;

	private ArrayList <Objet> tabobjets;
	private ArrayList <Piece> tabpieces;
	private ArrayList <Champ> tabchamp;
	private ArrayList <Tortue> tabtortue;
	
	private Score score;
	private Font police;
	private CompteARebours comptearebour;
	
	
	// ****** constructeur *****//
	public Scene() {

		super();

		this.xfond1 = -50;
		this.xfond2 = 1000; 
		this.dx = 0;
		this.xpos =-1;
		this.xsol=310;
		this.ysol=0;

		iconfond = new ImageIcon(getClass().getResource("/image/fondJeux.png"));
		this.imagefond1 = this.iconfond.getImage();
		this.imagefond2 = this.iconfond.getImage();

		iconchateau = new ImageIcon(getClass().getResource("/image/chateau1.png"));
		this.imagechateau = this.iconchateau.getImage();

		iconfleche = new ImageIcon(getClass().getResource("/image/fleche.png"));
		this.imagefleche = this.iconfleche.getImage();
		
		this.mario=new Mario(380,230);
		
		this.champ1=new Champ(860,217);
		this.champ2=new Champ(2550,217);
		this.champ3=new Champ(3400,217);
		this.champ4=new Champ(4400,217);
		this.champ5=new Champ(4800,217);
		this.champ6=new Champ(5400,217);
		this.champ7=new Champ(6800,217);
		
		this.tortue1= new Tortue(700, 270);
		//this.tortue2= new Tortue(1400, 270);
		this.tortue2= new Tortue(1900, 270);
		this.tortue3= new Tortue(2900, 270);
		this.tortue4= new Tortue(1400, 270);
		this.tortue5= new Tortue(3100, 270);
		this.tortue6= new Tortue(3500, 270);
		
		
		this.block1=new Block(580,150);
		this.block2=new Block(1400,160);
		this.block3=new Block(1500,140);
		this.block4=new Block(1600,120);
		this.block5=new Block(2200,150);
		this.block6=new Block(2780,130);
		this.block7=new Block(2880,150);
		this.block8=new Block(3510,130);
		this.block9=new Block(3610,110);
		this.block10=new Block(4285,140);
		this.block11=new Block(4600,170);
		this.block12=new Block(4700,190);
		this.block13=new Block(6500,140);
		this.block14=new Block(6500,100);
		this.block15=new Block(580,210);
		
		this.tuyau1=new Tuyau(760,212);
		//this.tuyau2=new Tuyau(580,212);
		this.tuyau3=new Tuyau(1800,212);
		this.tuyau4=new Tuyau(2400,212);
		this.tuyau5=new Tuyau(3000,212);
		this.tuyau6=new Tuyau(3350,212);
		this.tuyau7=new Tuyau(4100,212);
		this.tuyau8=new Tuyau(4900,212);
		
		this.piece1=new Piece(590,105);	
		this.piece2=new Piece(1410,115);	
		this.piece3=new Piece(1510, 95);	
		this.piece4=new Piece(1610, 75);	
		this.piece5=new Piece(2310,70) ;	
		this.piece6=new Piece(2890,95);	
		this.piece7=new Piece(3720,65);	
		this.piece8=new Piece(4400, 60);	
		this.piece9=new Piece(4500 ,70);	
		this.piece10=new Piece(4710,145);
		this.piece11=new Piece(5400, 30);	
		this.piece12=new Piece(5500 ,80);	
		this.piece13=new Piece(6500,145);
		
		iconchateaufin = new ImageIcon(getClass().getResource("/image/chateau2.png"));
		this.imagechateaufin = this.iconchateaufin.getImage();
		
		icondrapeau = new ImageIcon(getClass().getResource("/image/drapeau.png"));
		this.imagedrapeau = this.icondrapeau.getImage();

	
		tabchamp= new ArrayList<Champ>();
		this.tabchamp.add(this.champ1);
		this.tabchamp.add(this.champ2);
		this.tabchamp.add(this.champ3);
		this.tabchamp.add(this.champ4);
		this.tabchamp.add(this.champ5);
		this.tabchamp.add(this.champ6);
		this.tabchamp.add(this.champ7);

		tabtortue= new ArrayList<Tortue>();
		this.tabtortue.add(this.tortue1);
		this.tabtortue.add(this.tortue2);
		this.tabtortue.add(this.tortue3);
		this.tabtortue.add(this.tortue4);
		this.tabtortue.add(this.tortue5);
		this.tabtortue.add(this.tortue6);
		//this.tabtortue.add(this.tortue7);

		tabobjets= new ArrayList<Objet>();
		this.tabobjets.add(this.tuyau1);
		//this.tabobjets.add(this.tuyau2);
		this.tabobjets.add(this.tuyau3);
		this.tabobjets.add(this.tuyau4);
		this.tabobjets.add(this.tuyau5);
		this.tabobjets.add(this.tuyau6);
		this.tabobjets.add(this.tuyau7);
		this.tabobjets.add(this.tuyau8);
		
		this.tabobjets.add(this.block1);
		this.tabobjets.add(this.block2);
		this.tabobjets.add(this.block3);
		this.tabobjets.add(this.block4);
		this.tabobjets.add(this.block5);
		this.tabobjets.add(this.block6);
		this.tabobjets.add(this.block7);
		this.tabobjets.add(this.block8);
		this.tabobjets.add(this.block9);
		this.tabobjets.add(this.block10);
		this.tabobjets.add(this.block11);
		this.tabobjets.add(this.block12);
		this.tabobjets.add(this.block13);
        this.tabobjets.add(this.block14);
        this.tabobjets.add(this.block15);

        tabpieces= new ArrayList<Piece>();
		this.tabpieces.add(this.piece1);
		this.tabpieces.add(this.piece2);
		this.tabpieces.add(this.piece3);
		this.tabpieces.add(this.piece4);
		this.tabpieces.add(this.piece5);
		this.tabpieces.add(this.piece6);
		this.tabpieces.add(this.piece7);
		this.tabpieces.add(this.piece8);
		this.tabpieces.add(this.piece9);
		this.tabpieces.add(this.piece10);
		this.tabpieces.add(this.piece11);
		this.tabpieces.add(this.piece12);
		this.tabpieces.add(this.piece13);
		
		this.setFocusable(true);
		this.requestFocusInWindow();
		this.addKeyListener(new Clavier());
		
		score= new Score();
		police=new Font("Arial", Font.PLAIN, 18);
        comptearebour=new CompteARebours();
        
		Thread chronoecran = new Thread(new Chrono());
		chronoecran.start();

	}

	
	// ***** getteur *****//
	public int getDx() {return dx;}
	
	public int getXpos() {return xpos;}
	
	public int getXfond1() {return xfond1;}

	public int getXfond2() { return xfond2;}
	
	public int getXsol() {return xsol;} 
	
	public int getYsol() {return ysol;}
	
	//***** setteur *****//
    public void setDx(int dx) {this.dx = dx;}

	public void setXfond1(int xfond1) {this.xfond1 = xfond1;}
	
	public void setXsol(int xsol) {this.xsol = xsol;}

	public void setXfond2(int xfond2) {this.xfond2 = xfond2;}
	
	public void setYsol(int ysol) {this.ysol = ysol;}

	
	
	 // ***** methodes *****//
	 public void deplacementfond() {
		
		
		 if (this.xpos >=0 && this.xpos< 7160) {
			this.xpos = this.xpos + this.dx;
			this.xfond1 = this.xfond1 - this.dx;
			this.xfond2 = this.xfond2 - this.dx;
			;
		 }else  if (this.xpos <0)  {
			this.xpos =0;
            this.dx=0;
            this.setXfond1(-50);
			this.setXfond2(1000);
	
		 }else if (this.xpos == 7160)  {
				this.xpos =7159;
	            this.dx=0;
	            this.setXfond1(-50);
				this.setXfond2(1000);

		 }	
		        if (this.xfond1 == -1050) this.xfond1 = 1050; 
		 else 	if (this.xfond2 == -1050) this.xfond2 = 1050;
	     else   if (this.xfond1 == 1050)  this.xfond1 =-1050;
	     else 	if (this.xfond2 == 1050)  this.xfond2 =-1050;
		
      }
	   // ***** methodes *****//
	   private boolean partieGagner() {
		  if(this.comptearebour.getCompteurtemps()>0 && this.mario.getVivant()==true && this.score.getNbrpiece()==10
				  && this.xpos>7100) {
			  
			  return true;
		   }else {return false;}
	   }
	 
	   
	   private boolean partiePerdu() {
		if(this.comptearebour.getCompteurtemps()<=0 || this.mario.getVivant()==false){
			 return true;
		   }else {return false;}
	   }
	   
	   private boolean findePartie() {
		   if(this.partieGagner()==true || this.partiePerdu()==true){
			   if(this.comptearebour.getCompteurtemps()<=0){this.mario.setVivant(false);}
				 return true;
			   }else {return false;} 
	   }
	   
	  // ***** methodes *****//
	  public void paintComponent(Graphics g) {

		   super.paintComponent(g);
		   Graphics g2 = (Graphics2D) g;
			
			//gestion des contacts avec les objects
			for(int i=0; i < this.tabobjets.size(); i++) {
				if(this.mario.proche(this.tabobjets.get(i))==true) {this.mario.contact(this.tabobjets.get(i));}
				
				for(int j=0; j < this.tabchamp.size(); j++) {
				      if(this.tabchamp.get(j).proche(this.tabobjets.get(i))==true) {this.tabchamp.get(j).contact(this.tabobjets.get(i));} 
				      }
				
				for(int k=0; k < this.tabtortue.size();k++) {
				     if(this.tabtortue.get(k).proche(this.tabobjets.get(i))==true) {this.tabtortue.get(k).contact(this.tabobjets.get(i));}
				     }
		    }

            //gestion des contacts entre le champignon et les personnage
			for(int i=0; i < this.tabchamp.size(); i++){
			   
			   for(int j=0; j < this.tabchamp.size(); j++) {
					
				  if(i!=j) { 
						if(this.tabchamp.get(j).prochePer(this.tabchamp.get(i))==true) {this.tabchamp.get(j).contactPer(this.tabchamp.get(i));}
  			       }
				}
					
			   for(int k=0; k < this.tabtortue.size(); k++) {
			      if(this.tabtortue.get(k).prochePer(this.tabchamp.get(i))==true) {this.tabtortue.get(k).contactPer(this.tabchamp.get(i));}
			      
			   }
            }

		     
			//gestion des contacts entre la tortue et les personnage
			for(int i=0; i < this.tabtortue.size(); i++){
			   
			   for(int j=0; j < this.tabtortue.size(); j++) {
					
				   if(j!=i) { 
						if(this.tabtortue.get(j).prochePer(this.tabtortue.get(i))==true) {this.tabtortue.get(j).contactPer(this.tabtortue.get(i));}
			       }
				}
					
			   for(int k=0; k < this.tabchamp.size(); k++) {
			      if(this.tabchamp.get(k).prochePer(this.tabtortue.get(i))==true) {this.tabchamp.get(k).contactPer(this.tabtortue.get(i));}
			      
			   }
            }
			
			//gestion des contacts avec mario
			for(int i=0; i < this.tabtortue.size(); i++){
			      if(this.mario.prochePer(this.tabtortue.get(i))==true) {this.mario.contactPer(this.tabtortue.get(i));}
			}
			
		    for(int j=0; j < this.tabchamp.size(); j++) {
                  if(this.mario.prochePer(this.tabchamp.get(j))==true) {this.mario.contactPer(this.tabchamp.get(j));}
		    }
		     
		    
			//gestion des contacts avec les pieces
            for(int i=0; i < this.tabpieces.size(); i++) {
				if(this.mario.proche(this.tabpieces.get(i))==true && this.mario.contactPiece(this.tabpieces.get(i))==true){
					this.tabpieces.remove(i);
					this.score.setNbrpiece(this.score.getNbrpiece()+1);
				}
		    }
			
			//gestion du deplacement des objects
			this.deplacementfond();
			 if (this.xpos >=0 && this.xpos< 7160) {
            for(int i=0; i < this.tabobjets.size(); i++) {this.tabobjets.get(i).deplacement();}
            for(int i=0; i < this.tabpieces.size(); i++) {this.tabpieces.get(i).deplacement();}
            for(int i=0; i < this.tabchamp.size(); i++) {this.tabchamp.get(i).deplacement();}
            for(int i=0; i < this.tabtortue.size(); i++) {this.tabtortue. get(i).deplacement();}
            
			 }
			
            //affichage des images
            g2.drawImage(imagefond1, xfond1,-45 , null);
			g2.drawImage(imagefond2, xfond2, -45, null);
			
			g2.drawImage(imagefleche, 240 -this.xpos, 240, null);
			g2.drawImage(imagechateau, -75-this.xpos, 28, null);
		   
			for(int i=0; i < this.tabobjets.size(); i++) {
				g2.drawImage(this.tabobjets.get(i).getImgObjet(),this.tabobjets.get(i).getX(),this.tabobjets.get(i).getY() , null);
			}
			
			  
			for(int i=0; i < this.tabpieces.size(); i++) {
					g2.drawImage(this.tabpieces.get(i).affichagepiece(),this.tabpieces.get(i).getX(),this.tabpieces.get(i).getY() , null);
			}
			  
			g2.drawImage(imagedrapeau, 7540 -this.xpos, 212, null);
			g2.drawImage(imagechateaufin, 7700 -this.xpos, 25, null);
			if(this.mario.getVivant()==true) {
			if(this.mario.getSaut()==true) {g2.drawImage(this.mario.saute(),this.mario.getX(),this.mario.getY(), null);}
			                          else if(this.mario.getSebaisse() == true) { g2.drawImage(this.mario.seBaisser(), this.mario.getX(), this.mario.getY(), null);
			          			    }else {  g2.drawImage(this.mario.marche("mario", 20) ,this.mario.getX(),xsol-this.mario.getHauteur(), null);}
			
			}else {
				g2.drawImage(this.mario.meurt(),this.mario.getX(),this.mario.getY()+50, null);
			}	
			
			for(int i=0; i < this.tabchamp.size(); i++) {
			    if(this.tabchamp.get(i).getVivant()==true){
			    	 g2.drawImage(this.tabchamp.get(i).marche("champ", 45), this.tabchamp.get(i).getX(),this.tabchamp.get(i).getY(), null);
			    } else { 
			    	 g2.drawImage(this.tabchamp.get(i).meurt(), this.tabchamp.get(i).getX(),this.tabchamp.get(i).getY()+53, null);
			    }
			}  
			
			for(int i=0; i < this.tabtortue.size(); i++) {
			    if(this.tabtortue.get(i).getVivant()==true){
			    	g2.drawImage(this.tabtortue.get(i).marche("tortue", 65), this.tabtortue.get(i).getX(),this.tabtortue.get(i).getY(), null);
			    } else {
			    	g2.drawImage(this.tabtortue.get(i).meurt(), this.tabtortue.get(i).getX(),this.tabtortue.get(i).getY()+35, null);
			    }
		
			}
			if(Main.scene.getXpos()<=0 ||Main.scene.getXpos() >7158) {this.mario.setMarche(false);}
			
			g2.setFont(police);
			g2.drawString(this.score.getNbrpiece()+" piece(s) trouvee(s) sur "+this.score.getPIECE_TOTAL(), 800, 15);
			
			g2.drawString(this.comptearebour.getStr(), 50, 15);
			
			if(findePartie()==true) {
			 Font policedefin= new Font("Arial",Font.BOLD, 60);
			 g2.setFont(policedefin);
			 if(partieGagner()==true) {g2.drawString("vous avez gagner", 300, 150);}
			 else {g2.drawString("vous avez perdu", 300, 150);}
				
			}
			
			
	}

}
