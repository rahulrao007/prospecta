package Utils;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import com.opencsv.exceptions.CsvValidationException;
import org.apache.commons.text.StringEscapeUtils;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jboss.aerogear.security.otp.Totp;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import Utils.Enums.InviteUser;
import contracts.IObjectService;

/**
 * Define Common Webdriver
 *
 * @author Rahul
 */
public class Common extends Locators {

    Date date = new Date();
    protected Wait<WebDriver> wait;
    static DataFormatter formatter = new DataFormatter();
    public static XSSFSheet ExcelWSheet;
    public static XSSFWorkbook ExcelWBook;
    public static XSSFCell Cell;
    public static XSSFRow Row;
    long dataPage;

    Logger logger = Logger.getLogger(String.valueOf(IObjectService.class));

    public Common(WebDriver driver) {

        super(driver);
    }

    /**
     * Find web-element for given locator.
     *
     * @param elementName
     * @return
     */
    public WebElement findElement(WebElement elementName) {


        String locator = getXPathFromWebElement(elementName);

        highlightElement(elementName);
        int count = 0;
        while (count < 4) {
            try {
                if (locator.startsWith("link=") || locator.startsWith("LINK=")) {
                    locator = locator.substring(5); // remove "link=" from
                    try {
                        if (locator.contains(" "))
                            return driver.findElement(By.partialLinkText(locator));

                        return driver.findElement(By.linkText(locator));
                    } catch (Exception e) {
                        return null;
                    }
                }
                if (locator.startsWith("id=")) {
                    locator = locator.substring(3); // remove "id=" from locator
                    try {
                        return driver.findElement(By.id(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("//") || locator.startsWith("(//")) {
                    try {
                        return driver.findElement(By.xpath(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("css=")) {

                    locator = locator.substring(4);
                    try {
                        return driver.findElement(By.cssSelector(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("name=")) {

                    locator = locator.substring(5); // remove "name=" from
                    try {
                        return driver.findElement(By.name(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else {
                    try {
                        return driver.findElement(By.id(locator));
                    } catch (Exception e) {
                        return null;
                    }

                }
            } catch (StaleElementReferenceException e) {
                e.toString();

                count = count + 1;
            }
            count = count + 4;
        }

        return null;

    }

    public String getMfaOtp() {
        String secret = "gbbyx6qbhtc7wxk7";
        Totp totp = new Totp(secret);
        String totpCode = totp.now();
        System.out.println("MF A code is : "+totpCode);
        return totpCode;
    }


    public WebElement findElementBy(WebElement elementName, String msg) {

        String locator;

        log(msg);

        locator = getXPathFromWebElement(elementName);
        WebElement ele = driver.findElement(By.xpath(locator));
        highlightElement(ele);

        int count = 0;
        while (count < 4) {
            try {
                if (locator.startsWith("link=") || locator.startsWith("LINK=")) {
                    locator = locator.substring(5); // remove "link=" from
                    try {
                        if (locator.contains(" "))
                            return driver.findElement(By.partialLinkText(locator));

                        return driver.findElement(By.linkText(locator));
                    } catch (Exception e) {
                        return null;
                    }
                }
                if (locator.startsWith("id=")) {
                    locator = locator.substring(3);
                    try {
                        return driver.findElement(By.id(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("//") || locator.startsWith("(//")) {
                    try {
                        return driver.findElement(By.xpath(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("css=")) {

                    locator = locator.substring(4);
                    try {
                        return driver.findElement(By.cssSelector(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else if (locator.startsWith("name=")) {
                    locator = locator.substring(5);
                    try {
                        return driver.findElement(By.name(locator));
                    } catch (Exception e) {
                        return null;
                    }
                } else {
                    try {
                        return driver.findElement(By.id(locator));
                    } catch (Exception e) {
                        return null;
                    }

                }
            } catch (StaleElementReferenceException e) {
                e.toString();
                count = count + 1;
            }
            count = count + 4;
        }
        return null;
    }

    public void highlightElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid yellow'", element);
    }

    public void highlightElementClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid green'", element);
    }

    public void click(WebElement locator) {
        highlightElementClick(locator);
        driver.findElement(By.xpath(String.valueOf(locator))).click();

    }


    public void dismissAlert() {
        pause(4);
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public String acceptAlert1() {
        pause(4);
        Alert alert = driver.switchTo().alert();
        String alerttext = alert.getText();

        alert.accept();
        return alerttext;
    }

    public void selectValueFromDropdown(WebElement element, String fieldName, XSSFSheet sheet, Integer row, Integer cell) {
        //  jsClick(element);
        pause(5);
        log("Get value for " + fieldName + " from excel: " + sheet.getRow(row).getCell(cell));
        type(element, sheet.getRow(row).getCell(cell).getStringCellValue());
        pause(5);
        element.sendKeys(Keys.BACK_SPACE);
        pause(15);
        findElement(element).sendKeys(Keys.DOWN);
        pause(5);
        findElement(element).sendKeys(Keys.ENTER);
        pause(5);
        log("get value for "+ fieldName + " from UI: "+element.getAttribute("value"));
    }

    /**
     * Refresh Page
     */
    public void refreshPage() {
        driver.navigate().refresh();
    }

    /**
     * Current Date to Tomorrow's Date
     *
     * @throws ParseException
     */
    public String currentDate() throws ParseException {
        Date dateNow = new Date();
        SimpleDateFormat dateformatyyyyMMdd = new SimpleDateFormat("dd/MM/yyyy"); // Date
        String date_to_string = dateformatyyyyMMdd.format(dateNow);
        String untildate = date_to_string; // Current Date
        @SuppressWarnings("unused")
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Format
        return untildate;
    }

    /**
     * Clicks on visible or not visible element.
     */
    public void jsClick(WebElement locator) {
        WebElement element = this.findElement(locator);
        waitUntilElementToBeVisible(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='4px solid green'", element);
        js.executeScript("return arguments[0].click();", element);
        pause(5);
    }

    public void jsClick(String locator) {
        WebElement element = driver.findElement(By.xpath(locator));
        waitUntilElementToBeVisible(element);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='4px solid green'", element);
        js.executeScript("return arguments[0].click();", element);
        pause(5);
    }

    public void scrollPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");
    }


    /**
     * Log given message to Reporter output.
     *
     * @param print Message/Log to be reported.
     */
    public void log(String print) {
        String message = "Step :: " + print;
        if (message.startsWith("Step")) {
            int stepcount = BasePage.steps.get();
            String[] msg = message.split("::");
            Reporter.log("<br>" + msg[0].trim() + " " + stepcount + " : " + msg[1].trim());
            System.out.println(msg[0].trim() + " " + stepcount + " : " + msg[1].trim());
            //   logger.info(msg[0].trim() + " " + stepcount + " : " + msg[1].trim());
            System.out.flush();
            //  Allure.step(msg[0].trim() + " " + stepcount + " : " + msg[1].trim());
            BasePage.steps.set(stepcount + 1);
        } else {
            Reporter.log("<br>Message : " + message);
            System.out.println("Message : " + message);
            //     logger.info("Message : " + message);
            System.out.flush();
        }
    }

    /**
     * Get text in a given element.
     *
     * @param elementName Locator of element.
     * @return text in given element.
     */
    public String getText(WebElement elementName) {
        String text;
        try {
            text = this.findElement(elementName).getText();
        } catch (Exception e) {
            text = "Element was not found";
        }
        return text;
    }


    public void open(String url) {
        driver.get(url);
    }

    /**
     * Get value of given element dynamically.
     *
     * @param locator Locator of element.
     * @return Dynamic value.
     */
    public String getValue(WebElement locator) {
        return this.findElement(locator).getAttribute("value");
    }

    /**
     * Checks if given element is being displayed on page.
     *
     * @param elementName Locator of element. test the element present if mot
     *                    contains the elemennts is ok
     * @return true if displayed else false.
     */
    public boolean isElementDisplayed(WebElement elementName) {
        WebElement webElement;
        try {
            webElement = driver.findElement(By.xpath(getXPathFromWebElement(elementName)));
            return webElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementDisplayed(String dynamicXpathOfElement) {
        WebElement webElement;
        try {
            webElement = driver.findElement(By.xpath(dynamicXpathOfElement));
            return webElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementNotDisplayed(WebElement elementName) {
        WebElement webElement;
        try {
            webElement = this.findElement(elementName);
            return !webElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

	 public boolean isDisplayed(WebElement elementName) {
        try {
            elementName.isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForElement(WebElement webElement) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getXPathFromWebElement(webElement))));
    }

    private String getXPathFromWebElement(WebElement webElement) {
        String sourceElement = webElement.toString();
        String[] tempArr = sourceElement.split("-> ");
        String[] tempXPathArr = tempArr[1].split(": ");
        @SuppressWarnings("unused")
        String locatorName = tempXPathArr[0];
        String locatorValue = tempXPathArr[1].substring(0, tempXPathArr[1].length() - 1);
        return locatorValue;
    }

    /**
     * Wait Until Element To Visible
     *
     * @param element
     * @return
     */
    public WebElement waitUntilElementToBeVisible(WebElement element) {
        waitForLoad(driver);
        return getWait().ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOf(element));

    }
    // For complete page load
    public void waitForLoad(WebDriver driver) {
        ExpectedCondition<Boolean> pageLoadCondition = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
            }
        };
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(pageLoadCondition);
    }
    public long startTime() {
        dataPage = System.currentTimeMillis();
        return dataPage;
    }

    public void endTime(String msg) {
        //long dataPage = System.currentTimeMillis();
        long dataPageLoad = System.currentTimeMillis();
        long totalTimeDataPageLoad = dataPageLoad - dataPage;

        log("Total Time for loading the " + msg + " in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeDataPageLoad));

    }

    /**
     * Webdriver Wait
     *
     * @return
     */
    public WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(150));
    }

    /**
     * Checks if element loaded in browser memory.
     *
     * @param locator Locator of element.
     * @return true if loaded else false.
     */
    public boolean isElementPresent(WebElement locator) {
        WebElement webElement = this.findElement(locator);
        if (webElement != null) {
            return true;
        } else {

            return false;
        }
    }

    public boolean existsElement(String xpath) {
        try {
            driver.findElement(By.xpath(xpath));
        } catch (NoSuchElementException e) {
            return false;
        }
        return true;
    }

    /**
     * Assertion to check that given element is not present.
     *
     * @param locator Locator of element.
     */
    public void assertElementNotPresent(WebElement locator) {
        Assert.assertFalse(isElementPresent(locator));
    }

    /**
     * Assertion to check that given element is present.
     *
     * @param locator Locator of element.
     */
    public void assertElementPresent(WebElement locator) {
        Assert.assertTrue(isElementPresent(locator));
    }

    /**
     * Pauses for given seconds.
     *
     * @param secs
     */
    public void pause(int secs) {
        try {
            Thread.sleep(secs * 200);
        } catch (InterruptedException interruptedException) {

        }
    }

    public void scrollToElement(WebElement element) throws InterruptedException {
        WebElement ele = driver.findElement(By.xpath(getXPathFromWebElement(element)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
        Thread.sleep(500);
    }

    public void dynamicScrollToElementWithPath(String xpath) throws InterruptedException {
        WebElement ele = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
        Thread.sleep(500);
    }


    public XSSFSheet getDataFromExcelSheet(String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream("Test_data1.xlsx");
        @SuppressWarnings("resource")
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        return sheet;
    }


    public static XSSFSheet getRecordFromExcelSheet(String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream("record_for_change_scenario.xlsx");
        @SuppressWarnings("resource")
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        return sheet;
    }

    /**
     * Clears the fields
     *
     * @param locator
     * @param string  New text/value.
     */
    public void fieldClear(WebElement locator, String string) {
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            locator.sendKeys(Keys.CONTROL, "a");
        } else {
            locator.sendKeys(Keys.META, "a");
        }
        locator.sendKeys(Keys.DELETE);
    }

    /**
     * Clears and type new value into given text-box.
     *
     * @param locator
     * @param string  New text/value.
     */
    public void type(WebElement locator, String string) {
        waitUntilElementToBeVisible(locator);
        jsClick(locator);
        pause(5);
        findElement(locator).clear();
        pause(5);
        findElement(locator).sendKeys(string);
        pause(10);
    }

    public int getTestRunCounter() {
        return Integer.parseInt(properties.getProperty("runCount"));
    }

    public void incrementTestRunCounter(int currentCounter) {

        properties.setProperty("runCount", String.valueOf(currentCounter + 1));
        try (OutputStream output = new FileOutputStream("runCount.properties")) {
            properties.store(output, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String generateRandomChars(int length) {
        return RandomStringUtils.randomAlphabetic(length).toLowerCase();
    }

    public void assertTwoValuesAreEqual(Object value1, Object value2) {
        Assert.assertEquals(value1, value2);
    }

    public void assertTwoValuesAreEqualInt(Object value1, Object value2) {
        Assert.assertEquals(value1, value2);
    }

    public void assertTwoValuesAreNotEqual(Object value1, Object value2) {
        Assert.assertNotEquals(value1, value2);
    }

    public static ArrayList<String> getColumnData(String sheetname, String header) throws IOException {
        int rownum = 0;
        ArrayList<String> code = new ArrayList<String>();
        formatter = new DataFormatter();
        FileInputStream fin = new FileInputStream("Test_data1.xlsx");
        ExcelWBook = new XSSFWorkbook(fin);
        ExcelWSheet = ExcelWBook.getSheet(sheetname);
        try {
            int rowCount = ExcelWSheet.getLastRowNum();
            for (int i = 0; i < rowCount; i++) {
                rownum = i + 1;
                code.add(getCellData(rownum, header));
            }
            ExcelWBook.close();
            fin.close();
        } catch (Exception e) {

        }
        return code;
    }


    //use below function in following way : common.getColumnDataFromDesiredExcelFile("./downloads/abcd.xlsx","anySheetsNamed","theColoumnName");
    public ArrayList<String> getColumnDataFromDesiredExcelFile(String excelFileLocation,String sheetNameOfExcelFile, String coloumnName) throws IOException {
        int rownum = 0;
        ArrayList<String> code = new ArrayList<String>();
        formatter = new DataFormatter();
        FileInputStream fin = new FileInputStream(excelFileLocation);
        ExcelWBook = new XSSFWorkbook(fin);
        ExcelWSheet = ExcelWBook.getSheet(sheetNameOfExcelFile);
        try {
            int rowCount = ExcelWSheet.getLastRowNum();
            for (int i = 0; i < rowCount; i++) {
                rownum = i + 1;
                code.add(getCellData(rownum, coloumnName));
            }
            ExcelWBook.close();
            fin.close();
        } catch (Exception e) {
            log("Exception caught while reading all values from "+excelFileLocation+" from "+sheetNameOfExcelFile+"'s "+coloumnName+" coloumn, Exception : "+e);
        }
        return code;
    }
    
    //Function to get count of rows in CSV by header name. Use it like this - common.getColumnDataFromCSV("./downloads/Sales Tax Grid (Header Data).csv","RECORDNUMBER");
    public ArrayList<String> getColumnDataFromCSV(String fileLocation, String columnName) throws IOException {
        ArrayList<String> columnData = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileLocation))) {
            String line = br.readLine();
            if (line == null) {
                System.out.println("CSV file is empty.");
                return columnData;
            }
            String[] headers = line.split(",");
            int columnIdx = -1;
            for (int i = 0; i < headers.length; i++) {
                if (headers[i].trim().equalsIgnoreCase(columnName)) {
                    columnIdx = i;
                    break;
                }
            }
            if (columnIdx == -1) {
                System.out.println("Column not found: " + columnName);
                return columnData;
            }
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length > columnIdx) {
                    columnData.add(values[columnIdx].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            throw e;
        }
        return columnData;
    }

    public static String getCellData(int RowNum, String Header) throws Exception {
        try {
            String value = formatter.formatCellValue(ExcelWSheet.getRow(RowNum).getCell(readHeader(Header)));
            return value;
        } catch (Exception e) {
            return "";
        }
    }

    public static int readHeader(String Header) {
        try {
            int colNum = ExcelWSheet.getRow(0).getLastCellNum();
            Row = ExcelWSheet.getRow(0);
            for (int j = 0; j < colNum; j++) {
                Cell = Row.getCell(j);
                String cellValue = formatter.formatCellValue(Cell);
                if (cellValue.equalsIgnoreCase(Header)) {
                    return j;
                }
            }
        } catch (Exception e) {
        }
        return -1;
    }

    public String generateRandomNumber(int charLength) {
        return String.valueOf(charLength < 1 ? 0 : new Random()
                .nextInt((9 * (int) Math.pow(10, charLength - 1)) - 1)
                + (int) Math.pow(10, charLength - 1));
    }

    public void waitForURLChangeFrom(String currentURL) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(currentURL)));
    }

    public static ArrayList<String> getColumnDataComponentTestData(String sheetname, String header) throws IOException {
        int rownum = 0;
        ArrayList<String> code = new ArrayList<String>();
        formatter = new DataFormatter();
        FileInputStream fin = new FileInputStream("Component_Testdata.xlsx");
        ExcelWBook = new XSSFWorkbook(fin);
        ExcelWSheet = ExcelWBook.getSheet(sheetname);
        try {
            int rowCount = ExcelWSheet.getLastRowNum();
            for (int i = 0; i < rowCount; i++) {
                rownum = i + 1;
                code.add(getCellData(rownum, header));
            }
            ExcelWBook.close();
            fin.close();
        } catch (Exception e) {

        }
        return code;
    }

    public int countDigits(String number) {
        int count = 0;

        for (char digit : number.toCharArray()) {
            if (Character.isDigit(digit)) {
                count++;
            }
        }
        return count;
    }

    public void selectValueFromDropdown(WebElement locator, String logMessage, String inputValue) {
        pause(5);
        waitUntilElementToBeVisible(locator);
        jsClick(locator);
        log(logMessage);
        type(locator, inputValue);
        pause(20);
        findElement(locator).sendKeys(Keys.DOWN);
        findElement(locator).sendKeys(Keys.ENTER);
    }

    /**
     * Current Date in dd.mm.yyyy format
     *
     * @throws ParseException
     */
    public String current_Date() throws ParseException {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return currentDate.format(formatter);
    }

    public WebElement waitForElementToBeClickable(WebDriver driver, WebElement element, long timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public void setCellData(String dataFile, String sheet, String result, int rowNum, int colNum)
            throws IOException {
        try (FileInputStream excelFile = new FileInputStream("downloads" + File.separator + dataFile)) {
            ExcelWBook = new XSSFWorkbook(excelFile);
            ExcelWSheet = ExcelWBook.getSheet(sheet);
            Row = ExcelWSheet.getRow(rowNum);
            if (Row == null) {
                Row = ExcelWSheet.createRow(rowNum);
            }
            Cell = Row.getCell(colNum);
            if (Cell == null) {
                Cell = Row.createCell(colNum);
                Cell.setCellValue(result);
            } else {
                Cell.setBlank();
                Cell.setCellValue(result);
            }
            /* Constant variables Test Data path and Test Data file name */
            FileOutputStream fileOut = new FileOutputStream("downloads" + File.separator + dataFile);
            ExcelWBook.write(fileOut);
            fileOut.flush();
            fileOut.close();
        }
    }

    public void deleteDirectory(File directoryToBeDeleted) {
        File[] allContents = directoryToBeDeleted.listFiles();
        if (allContents != null) {
            for (File file : allContents) {
                deleteDirectory(file);
            }
        }
        directoryToBeDeleted.delete();
    }

    @SuppressWarnings("unused")
    public static XSSFWorkbook readExcelFileFromSharePoint(String sharePointFileUrl) throws IOException {
        URL url = new URL(sharePointFileUrl);
        HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
        try (InputStream inputStream = connection.getInputStream()) {
            return new XSSFWorkbook(inputStream);
        }
    }

    public boolean isElementClickable(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public Set<Integer> getUniqueRandomNumber(List<WebElement> element, InviteUser type) {
        Set<Integer> generatedNumbers = new HashSet<>();

        Random random = new Random();
        int minIndex = 2;
        int maxIndex = element.size();
        int randomIndex = 0;
        if (type == InviteUser.MULTI_SELECT) {
            randomIndex = new Random().nextInt(maxIndex - minIndex + 1) + minIndex;
        } else if (type == InviteUser.SINGLE_SELECT) {
            randomIndex = 1;
        }

        for (int i = 0; i < randomIndex; i++) {
            int number = random.nextInt(element.size() - 2) + 2;
            generatedNumbers.add(number);
        }
        return generatedNumbers;
    }

    public String read_excel_file(String sheetName, int rowNum, int colNum) throws IOException {
        log("Reading excel file");
        StringBuilder data = new StringBuilder();
        try {
            File excel = new File("downloads\\Table workflow.xlsx");
            FileInputStream fis = new FileInputStream(excel);
            XSSFWorkbook excelBook = new XSSFWorkbook(fis);
            XSSFSheet sheet = excelBook.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows(); // Total number of rows
            for (int i = 0; i < rows; i++) {
                Row r = sheet.getRow(i);
                if (r != null) {
                    int cols = r.getLastCellNum(); // Total number of columns in the current row
                    for (int j = 1; j < cols; j++) { // Starting from column 1
                        Cell c = r.getCell(j);
                        if (c != null) {
                            String cellValue = "";
                            switch (c.getCellType()) {
                                case STRING:
                                    cellValue = c.getStringCellValue();
                                    break;
                                case NUMERIC:
                                    cellValue = String.valueOf(c.getNumericCellValue());
                                    break;
                                case BOOLEAN:
                                    cellValue = String.valueOf(c.getBooleanCellValue());
                                    break;
                                case FORMULA:
                                    cellValue = c.getCellFormula();
                                    break;
                                default:
                                    cellValue = ""; // Handle other types as needed
                            }
                            data.append(cellValue).append("\t"); // Assuming tab-separated output
                        }
                    }
                    data.append("\n"); // Move to the next row
                }
            }
            log("All values read successfully."+data);

        } catch (IOException ie) {
            ie.printStackTrace();
        }
        return data.toString();
    }

    public void write_excel_file(String sheetName, int rowNum, int colNum, String data) throws IOException {
        log("Writing excel file");
        try {
            File excel = new File("downloads\\TeamInviteTemplate.xlsx");
            FileInputStream fis = new FileInputStream(excel);
            XSSFWorkbook excelBook = new XSSFWorkbook(fis);
            XSSFSheet sheet = excelBook.getSheet(sheetName);
            Row r = sheet.getRow(rowNum);
            if (r == null) {
                r = sheet.createRow(rowNum);
            }
            Cell c = r.getCell(colNum);
            if (c == null) {
                c = r.createCell(colNum);
            }
            c.setCellValue(data);

            FileOutputStream fos = new FileOutputStream(excel);
            excelBook.write(fos);

        } catch (IOException ie) {
            ie.printStackTrace();
        }
    }


    public String readExcelFile(String path, String sheetName, int rowNum, int colNum) throws IOException {
        log("Reading excel file");
        String data = "";
        try {
            //"D:\\Source_Code\\test_automation_script\\downloads\\TeamInviteTemplate.xlsx"
            File excel = new File(path);
            FileInputStream fis = new FileInputStream(excel);
            XSSFWorkbook excelBook = new XSSFWorkbook(fis);
            XSSFSheet sheet = excelBook.getSheet(sheetName);
            Row = sheet.getRow(rowNum);
            Cell = Row.getCell(colNum);
            data = Cell.getStringCellValue();
            log("Value: "+data);
        } catch (IOException ie) {
            ie.printStackTrace();
        }
        return data;
    }


    public void writeExcelFile(String path, String sheetName, int rowNum, int colNum, String data) throws IOException {
        log(
                "Writing excel file");
        try {
            //"D:\\ Source_Code\\ test_automation_script\\ downloads\\ TeamInviteTemplate.xlsx"
            File excel = new File(path);
            FileInputStream fis = new FileInputStream(excel);
            XSSFWorkbook excelBook = new XSSFWorkbook(fis);
            XSSFSheet sheet = excelBook.getSheet(sheetName);
            Row = sheet.getRow(rowNum);
            if (Row == null) {
                Row = sheet.createRow(rowNum);
            }
            Cell = Row.getCell(colNum);
            if (Cell == null) {
                Cell = Row.createCell(colNum);
            }
            Cell.setCellValue(data);
            FileOutputStream fos = new FileOutputStream(excel);
            excelBook.write(fos);
        } catch (IOException ie) {
            ie.printStackTrace();
        }
    }

    public void unzip(String zipFilePath, String destDir) throws IOException {

        this.pause(100);
        File destDirectory = new File(destDir);
        if (!destDirectory.exists()) {
            destDirectory.mkdir();
        }

        try (ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipFilePath))) {
            ZipEntry entry = zipInputStream.getNextEntry();

            while (entry != null) {
                String filePath = destDir + File.separator + entry.getName();
                if (!entry.isDirectory()) {
                    extractFile(zipInputStream, filePath);
                } else {
                    File dir = new File(filePath);
                    dir.mkdir();
                }

                zipInputStream.closeEntry();
                entry = zipInputStream.getNextEntry();
            }
        }
    }

    private void extractFile(ZipInputStream zipInputStream, String filePath) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = zipInputStream.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }

    public XSSFSheet getDataFromExcelSheetv2(String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream("Component_Testdata.xlsx");
        @SuppressWarnings("resource")
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        return sheet;
    }

    public XSSFSheet getDataFromExcelSheetv3(String sheetName, String subStr) throws IOException {
        Path currentRelativePath = Paths.get("");
        String translatedFilePath = currentRelativePath.toAbsolutePath().toString();
        translatedFilePath += "\\LanguageTransalationExcels\\";
        log(translatedFilePath);
        File folder = new File(translatedFilePath);
        File[] files = folder.listFiles();
        File selectedFile = new File("");
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().contains(subStr)) {
                selectedFile = files[i];
            }
        }


        FileInputStream fis = new FileInputStream(selectedFile);
        @SuppressWarnings("resource")
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        workbook.close();
        return sheet;
    }


    public XSSFSheet getDataFromExcelSheetv4(String sheetName, String subStr) throws IOException {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        zipFilePath += "\\downloads\\";
        File folder = new File(zipFilePath);
        File[] files = folder.listFiles();
        File selectedFile = new File("");
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().contains(subStr)) {
                selectedFile = files[i];
            }
        }


        FileInputStream fis = new FileInputStream(selectedFile);
        @SuppressWarnings("resource")
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        workbook.close();
        return sheet;
    }

    public void switchToIframe(WebElement webElement) {
        driver.switchTo().frame(webElement);
    }

    public void moveToElement(WebElement webElement) {
        Actions action = new Actions(driver);
        action.moveToElement(webElement).perform();
    }
    public void moveToElementAndClick(WebElement webElement) {
        Actions action = new Actions(driver);
        action.moveToElement(webElement).click().build().perform();
    }

    public void robotSendKeys(String textToWrite) {
        Robot robot;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        StringSelection stringForPuttingInClipboard = new StringSelection(textToWrite);
        clipboard.setContents(stringForPuttingInClipboard, null);


        robot.keyPress(KeyEvent.VK_RIGHT);
        robot.keyRelease(KeyEvent.VK_RIGHT);
        robot.keyPress(KeyEvent.VK_LEFT);
        robot.keyRelease(KeyEvent.VK_LEFT);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
    }

    public void robotDeleteText() {
        Robot robot;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        robot.keyPress(KeyEvent.VK_RIGHT);
        pause(1);
        robot.keyRelease(KeyEvent.VK_RIGHT);
        pause(2);
        robot.keyPress(KeyEvent.VK_LEFT);
        pause(1);
        robot.keyRelease(KeyEvent.VK_LEFT);
        pause(2);
        robot.keyPress(KeyEvent.VK_CONTROL);
        pause(3);
        robot.keyPress(KeyEvent.VK_A);
        pause(3);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        pause(2);
        robot.keyRelease(KeyEvent.VK_A);
        pause(2);
        robot.keyPress(KeyEvent.VK_BACK_SPACE);
        pause(2);
        robot.keyRelease(KeyEvent.VK_BACK_SPACE);
        pause(2);
    }

    public void robotHitEnter() {
        Robot robot;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    public void robotHitTab() {
        Robot robot;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        robot.keyPress(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_TAB);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public Set<String> getWindowHandles() {
        return driver.getWindowHandles();
    }

    public void waitUntilNumberOfWindowsToBe(int numberOfExpectedWindows) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.numberOfWindowsToBe(numberOfExpectedWindows));
    }

    public void deleteNamedCookie(String cookieName) {
        driver.manage().deleteCookieNamed(cookieName);
    }

    public void deleteAllCookies() {
        driver.manage().deleteAllCookies();
    }

    public static String getLastModifiedFileInLocation(String directoryFilePath) {
        File directory = new File(directoryFilePath);
        File[] files = directory.listFiles(File::isFile);
        long lastModifiedTime = Long.MIN_VALUE;
        File chosenFile = null;
        if (files != null) {
            for (File file : files) {
                if (file.lastModified() > lastModifiedTime) {
                    chosenFile = file;
                    lastModifiedTime = file.lastModified();
                }
            }
        }
        return chosenFile.getAbsolutePath();
    }

    // call it like    common.checkAndDeleteFileInFolderIfFileNameContains("./downloads", "fileName");
    public boolean checkAndDeleteFileInFolderIfFileNameContains(String folderPath, String fileNameSubstring) {
        boolean fileAbsent = false;
        File folder = new File(folderPath);
        if (!folder.isDirectory()) {
            log("Provided folder path does not exists.");
            fileAbsent = true;
            return fileAbsent;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            log("No files found in the " + folderPath + " folder.");
            fileAbsent = true;
            return fileAbsent;
        }

        for (File file : files) {
            if (file.isFile() && file.getName().contains(fileNameSubstring)) {
                boolean deleted = file.delete();
                if (deleted) {
                    log("Deleted file: " + file.getName());
                    fileAbsent = true;
                } else {
                    log("Could not delete file: " + file.getName());
                    fileAbsent = false;
                }
            }
        }
        return fileAbsent;
    }


    public WebElement waitUntilElementToBeClickable(WebElement element) {
        return getWait().ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitUntilElementToBeInvisible(WebElement element) {

        getWait().ignoring(StaleElementReferenceException.class).until(ExpectedConditions.invisibilityOf(element));
    }

    public String waitUntilTextToBecomeVisible(WebElement element, String text, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.textToBePresentInElementValue(element, text));
        return element.getAttribute("value");

    }

    public WebElement waitForElementToBeVisible(String locator, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
    }

    public WebElement waitForElementToBeClickable(String locator, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));
    }

    public void jumpToLastWindow(){
        pause(10);
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        log("Switching to last window number.");
    }

    public WebElement waitForElementToBeClickable(WebElement element, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitForElementTextToBe(WebElement element, String text, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public WebElement waitForElementToBeVisible(WebElement element, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static int getLastRowNumber(String filePath, int sheetNo) {
        FileInputStream fileInputStream = null;
        XSSFWorkbook workbook = null;

        try {
            fileInputStream = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fileInputStream);
            XSSFSheet sheet = workbook.getSheetAt(sheetNo);

            return sheet.getLastRowNum() + 1;

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return 0;
    }

    public WebElement waitForElementToBeVisible(List<WebElement> element, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOf(element.get(0)));
    }

    public List<WebElement> waitForElementsToBeVisible(List<WebElement> elements, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public static int getCsvRowCount(String filePath) {
        int rowCount = 0;
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(filePath));
            while (reader.readLine() != null) {
                rowCount++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return rowCount - 1;
    }

    public static List<String[]> getAllCsvData(String filePath) throws CsvException {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> rows = reader.readAll();
            rows.remove(0);
            return rows;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void closeWindow() {
        driver.close();
    }

    public String createTemporaryDownloadLoc() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM yyyy HHmmss");
        Date d = new Date();
        sdf.setTimeZone(TimeZone.getTimeZone("IST"));
        String temporaryFileDownloadLocationFolder = sdf.format(d) + " IST";
        Path currRelativePath = Paths.get("");
        String temporaryDirectoryPath = (currRelativePath.toAbsolutePath()) + "\\temporaryFolders\\" + temporaryFileDownloadLocationFolder + "\\";
        try {
            Files.createDirectories(Paths.get(temporaryDirectoryPath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return temporaryDirectoryPath;
    }

    public void waitForElementToBeInvisible(WebElement element, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForElementsToBeInvisible(List<WebElement> webElements, long timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.invisibilityOfAllElements(webElements));
    }

    public void waitTillInvisible(WebElement element, long timeout) {
        Duration implicitTimeoutOfDriver = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.invisibilityOf(element));
        driver.manage().timeouts().implicitlyWait(implicitTimeoutOfDriver);
    }

    public boolean checkIfElementPresentWithoutWait(WebElement element) {
        Duration implicitTimeoutOfDriver = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        try {
            element.isDisplayed();
            driver.manage().timeouts().implicitlyWait(implicitTimeoutOfDriver);
            return true;
        } catch (Exception e) {
            driver.manage().timeouts().implicitlyWait(implicitTimeoutOfDriver);
            return false;
        }
    }


    public boolean checkIfElementPresentWithWait(WebElement element, int timeout) {
        Duration implicitTimeoutOfDriver = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            driver.manage().timeouts().implicitlyWait(implicitTimeoutOfDriver);
            return true;
        } catch (Exception e) {
            driver.manage().timeouts().implicitlyWait(implicitTimeoutOfDriver);
            return false;
        }
    }


    public void clearAndPasteUsingAction(WebElement element, String textToWrite) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element)
                .click()
                .pause(1000)
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .pause(1000)
                .keyUp(Keys.CONTROL)
                .pause(1000)
                .sendKeys(Keys.DELETE)
                .pause(1000)
                .build()
                .perform();

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        String textToWriteAsJs = StringEscapeUtils.escapeJava(textToWrite);

        String script = "const text = \" " + textToWriteAsJs + "   \";\n" +
                "const dataTransfer = new DataTransfer();\n" +
                "dataTransfer.setData('text', text);\n" +
                "const event = new ClipboardEvent('paste', {\n" +
                "  clipboardData: dataTransfer,\n" +
                "  bubbles: true\n" +
                "});\n" +
                "document.activeElement.tagName;\n" +
                "document.activeElement.dispatchEvent(event)";
        jse.executeScript(script);
    }

    public void setCellDataWithcolumnName(String dataFile, String sheet, String result, int rowNum, String colName)
            throws IOException {
        try (FileInputStream excelFile = new FileInputStream(dataFile)) {
            ExcelWBook = new XSSFWorkbook(excelFile);
            ExcelWSheet = ExcelWBook.getSheet(sheet);
            Row = ExcelWSheet.getRow(rowNum);
            if (Row == null) {
                Row = ExcelWSheet.createRow(rowNum);
            }

            int colNum = -1;

            Row headerRow = ExcelWSheet.getRow(0);
            if (headerRow != null) {
                for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
                    Cell cell = headerRow.getCell(i);
                    if (cell != null && colName.equals(cell.toString())) {
                        colNum = i;
                    }
                }
            }
            Cell = Row.getCell(colNum);
            if (Cell == null) {
                Cell = Row.createCell(colNum);
                Cell.setCellValue(result);
            } else {
                Cell.setBlank();
                Cell.setCellValue(result);
            }
            /* Constant variables Test Data path and Test Data file name */
            FileOutputStream fileOut = new FileOutputStream(dataFile);
            ExcelWBook.write(fileOut);
            fileOut.flush();
            fileOut.close();
        }
    }

    public String read_excel_file_withColoumnName(String workBookName, String sheetName, int rowNum, String colName)
            throws IOException {
        String data = "";
        try (FileInputStream excelFile = new FileInputStream(workBookName)) {
            ExcelWBook = new XSSFWorkbook(excelFile);
            ExcelWSheet = ExcelWBook.getSheet(sheetName);

            int colNum = -1;
            Row headerRow = ExcelWSheet.getRow(0);
            if (headerRow != null) {
                for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
                    Cell cell = headerRow.getCell(i);
                    if (cell != null && colName.equals(cell.toString())) {
                        colNum = i;
                    }
                }
            }

            Row r = ExcelWSheet.getRow(rowNum);
            Cell cell = r.getCell(colNum);
            if (cell != null) {

                data = formatter.formatCellValue(cell);
            }

        } catch (IOException ie) {
            ie.printStackTrace();
        }
        return data;
    }

    public String generateBearerToken() throws Exception {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String token = (String) js.executeScript("return window.localStorage.getItem('JWT-TOKEN')");
        log("Get access token: " + token);
        return token;
    }

    public void dragAndDrop(WebElement dragElement, WebElement dropElement) {
        Actions actions = new Actions(driver);
        actions.clickAndHold(dragElement).pause(1000).moveToElement(dropElement).release(dropElement).build().perform();
        log("Drag and drop performed from " + dragElement.toString() + " to " + dropElement.toString());
    }
    public void dragNDropByMoveSlightly(WebElement sourceElement, WebElement targetElement){
        Actions actions = new Actions(driver);
        actions.clickAndHold(sourceElement)
                .moveToElement(targetElement)   // Hover over the target element first
                .pause(1000)                    // Optional: wait a bit to simulate holding
                .moveByOffset(20, 0)            // Move slightly if needed (adjust as necessary)
                .release()                       // Release the source element
                .perform();
        log("Drag source element from " + sourceElement.toString() + " to target element " + targetElement.toString());
    }

    public void keyPressUsingActionClass(Keys escape) {
        Actions actions =new Actions(driver);
        actions.sendKeys(escape).perform();

    }

    public String generateRandomCharsWithSpecialChars(int length) {
        // Define the character set to include alphabetic and special characters
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*-_=.?";
        return RandomStringUtils.random(length, chars);
    }
    
    public String getUniqueNumber_HHmmssddMMyyyy() throws Exception{
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmssddMMyyyy");
        String formattedTimestamp = now.format(formatter);
        return "Automated-" + formattedTimestamp;
	}

    public void addAttachment(WebElement ele, String pathOfTheFile)
    {
        Path currentpath=Paths.get("");
        String absolutePath = currentpath.toAbsolutePath().toString() + pathOfTheFile;
        ele.sendKeys(absolutePath);
    }

    /**
     * Upload file using robot
     */
    public  void uploadFileUsingRobot(String file) throws AWTException {
        String path_win = System.getProperty("user.dir") + file;
        StringSelection filePath = new StringSelection(path_win);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath,filePath);
        Robot r = new Robot();
        pause(2);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        pause(20);
    }
    
    /**
     * Sliders
     */ 
    public void dragAndDropWithCoordinates(WebElement sourceElem, int xOffset, int yOffset) {
		Actions action = new Actions(driver);

		try {
			// Move the slider
			action.dragAndDropBy(sourceElem, xOffset, yOffset).perform();
			action.release().perform();
		} catch (Exception e) {
			action.release().perform();
		}
	}

    public void scrollToElementHorizontally(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', inline: 'center'});", element);
        Thread.sleep(500);
    }
}
