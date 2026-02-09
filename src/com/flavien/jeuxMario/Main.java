package com.flavien.jeuxMario;

import javax.swing.JFrame;

 public class Main {
    
	//*****  variable *****//
	public static Scene scene;
	
	//***** methode *****//
	public static void main(String[] args) {
	   
		//***** creation de la fenetre *****?//
		JFrame fenetre= new JFrame("JEU STYLE MARIO");
		fenetre.setSize(1000, 400);
		fenetre.setResizable(false);
		fenetre.setLocationRelativeTo(null);
		fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetre.setAlwaysOnTop(true);
		
		//intentiation de la scene
		scene=new Scene();
		fenetre.setContentPane(scene);
		fenetre.setVisible(true);
		
	}

}
