package com.flavien.affichage;


public class Score {
	
	//*****  variable *****//
	private final int PIECE_TOTAL=10;
    private int nbrpiece;

	//***** constructeur *****//
    public Score() {
    	this.nbrpiece=0;
    }
	
	//***** getteur *****//
    public int getNbrpiece() {return this.nbrpiece;}
    
    public int getPIECE_TOTAL() {return this.PIECE_TOTAL;}
	
	//***** setteur *****//
	public void setNbrpiece(int nbrpiece) { this.nbrpiece=nbrpiece;}

	
}
