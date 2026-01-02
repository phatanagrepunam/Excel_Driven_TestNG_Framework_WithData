package utils;

import java.io.FileInputStream;
import java.util.*;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtil {

 public static List<Map<String,String>> getSheetData(String file, String sheet) {
  List<Map<String,String>> data = new ArrayList<>();

  try (FileInputStream fis = new FileInputStream(file);
       Workbook wb = WorkbookFactory.create(fis)) {

   Sheet sh = wb.getSheet(sheet);
   Row header = sh.getRow(0);

   for (int i = 1; i <= sh.getLastRowNum(); i++) {
    Row row = sh.getRow(i);
    Map<String,String> map = new LinkedHashMap<>();

    for (int j = 0; j < header.getLastCellNum(); j++) {
     String key = header.getCell(j).toString();
     String value = row.getCell(j).toString();
     map.put(key, value);
    }
    data.add(map);
   }
  } catch (Exception e) {
   e.printStackTrace();
  }
  return data;
 }
}