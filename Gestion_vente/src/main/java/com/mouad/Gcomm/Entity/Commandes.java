package com.mouad.Gcomm.Entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity 

public class Commandes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int codeCmd;
	@Column (length=20)
	private String client;
	@Column 
	private int codePdt;
	@Column 
	private int qteCmd;
	@Column
	@Temporal(TemporalType.DATE)
	private Date dateCmd;
	public Commandes() {
		super();
	}
	public Commandes(int codeCmd, String client, int codePdt, int qteCmd, Date dateCmd) {
		super();
		this.codeCmd = codeCmd;
		this.client = client;
		this.codePdt = codePdt;
		this.qteCmd = qteCmd;
		this.dateCmd = dateCmd;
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
