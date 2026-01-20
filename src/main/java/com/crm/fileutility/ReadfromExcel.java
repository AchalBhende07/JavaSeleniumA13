package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadfromExcel {
	
    public static String single(String sheet, int row, int colom)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\createAdmin.xls");
        Workbook wb = WorkbookFactory.create(fis);
        org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet(sheet);

        return sh.getRow(row).getCell(colom).toString();
    }
	
	

}
