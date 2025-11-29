package com.mouad.gstock.Entity;

import jakarta.persistence.*;

@Entity
public class ProduitsStock {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int CodeStock;
	
	@Column
	private int codePdt;
	
	@Column
	private int qtePdt;
	
	
	public ProduitsStock(int codeStock, int codePdt, int qtePdt) {
		super();
		CodeStock = codeStock;
		this.codePdt = codePdt;
		this.qtePdt = qtePdt;
	}

	public ProduitsStock() {
		super();
	}

	public int getCodeStock() {
		return CodeStock;
	}

	public void setCodeStock(int codeStock) {
		CodeStock = codeStock;
	}

	public int getCodePdt() {
		return codePdt;
	}

	public void setCodePdt(int codePdt) {
		this.codePdt = codePdt;
	}

	public int getQtePdt() {
		return qtePdt;
	}

	public void setQtePdt(int qtePdt) {
		this.qtePdt = qtePdt;
	}
	
}
