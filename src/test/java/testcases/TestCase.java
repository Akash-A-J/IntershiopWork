package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.Base;
import pages.Faq;
import pages.HomePage;
import pages.InstitutionRequest;
import pages.LatestConf;
import pages.LatestIctak;
import pages.LoginPage;
import pages.Nominate;
import pages.SignOut;
import pages.UpcomingPrgm;
import utility.ExcelUtility;

public class TestCase extends Base{
	LoginPage obj;
	HomePage hbj;
	InstitutionRequest iobj;
	Nominate nobj;
	Faq fobj;
	UpcomingPrgm uobj;
	LatestIctak lobj;
	LatestConf cobj;
	SignOut sobj;
	@BeforeClass
	public void setup() {
		obj=new LoginPage(driver);
		hbj=new HomePage(driver);
		iobj=new InstitutionRequest(driver);
		nobj=new Nominate(driver);
		fobj=new Faq(driver);
		uobj=new UpcomingPrgm(driver);
		lobj=new LatestIctak(driver);
		cobj=new LatestConf(driver);
		sobj=new SignOut(driver);
	}
	@Test
	public void tc_001_login() {
		Assert.assertTrue(obj.checkText());
		obj.email("developer.05@ictkerala.org");
		obj.pass("Test@9632");
		obj.signin();
	}
	@Test
	public void tc_002_home() {
		Assert.assertTrue(hbj.home());
		hbj.clickmous();
		hbj.viewSignedMou();
		Assert.assertTrue(hbj.checkMou());
		hbj.back();
		
	}
	@Test
	public void tc_003_institutionReq() {
		Assert.assertTrue(iobj.checkInsti());
		iobj.clickinsti();
		iobj.sendReply("testing");
		iobj.createRequests("Varun", "Varun@gmail.com", "Test");
		
	}
	@Test
	public void tc_004_nominate() {
		Assert.assertTrue(nobj.checkButton());
		nobj.clickButton();
//		nobj.register();
		nobj.nominationHistory();
		
	}
	@Test
	public void tc_005_Faq() {
		Assert.assertTrue(fobj.checkFaq());
		fobj.clickFaq();
		fobj.questions();
	}
//	@Test
	public void tc_006_up() {
		uobj.viewAll();
	}
	@Test
	public void tc_007_latest() {
		lobj.digitalmou();
	}
	@Test
	public void tc_008_ltConf() throws InterruptedException {
		
		cobj.confirmation();
		cobj.otp("123456");
		Assert.assertTrue(cobj.errmsg());
		cobj.back();
	}
	@Test
	public void tc_009_signout() {
		Assert.assertTrue(sobj.sign());
		sobj.user();
		sobj.signOut();
	}
	@Test
	public void tc_010_wrong() throws IOException {
		Assert.assertTrue(obj.checkText());
		obj.email(ExcelUtility.readExcel(0, 0));
		obj.pass(ExcelUtility.readExcel(0, 1));
		obj.signin();
		Assert.assertTrue(obj.failedlogin());
	}
}
