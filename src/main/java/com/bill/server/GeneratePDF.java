package com.bill.server;



import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import lombok.Data;

import java.io.FileNotFoundException;

@Data
public class GeneratePDF {
    public void generate() throws FileNotFoundException {
        String path = "invoice.pdf"; //Nom du pdf
        PdfWriter pdfWriter = new PdfWriter(path);
        PdfDocument pdfDocument = new PdfDocument(pdfWriter);
        pdfDocument.setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        //Les deux colones d'entete;
        float threecol=190f;
        float twocol = 285f;//taille de la premiere colonne
        float twocol150 = twocol + 150f ;
        float twocolumnWidth[] = {twocol150,twocol};
        float threeColumnWidth[] = {threecol,threecol,threecol};
        float fullwidth[]={threecol*3 };
        Paragraph onesp = new Paragraph("\n");

        Table table = new Table(twocolumnWidth);
        table.addCell(new Cell().add("Devis").setFontSize(20f).setBorder(Border.NO_BORDER).setBold());

        Table nestedTable = new Table(new float[]{twocol/2,twocol/2});
        nestedTable.addCell(getHeaderTextCell("Invoice No."));
        nestedTable.addCell(getHeaderTextCellValue("4262626"));
        nestedTable.addCell(getHeaderTextCell("Invoice Date."));
        nestedTable.addCell(getHeaderTextCellValue("15/09/2025"));

        table.addCell(new Cell().add(nestedTable).setBorder(Border.NO_BORDER));

        Border gb=new SolidBorder(Color.GRAY,1f/2f);
        Table divider = new Table(fullwidth);
        divider.setBorder(gb);



        document.add(table);
        document.add(onesp);
        document.add(divider);
        document.add(onesp);

        Table twoColTable = new Table(twocolumnWidth);
        twoColTable.addCell(getBillingandShippingCell("Billing Information"));
        twoColTable.addCell(getBillingandShippingCell("Shippping Information"));
        document.add(twoColTable.setMarginBottom(12f));

        Table twoColTable2 = new Table(twocolumnWidth);
        twoColTable2.addCell(getCell10fLeft("Company",true));
        twoColTable2.addCell(getCell10fLeft("Name",true));
        twoColTable2.addCell(getCell10fLeft("Coding Error",false));
        twoColTable2.addCell(getCell10fLeft("Coding",false));
        document.add(twoColTable2);

        Table twoColTable3 = new Table(twocolumnWidth);
        twoColTable2.addCell(getCell10fLeft("Name",true));
        twoColTable2.addCell(getCell10fLeft("Address",true));
        twoColTable2.addCell(getCell10fLeft("Arlyn Puttergill",false));
        twoColTable2.addCell(getCell10fLeft("8570 Gulseth Terra, 3324 Eastwood\n Springfi, Ma , 01114",false));
        document.add(twoColTable2);

        Table tableDivider2 = new Table(fullwidth);
        Border dgb = new DashedBorder(Color.GRAY,0.5f);
        document.add(tableDivider2.setBorder(dgb));

        Paragraph productParagraph = new Paragraph("Products");
        document.add(productParagraph.setBold());

        Table threeColTable1 = new Table(threeColumnWidth);
        threeColTable1.setBackgroundColor(Color.BLACK,0.7f);

        threeColTable1.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER));
        threeColTable1.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER));
        threeColTable1.addCell(new Cell().add("Price").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER).setMarginRight(15f));

        document.close();
    }

    public static Cell getHeaderTextCell(String textValue){
        return new Cell()
                .add(textValue)
                .setBold()
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.RIGHT);
    }

    public static Cell getHeaderTextCellValue(String textValue){
        return new Cell()
                .add(textValue)
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.LEFT);
    }

    public static Cell getBillingandShippingCell(String textValue){
        return new Cell()
                .add(textValue)
                .setFontSize(12f)
                .setBold()
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.LEFT);
    }

    public static Cell getCell10fLeft(String textvalue, Boolean isBold){
        Cell mycell = new Cell()
                    .add(textvalue)
                    .setFontSize(10f)
                    .setBorder(Border.NO_BORDER)
                    .setTextAlignment(TextAlignment.LEFT);
        return isBold ? mycell.setBold():mycell;
    }
}
