package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static final String PATH =
            System.getProperty("user.dir")
            + "/src/test/resources/testdata/TestData.xlsx";

    // ==========================
    // GENERIC DATAPROVIDER METHOD
    // ==========================

    public static Object[][] getTestData(
            String sheetName)
            throws Exception {

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(sheetName);

        int rows =
                sheet.getPhysicalNumberOfRows();

        int cols =
                sheet.getRow(0)
                     .getPhysicalNumberOfCells();

        Object[][] data =
                new Object[rows - 1][cols];

        DataFormatter formatter =
                new DataFormatter();

        for(int i = 1; i < rows; i++) {

            for(int j = 0; j < cols; j++) {

                data[i - 1][j] =
                        formatter.formatCellValue(
                        sheet.getRow(i)
                             .getCell(j));
            }
        }

        workbook.close();
        fis.close();

        return data;
    }

    // ==========================
    // LOGIN DATA
    // ==========================

    public static String[] getLoginData()
            throws Exception {

        File file =
                new File(PATH);

        System.out.println(
                "Path : "
                + file.getAbsolutePath());

        System.out.println(
                "Exists : "
                + file.exists());

        System.out.println(
                "Size : "
                + file.length());

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(
                "LoginData");

        DataFormatter formatter =
                new DataFormatter();

        String username =
                formatter.formatCellValue(
                sheet.getRow(1)
                     .getCell(0));

        String password =
                formatter.formatCellValue(
                sheet.getRow(1)
                     .getCell(1));

        workbook.close();
        fis.close();

        return new String[] {
                username,
                password
        };
    }

    // ==========================
    // PLACE TEMPLATE DATA
    // ==========================

    public static List<String>
    getTemplateNames(
            String sheetName)
            throws Exception {

        List<String> templates =
                new ArrayList<>();

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(sheetName);

        DataFormatter formatter =
                new DataFormatter();

        for(int i = 1;
            i <= sheet.getLastRowNum();
            i++) {

            String templateName =
                    formatter.formatCellValue(
                    sheet.getRow(i)
                         .getCell(0));

            templates.add(
                    templateName);
        }

        workbook.close();
        fis.close();

        return templates;
    }

    // ==========================
    // PRODUCE TEMPLATE DATA
    // ==========================

    public static List<String[]>
    getProduceData()
            throws Exception {

        List<String[]> data =
                new ArrayList<>();

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(
                "ProduceTemplates");

        DataFormatter formatter =
                new DataFormatter();

        for(int i = 1;
            i <= sheet.getLastRowNum();
            i++) {

            String templateName =
                    formatter.formatCellValue(
                    sheet.getRow(i)
                         .getCell(0));

            String documentName =
                    formatter.formatCellValue(
                    sheet.getRow(i)
                         .getCell(1));

            data.add(
                    new String[] {
                            templateName,
                            documentName
                    });
        }

        workbook.close();
        fis.close();

        return data;
    }
}