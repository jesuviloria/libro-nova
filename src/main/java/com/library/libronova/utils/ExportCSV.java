/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.utils;

import javax.swing.JTable;
import javax.swing.table.TableModel;
import java.io.FileWriter;
import java.io.IOException;

public class ExportCSV {

    public static void exportToCSV(JTable table, String filePath) throws IOException {
        TableModel model = table.getModel();
        try (FileWriter csv = new FileWriter(filePath)) {
            for (int i = 0; i < model.getColumnCount(); i++) {
                csv.write(model.getColumnName(i));
                if (i < model.getColumnCount() - 1) csv.write(",");
            }
            csv.write("\n");

            for (int row = 0; row < model.getRowCount(); row++) {
                for (int col = 0; col < model.getColumnCount(); col++) {
                    Object value = model.getValueAt(row, col);
                    csv.write(value == null ? "" : value.toString());
                    if (col < model.getColumnCount() - 1) csv.write(",");
                }
                csv.write("\n");
            }
        }
    }
}

