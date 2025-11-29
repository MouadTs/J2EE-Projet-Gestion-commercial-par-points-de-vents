package com.mouad.Gcomm.Entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
public class Tous_commandes {
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int codeTousCmd;
	
	@Column
	private int codeCmd;
	
	@Column
	private String client;
	
	@Column
	private int codePdt;
	
	@Column 
	private int qteCmd;
	
	@Column 
	private Date dateCmd;

	public Tous_commandes() {
		super();
	}

	public Tous_commandes( int codeCmd, String client, int codePdt, int qteCmd, Date dateCmd) {
		super();
		this.codeCmd = codeCmd;
		this.client = client;
		this.codePdt = codePdt;
		this.qteCmd = qteCmd;
		this.dateCmd = dateCmd;
	}

	public int getCodeTousCmd() {
		return codeTousCmd;
	}

	public void setCodeTousCmd(int codeTousCmd) {
		this.codeTousCmd = codeTousCmd;
	}

	public int getCodeCmd() {
		return codeCmd;
	}

	public void setCodeCmd(int codeCmd) {
		this.codeCmd = codeCmd;
	}

	public String getClient() {
		return client;
	}

	public void setClient(String client) {
		this.client = client;
	}

	public int getCodePdt() {
		return codePdt;
	}

	public void setCodePdt(int codePdt) {
		this.codePdt = codePdt;
	}

	public int getQteCmd() {
		return qteCmd;
	}

	public void setQteCmd(int qteCmd) {
		this.qteCmd = qteCmd;
	}

	public Date getDateCmd() {
		return dateCmd;
	}

	public void setDateCmd(Date dateCmd) {
		this.dateCmd = dateCmd;
	}
	
	

}
