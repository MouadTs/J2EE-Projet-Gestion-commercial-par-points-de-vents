package com.mouad.Gcomm.Entity;

import jakarta.persistence.*;

@Entity
public class Produits_Prix {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int codePdt;
	
	@Column
	private String nomPdt;
	
	@Column 
	private String descPdt;
	
	@Column 
	private int prixPdt;

	public Produits_Prix() {
		super();
	}

	public Produits_Prix(int codePdt, String nomPdt, String descPdt, int prixPdt) {
		super();
		this.codePdt = codePdt;
		this.nomPdt = nomPdt;
		this.descPdt = descPdt;
		this.prixPdt = prixPdt;
	}

	public int getCodePdt() {
		return codePdt;
	}

	public void setCodePdt(int codePdt) {
		this.codePdt = codePdt;
	}

	public String getNomPdt() {
		return nomPdt;
	}

	public void setNomPdt(String nomPdt) {
		this.nomPdt = nomPdt;
	}

	public String getDescPdt() {
		return descPdt;
	}

	public void setDescPdt(String descPdt) {
		this.descPdt = descPdt;
	}

	public int getPrixPdt() {
		return prixPdt;
	}

	public void setPrixPdt(int prixPdt) {
		this.prixPdt = prixPdt;
	}

}
