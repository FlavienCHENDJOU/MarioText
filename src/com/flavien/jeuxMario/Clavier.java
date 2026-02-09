package com.flavien.jeuxMario;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Clavier implements KeyListener {
   
	@Override
	public void keyPressed(KeyEvent e) {
		if(Main.scene.mario.getVivant()==true) {
		
		    if(e.getKeyCode()==KeyEvent.VK_RIGHT) {
		    	
		    	Main.scene.mario.setMarche(true);
		    	Main.scene.mario.setVersDroite(true);
		    	Main.scene.setDx(1);
		    	
		    }
		
	   else if(e.getKeyCode()==KeyEvent.VK_LEFT) {
		   
		    Main.scene.mario.setMarche(true);
	    	Main.scene.mario.setVersDroite(false);
	    	Main.scene.setDx(-1); 
	   }
	 
		    if(e.getKeyCode()==KeyEvent.VK_SPACE) {
		    	Main.scene.mario.setSaut(true);
		    	
     	   }   
		    if(e.getKeyCode() == KeyEvent.VK_DOWN) {
		     
		        Main.scene.mario.setSebaisse(true);
		    
     	   }    
     }
}		


	@Override
	public void keyReleased(KeyEvent e) {
	Main.scene.mario.setMarche(false);
	Main.scene.setDx(0);}


	@Override
	public void keyTyped(KeyEvent e) {
		
		
	}


}