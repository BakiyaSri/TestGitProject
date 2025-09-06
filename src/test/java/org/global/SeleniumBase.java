package org.global;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumBase {
	
	public static WebDriver driver;
	//String validation=driver.getCurrentUrl();
	public static JavascriptExecutor javascriptExecutor =(JavascriptExecutor)driver;
	public static Select select;
	public static Actions ac;
	public static Alert alert;
	public static Robot robot;
	
	public void BrowserLaunch(String browserType) {
		switch(browserType){
			case "Chrome":
				driver=new ChromeDriver();
				
				break;
			case "Edge":
				driver=new EdgeDriver();		
		}
		
	}
	
	public void getUrl(String url) {
		driver.get(url);
	}
	public void windowmaxi() {
		driver.manage().window().maximize();
	}
	public void sendKeysByJava(By element, String keysToSend) {
		driver.findElement((By) element).sendKeys(keysToSend);
	}
	public void clickByJava(By element) {
		driver.findElement((By)element).click();
	}
	public void enterbyrobot() throws AWTException {
		robot=new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
	public void alerts(String value) {
		alert=driver.switchTo().alert();
		switch(value) {
		case "accept":
			alert.accept();
			break;
		case "dismiss":
			alert.dismiss();
			break;
		case "prompt":
			alert.sendKeys("Hii");
			alert.accept();
		}
		
	}
	public void mouse(String locator) {
		ac=new Actions(driver);
		WebElement element =driver.findElement(By.xpath(locator));
		ac.moveToElement(element).perform();
	}
	public void doubleclick(String locator) {
		ac=new Actions(driver);
		WebElement element =driver.findElement(By.xpath(locator));
		ac.doubleClick(element).perform();
		
	}
	public void draganddrop(String locator,String locator1) {
		ac=new Actions(driver);
		WebElement element =driver.findElement(By.xpath(locator));
		WebElement element1 =driver.findElement(By.xpath(locator1));
		ac.dragAndDrop(element, element1).perform();
		
	}
	public void CloseOnlyChildWindow(String locator) throws InterruptedException {
	   

	        String parentWindow = driver.getWindowHandle();

	        
	        WebElement element =driver.findElement(By.xpath(locator));
	        element.click();

	        
	       
	        Set<String> allWindows = driver.getWindowHandles();

	        for (String windowHandle : allWindows) {
	            if (!windowHandle.equals(parentWindow)) {
	                // Switch to child window
	                driver.switchTo().window(windowHandle);
	                Thread.sleep(2000);

	  
	                driver.close();
	            }
	        }

	        // Switch back to the parent window
	        driver.switchTo().window(parentWindow);

	       	    }

	public void scrollDownUp(String up_down,String locator) {
		javascriptExecutor = (JavascriptExecutor) driver;

		switch (up_down) {
		case "down":
			 WebElement element =driver.findElement(By.xpath(locator));
			javascriptExecutor.executeScript("arguments[0].scrollIntoView(true)", element);
			element.click();
			break;

		case "up":
			 WebElement element1 =driver.findElement(By.xpath(locator));
			javascriptExecutor.executeScript("arguments[0].scrollIntoView(false)", element1);
			break;

		default:
			System.out.println("In Valid Scroll Type");
			break;
		}
			
	}
	
	
	public void scroll(String locator,int xoffset,int yoffset ) {
		WebElement element =driver.findElement(By.xpath(locator));
		ac.dragAndDropBy(element,xoffset,yoffset).perform();
		

	
		
	}
	public String getDataFromExcel(int rownum,int cellnum) {
		String value = null;

		try {

	
			File file = new File("C:\\Users\\Star\\NewEclipseWorkspace\\Automaton_Testing_Practice\\Database\\Automation Testing.xlsx");

			
			FileInputStream fileInputStream = new FileInputStream(file);

		
			Workbook book = new XSSFWorkbook(fileInputStream); 

		
			Sheet sheet = book.getSheet("Sheet1");

			
			Row row = sheet.getRow(rownum);

	
			Cell cell = row.getCell(cellnum);

	
			CellType cellType = cell.getCellType();

			switch (cellType) {
			case STRING:
			
				value = cell.getStringCellValue();

				break;

			case NUMERIC:
				

				if (DateUtil.isCellDateFormatted(cell)) {
					
					Date dateCellValue = cell.getDateCellValue();

					
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
					value = simpleDateFormat.format(dateCellValue);

				} else {

			
					double numericCellValue = cell.getNumericCellValue();

					
					BigDecimal valueOf = BigDecimal.valueOf(numericCellValue);
					value = valueOf.toString();

				}
				break;

			default:
				System.out.println("InValid Cell Format");
				break;
			}

		} catch (Exception e) {

		}

		return value;
	}


	}
	


