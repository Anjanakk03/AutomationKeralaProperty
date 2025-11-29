package testPkgKerala;

import org.testng.annotations.Test;
import basePkgKerala.BaseClsKerala;
import pagePkgKerala.PageClsKerala;
import utilityPkgKerala.utilityClsKerala;

public class TestClsKerala extends BaseClsKerala
{
	@Test
	public void tests()
	{	
		test=extent.createTest("DataDriven Test");
		PageClsKerala ob=new PageClsKerala(driver);
		String xl="C:\\Users\\User\\OneDrive\\Documents\\Book3.xlsx";
		String sh="Sheet1";
		int rc=utilityPkgKerala.utilityClsKerala.getRowVal(xl,sh);
		ob.loginClick();
		for(int i=1;i<=rc;i++)
		{
			String user=utilityClsKerala.getStringDetail(xl, sh, i, 0);
			String pass=utilityClsKerala.getStringDetail(xl, sh, i, 1);
			ob.setval(user, pass);
            ob.click();
		}
	}
}
