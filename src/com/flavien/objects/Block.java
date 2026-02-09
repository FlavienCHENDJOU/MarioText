package com.flavien.objects;

import javax.swing.ImageIcon;

public class Block extends Objet {

	//*****  variable *****//
	
	//***** constructeur *****//
	public Block(int x,int y) {
		
		super(x,y,53,53);
		
		icoobjet= new ImageIcon(getClass().getResource("/image/block1.png"));
		this.imgobjet= this.icoobjet.getImage();
	}
	
	//***** getteur *****//
	
	//***** setteur *****//
	
	//***** methode *****//
}
