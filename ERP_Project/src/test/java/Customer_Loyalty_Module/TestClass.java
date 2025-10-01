package Customer_Loyalty_Module;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class TestClass 
{
	   WebDriver driver;
   	   BaseClass base = new BaseClass(driver);

       @BeforeClass
       public void launchBrowser()
       {
	     WebDriverManager.chromedriver().setup();
	     driver = new ChromeDriver();
	    // driver = new EdgeDriver();
	     driver.manage().window().maximize();
	     driver.get("http://3.90.162.233/login");	

       }

       @Test(priority=1)
       public void loginTest() throws InterruptedException
       {
    	   base.Enter_Username("Shiv");
           base.Enter_Password("Shiv@123");
           base.Press_LoginBTN();
       }
       
        @Test(priority=2)
        public void Customers() throws InterruptedException
        {
        	
            base.Press_Customer_Loyality();
            base.Press_Customers_Button();
            base.Enter_Name("Ankush Telang");
            base.Enter_MobileNumer("9689486365");
            base.Enter_Email("ankushtelang111@gmail.com");
            base.Press_AddCustomer();
            
        }
        
        @Test(priority=3)
        public void Redemptions() throws InterruptedException
        {
        	base.Press_Redemptions();
        	base.Enter_Redeptions_CustomerID("1");
        	base.Enter_Redeem_Points("25");
        	base.Press_Add_Redeem_Btn();
        	
        }
        
        @Test(priority=4)
        public void Program_Rules() throws InterruptedException
        {
        	base.Press_Program_Rules_Btn();
        	base.Enter_Program_Rules_CustID("1");
        	base.Enter_Points_Per_Currency_Unit("3");
        	base.Enter_Min_Purchase_Amount("50");
        	base.Select_Valid_From_Date();
        	base.Select_Valid_To_Date();
        	base.Press_Add_Rule();
        }
        
        @Test(priority=5)
        public void Point_Transactions() throws InterruptedException
        {
        	base.Press_Point_Transactions();
        	base.Enter_Point_TransactionID("1");
        	base.Enter_Points_Earned("10");
        	base.Enter_Points_Redeemed("3");
        	base.Select_Transaction_Type();
        	base.Press_Submit_Button();
        	
        }
       
        @Test(priority=6)
        public void Reward_Offers() throws InterruptedException
        {
        	base.Press_Rewards_Button();
        	base.Enter_Rewrad_CustomerID("1");
        	base.Enter_Reward_Description("NA");
        	base.Select_RewardOffer_ValidFrom();
        	base.Select_RewardOffer_ValidTo();
        	base.Enter_Rewards_Points_Required("2");
        	base.Press_Add_Offer_Button();
        	
        }

         @AfterClass
         public void CloseBrowser() 
         {
                	
           	//driver.quit();
        	 
         }


 }

