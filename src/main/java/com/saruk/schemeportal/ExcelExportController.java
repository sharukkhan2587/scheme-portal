package com.saruk.schemeportal;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@Controller
public class ExcelExportController {

    @Autowired
    private SchemeRepository repository;

    @GetMapping("/export/excel")
    public void exportToExcel(HttpServletResponse response) throws IOException {

        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=applications.xlsx");

        List<SchemeApplication> list = repository.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Applications");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Email");
        header.createCell(3).setCellValue("Scheme Name");
        header.createCell(4).setCellValue("Status");

        int rowCount = 1;

        for (SchemeApplication app : list) {

            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue(app.getId());
            row.createCell(1).setCellValue(app.getName());
            row.createCell(2).setCellValue(app.getEmail());
            row.createCell(3).setCellValue(app.getSchemeName());
            row.createCell(4).setCellValue(app.getStatus());
        }

        workbook.write(response.getOutputStream());
        workbook.close();
    }
}