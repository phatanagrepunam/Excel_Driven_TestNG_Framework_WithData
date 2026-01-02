package base;

import org.testng.annotations.BeforeClass;

import utils.ExcelUtil;
import java.util.*;

public class BaseTest {

 protected String file = "Data/TestData.xlsx";
 protected String userId;

 protected List<Map<String,String>> login, reg, prod, chk;

 @BeforeClass
 public void setup() {

  login = ExcelUtil.getSheetData(file, "Login");
  reg = ExcelUtil.getSheetData(file, "Registration");
  prod = ExcelUtil.getSheetData(file, "Product");
  chk = ExcelUtil.getSheetData(file, "Checkout");

  for (Map<String,String> r : login) {
   if (r.get("Execute").equalsIgnoreCase("Y")) {
    userId = r.get("UserId");
    break;
   }
  }
 }
}