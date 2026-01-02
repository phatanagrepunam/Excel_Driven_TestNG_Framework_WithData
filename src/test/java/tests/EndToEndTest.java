package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;
import java.util.Map;

public class EndToEndTest extends BaseTest {

 @Test
 public void runUserFlow() {

  LoginPage lp = new LoginPage();
  RegistrationPage rp = new RegistrationPage();
  ProductPage pp = new ProductPage();
  CheckoutPage cp = new CheckoutPage();

  for (Map<String,String> r : login)
   if (r.get("UserId").equals(userId))
    lp.login(r.get("Username"), r.get("Password"));

  for (Map<String,String> r : reg)
   if (r.get("UserId").equals(userId))
    rp.register(r.get("FirstName"), r.get("LastName"));

  for (Map<String,String> r : prod)
   if (r.get("UserId").equals(userId))
    pp.addProduct(r.get("ProductName"));

  for (Map<String,String> r : chk)
   if (r.get("UserId").equals(userId))
    cp.checkout(r.get("PromoCode"), r.get("Country"));
 }
}