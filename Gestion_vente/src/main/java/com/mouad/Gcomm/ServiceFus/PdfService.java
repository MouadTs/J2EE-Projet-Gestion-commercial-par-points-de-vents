package com.mouad.Gcomm.ServiceFus;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Service;
 
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class PdfService {

    public byte[] generateFacture(String client, String nomPdt, int qte, double prixUnitaire) {
        
        // 1. Create a Document object
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            // 2. Associate the Document with the ByteArrayOutputStream
            PdfWriter.getInstance(document, out);

            // 3. Open the document to write
            document.open();

            // --- TITLE ---
            Font fontTitre = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Paragraph titre = new Paragraph("FACTURE DE VENTE", fontTitre);
            titre.setAlignment(Element.ALIGN_CENTER);
            document.add(titre);
            
            document.add(new Paragraph("\n\n")); // Empty lines

            // --- CLIENT INFO ---
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            document.add(new Paragraph("Date d'émission : " + sdf.format(new Date())));
            document.add(new Paragraph("Client : " + client));
            document.add(new Paragraph("------------------------------------------------------------"));
            document.add(new Paragraph("\n"));

            // --- PRODUCT DETAILS ---
            Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            
            document.add(new Paragraph("Détails de la commande :", fontBold));
            document.add(new Paragraph("\n"));
            
            document.add(new Paragraph("Nom du Produit : " + nomPdt));
            document.add(new Paragraph("Prix Unitaire  : " + prixUnitaire + " DH"));
            document.add(new Paragraph("Quantité       : " + qte));
            
            document.add(new Paragraph("\n"));
            document.add(new Paragraph("------------------------------------------------------------"));

            // --- TOTAL CALCULATION ---
            double total = qte * prixUnitaire;
            
            Font fontTotal = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph pTotal = new Paragraph("TOTAL A PAYER : " + total + " DH", fontTotal);
            pTotal.setAlignment(Element.ALIGN_RIGHT);
            
            document.add(pTotal);

            // 4. Close the document
            document.close();

        } catch (DocumentException e) {
            e.printStackTrace();
        }

        // Return the byte array (content of the PDF)
        return out.toByteArray();
    }
}