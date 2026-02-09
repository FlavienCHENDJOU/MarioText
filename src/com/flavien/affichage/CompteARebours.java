package com.flavien.affichage;

public class CompteARebours implements Runnable{
	//*****  variable *****//
	private final int PAUSE=1000;
    private int compteurtemps;
    private String str;

	//***** constructeur *****//
    public CompteARebours() {
    	this.compteurtemps=100;
    	this.str="Temps restant : 100";
    	
    	Thread comptearebours= new Thread(this);
    	comptearebours.start();
    }
	//***** getteur *****//
    public int getCompteurtemps() {return compteurtemps;}

   	public String getStr() {return str;}

	
	//***** setteur *****//
	
    //***** methode *****//
	@Override
	public void run() {
		while(true) {
			try {Thread.sleep(PAUSE);}
			catch (InterruptedException e) {}
			this.compteurtemps--;
			this.str="Temps restant : "+ this.compteurtemps;
			
		}
	}

}
