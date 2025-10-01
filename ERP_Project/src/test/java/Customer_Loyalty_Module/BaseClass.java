package Customer_Loyalty_Module;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BaseClass 
{
		WebDriver driver;
		
		public BaseClass(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		//Login
		@FindBy(xpath=	"//*[@formcontrolname='username']")WebElement txt_username; 
		@FindBy(xpath="//*[@formcontrolname='password']") WebElement txt_password;
		@FindBy(xpath="//button[text()='Login']") WebElement txt_LoginBtn;
		
		//Customer Loyalty
		@FindBy(xpath="//*[@routerlink='/customer1']") WebElement txt_cust_Loyalty;
		
		//Customers
	    @FindBy(xpath ="//*[@href='/customer-loyalty-program/customer']") WebElement txt_customers_btn;
	    @FindBy(xpath="//*[@name='name']") WebElement txt_name;
	    @FindBy(xpath="//*[@name='mobileNumber']") WebElement txt_mobileNo;
	    @FindBy(xpath="//*[@name='email']") WebElement txt_email;
	    @FindBy(xpath="//*[@type='submit']") WebElement txt_add_Cust;
	    
	    //Redemption
        @FindBy(xpath="//*[@href='/customer-loyalty-program/redemptions']") WebElement txt_redemptions;
	    @FindBy(xpath="//*[@formcontrolname='customerId']") WebElement txt_redemptions_CustID;
	    @FindBy(xpath="//*[@formcontrolname='pointsRedeemed']") WebElement txt_redeempoints;
        @FindBy(xpath="//*[@class='btn-submit']") WebElement txt_addRedeem;
        
        //Program Rules
        @FindBy(xpath="//*[@href='/customer-loyalty-program/rules']") WebElement txt_program_rules;
        @FindBy(xpath="//*[@name='customerId']") WebElement txt_prg_rules_custID;
        @FindBy(xpath="//*[@name='pointsPerCurrencyUnit']") WebElement txt_points_per_currency_unit;
        @FindBy(xpath="//*[@name='minPurchaseAmount']") WebElement txt_min_purchase_amount;
        @FindBy(xpath="//*[@name='validFrom']") WebElement txt_valid_from;
        @FindBy(xpath="//*[@name='validTo']") WebElement txt_valid_to;
        @FindBy(xpath=" //*[@class='btn-submit']") WebElement txt_add_rule;

        //Point Transactions    
        @FindBy(xpath="//*[@href='/customer-loyalty-program/transactions']") WebElement txt_point_transaction;
        @FindBy(xpath="//*[@formcontrolname='customerId']") WebElement txt_point_trasction_id;
        @FindBy(xpath="//*[@formcontrolname='pointsEarned']") WebElement txt_points_earned;
        @FindBy(xpath="//*[@formcontrolname='pointsRedeemed']") WebElement txt_points_redeemed;
        @FindBy(xpath="//*[@formcontrolname='transactionType']/option") WebElement txt_transaction_Type;
        @FindBy(xpath="//*[@class='btn-submit']") WebElement txt_submit_button;

        //Reward Offers
        @FindBy(xpath="//*[@href='/customer-loyalty-program/offers']") WebElement txt_rewards_offers_btn;
        @FindBy(xpath="//*[@name='customerId']") WebElement txt_rewards_custID;
        @FindBy(xpath="//*[@id='description']") WebElement txt_reward_description;
        @FindBy(xpath="//*[@name='validFrom']") WebElement txt_rewardoffer_validfrom;
        @FindBy(xpath="//*[@name='validTo']") WebElement txt_rewardoffer_validto;
        @FindBy(xpath="//*[@name='pointsRequired']") WebElement txt_rewards_points_required;
        @FindBy(xpath="//*[@class='btn-submit']") WebElement txt_add_offer_btn;

        
        

		public void Enter_Username(String name) throws InterruptedException
		{
			Thread.sleep(2000);
			txt_username.sendKeys(name);
		}
	
		public void Enter_Password(String pass) throws InterruptedException
		{
			Thread.sleep(2000);
			txt_password.sendKeys(pass);
		}
			
		public void Press_LoginBTN() throws InterruptedException
		{
			Thread.sleep(2000);
			txt_LoginBtn.click();
		}
			
		public void Press_Customer_Loyality() throws InterruptedException
		{
			Thread.sleep(5000);
		     txt_cust_Loyalty.click();
		}
			
		public void Press_Customers_Button() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_customers_btn.click();
		}
		
		public void Enter_Name(String name) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_name.sendKeys(name);
		}
			
		public void Enter_MobileNumer(String number) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_mobileNo.sendKeys(number);
		}
		
		public void Enter_Email(String email) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_email.sendKeys(email);
		}
			
		public void Press_AddCustomer() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_add_Cust.click();
		}
			
		public void Press_Redemptions() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_redemptions.click();
		}
		
		public void Enter_Redeptions_CustomerID(String id) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_redemptions_CustID.sendKeys(id);
		}

		public void Enter_Redeem_Points(String points) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_redeempoints.sendKeys(points);
		}

		public void Press_Add_Redeem_Btn() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_addRedeem.click();;
		}
		
		public void Press_Program_Rules_Btn() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_program_rules.click();;
		}
		
		public void Enter_Program_Rules_CustID(String PR_ID) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_prg_rules_custID.sendKeys(PR_ID);;
		}
		
		public void Enter_Points_Per_Currency_Unit(String points) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_points_per_currency_unit.sendKeys(points);
		}
		
		public void Enter_Min_Purchase_Amount(String amount) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_min_purchase_amount.sendKeys(amount);
		}
		
		public void Select_Valid_From_Date() throws InterruptedException
		{
			Thread.sleep(5000);
			Select slt=new Select(txt_valid_from);
			slt.selectByVisibleText("01/01/2025");
		}
		
		public void Select_Valid_To_Date() throws InterruptedException
		{
			Thread.sleep(5000);
			Select slt=new Select(txt_valid_to);
			slt.selectByVisibleText("04/01/2025");
		}
		
		public void Press_Add_Rule() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_add_rule.click();
		}
		
		public void Press_Point_Transactions() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_point_transaction.click();
		}
		
		public void Enter_Point_TransactionID(String pointsID) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_point_trasction_id.sendKeys(pointsID);
		}
		
		public void Enter_Points_Earned(String earnedpoints) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_points_earned.sendKeys(earnedpoints);
		}
		
		public void Enter_Points_Redeemed(String redeemedpoints) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_points_redeemed.sendKeys(redeemedpoints);
		}
		
		public void Select_Transaction_Type() throws InterruptedException
		{
			Thread.sleep(5000);
			Select sel = new Select(txt_transaction_Type);
			sel.selectByVisibleText("REDEEM");
				
        }
		
		public void Press_Submit_Button() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_submit_button.click();
				
        }
		
		public void Press_Rewards_Button() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_rewards_offers_btn.click();
				
        }
		
		public void Enter_Rewrad_CustomerID(String rewardID) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_rewards_custID.sendKeys(rewardID);
				
        }
		
		public void Enter_Reward_Description(String description) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_reward_description.sendKeys(description);
				
        }
		
		public void Select_RewardOffer_ValidFrom() throws InterruptedException
		{
			Thread.sleep(5000);
			Select slt=new Select(txt_rewardoffer_validfrom);
			slt.selectByVisibleText("01/10/2025");
				
        }
		
		public void Select_RewardOffer_ValidTo() throws InterruptedException
		{
			Thread.sleep(5000);
			Select slt=new Select(txt_rewardoffer_validto);
			slt.selectByVisibleText("05/10/2025");
			
				
        }
		
		public void Enter_Rewards_Points_Required(String reqrewardpoints) throws InterruptedException
		{
			Thread.sleep(5000);
			txt_rewards_points_required.sendKeys(reqrewardpoints);
				
        }
		
		public void Press_Add_Offer_Button() throws InterruptedException
		{
			Thread.sleep(5000);
			txt_add_offer_btn.click();
				
        }
		
}
