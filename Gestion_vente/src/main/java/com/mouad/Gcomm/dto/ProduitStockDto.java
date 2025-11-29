package com.mouad.Gcomm.dto;

public class ProduitStockDto {
	
	
	    private Integer codeStock; // id en stock (optionnel)
	    private Integer codePdt;
	    private Integer qtePdt;
		public Integer getCodeStock() {
			return codeStock;
		}
		public void setCodeStock(Integer codeStock) {
			this.codeStock = codeStock;
		}
		public Integer getCodePdt() {
			return codePdt;
		}
		public void setCodePdt(Integer codePdt) {
			this.codePdt = codePdt;
		}
		public Integer getQtePdt() {
			return qtePdt;
		}
		public void setQtePdt(Integer qtePdt) {
			this.qtePdt = qtePdt;
		}
	    

}
