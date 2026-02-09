package com.flavien.objects;

import javax.swing.ImageIcon;

public class Tuyau extends Objet {

	//*****  variable *****//


	//***** constructeur *****//
	public Tuyau(int x,int y) {
		
		super(x,y,71,114);
		
		icoobjet= new ImageIcon(getClass().getResource("/image/tuyau1.png"));
		this.imgobjet= this.icoobjet.getImage();
	}
	
	//***** getteur *****//
	
	
	//***** setteur *****//
	
	
	//***** methode *****//


}
