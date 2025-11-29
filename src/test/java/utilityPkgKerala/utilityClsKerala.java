package utilityPkgKerala;

import java.io.File;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class utilityClsKerala 
{
 public static int getRowVal(String xl,String sh)
 {
	 try
	 {
	 File fp=new File(xl);
	 XSSFWorkbook wb=new XSSFWorkbook(fp);
	 return wb.getSheet(sh).getLastRowNum();
	 }
	 catch(Exception e)
	 {
		 return 0;
	 }
 }
 public static String getStringDetail(String xl,String sh,int r,int c)
 {
	 try 
	 {
		 File fp=new File(xl);
		 XSSFWorkbook wb=new XSSFWorkbook(fp);
		 XSSFCell cell=wb.getSheet(sh).getRow(r).getCell(c);
		 if(cell.getCellType()==CellType.STRING)
		 {
			 return cell.getStringCellValue();
		 }
		 else
		 {
			 return cell.getRawValue();
		 }
	 }
	 catch(Exception e)
	 {
		 return "";
	 }
 }
}
