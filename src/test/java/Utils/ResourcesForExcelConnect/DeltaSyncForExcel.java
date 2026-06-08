package Utils.ResourcesForExcelConnect;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.ResourcesForExcelConnect.UDRExcelConnect;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class DeltaSyncForExcel  extends Locators {
	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	Properties prop = new Properties();
	CreationOfParentWithChild creationOfParentWithChild;

	/**
	 * Verifying Login Page Driver
	 *
	 * @param driver
	 * @throws FileNotFoundException
	 */
	public DeltaSyncForExcel(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
	}
	
	public static String getValuesFromColumnsInitialCutover(){
        return "function main(workbook: ExcelScript.Workbook){\n" +
                "\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Copy Of Integration Form\", \"Industry Sector\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Copy Of Integration Form\", \"Material Group\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Copy Of Integration Form\", \"Unit of Weight\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Copy Of Integration Form\", \"Material Type\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Copy Of Integration Form\", \"Base Unit of Measure\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Plant Data\", \"MRP Type\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Plant Data\", \"Availibility Check\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Plant Data\", \"Loading Group\")\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Plant Data\", \"ABC Indicator\")\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColumn: String){\n" +
                "   let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "   let row = output_sheet.getUsedRange().find(targetColumn, {\n" +
                "            completeMatch: true,\n" +
                "            matchCase: false\n" +
                "   })\n" +
                "   let requiredColumnIndex = row.getColumnIndex()\n" +
                "   let columnNumberIs = requiredColumnIndex + 1\n" +
                "   let columnCharacter = numberToAlphabet(columnNumberIs);\n" +
                "   let currentRowIndex = row.getRowIndex()\n" +
                "   let valueInNextRowOfTargetColumn = output_sheet.getRange(columnCharacter + (currentRowIndex + 2)).getValue();\n" +
                "   console.log(targetColumn + \" : \" + valueInNextRowOfTargetColumn);\n" +
                "}\n" +
                "\n" +
                "function numberToAlphabet(number: number) {\n" +
                "    let result = \"\";\n" +
                "    while (number > 0) {\n" +
                "        let remainder = (number - 1) % 26;\n" +
                "        result = String.fromCharCode(65 + remainder) + result;\n" +
                "        number = Math.floor((number - 1) / 26);\n" +
                "    }\n" +
                "    return result;\n" +
                "}";
    }
	
	public static String setRightValuesIntoColumnsGrid(String valueOne, String valueTwo) {
    	return "function main(workbook: ExcelScript.Workbook){\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueOne+"\", \"Language Grid\", \"Language\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueTwo+"\", \"Language Grid\", \"Material Description\")\n" + 
    		   "}\n" + 
               "\n" +
               "function fillValuesInDifferentWorksheetInParticularColumn(workbook: ExcelScript.Workbook, valueToBePutOn: String, targetSheetName: String, targetColumnInDifferentSheet: String) {\n" +
               "   let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
               "   let selectedSheet = output_sheet;\n" +
               "\n" +
               "   let row = selectedSheet.getUsedRange().find(targetColumnInDifferentSheet, {\n" +
               "                 completeMatch: true, \n" +
               "                 matchCase: false\n" +
               "            });\n" +
               "\n" +
               "   let requiredColumnIndex = row.getColumnIndex()\n" +
               "   let columnNumberIs = requiredColumnIndex + 1\n" +
               "   let columnCharacter = numberToAlphabet(columnNumberIs);\n" +
               "   let currentRowIndex = row.getRowIndex()\n" +
               "\n" +
               "\n" +
               "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 4)).setValue(valueToBePutOn);\n" +
               "\n" +
               "\n" +
               "}\n" +
               "\n" +
               "\n" +
               "\n" +
               "function numberToAlphabet(number: Number){\n" +
               "    let result = \"\";\n" +
               "    while(number > 0){\n" +
               "        let remainder = (number - 1) % 26;\n" +
               "        result = String.fromCharCode(65 + remainder) + result;\n" +
               "        number = Math.floor((number - 1) / 26);\n" +
               "    }\n" +
               "    return result;\n" +
               "}\n";
    }

	public static String setRightValuesIntoColumnsInitialCutover(String valueOne, String valueTwo, String valueThree, String valueFour, String valueFive, String valueSix,String valueSeven, String valueEight,String valueNine, String valueTen ) {
    	return "function main(workbook: ExcelScript.Workbook){\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueOne+"\", \"Copy Of Integration Form\", \"Industry Sector\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueTwo+"\", \"Copy Of Integration Form\", \"Material Group\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueThree+"\", \"Copy Of Integration Form\", \"Unit of Weight\")\n" +
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueFour+"\", \"Copy Of Integration Form\", \"Material Type\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueFive+"\", \"Copy Of Integration Form\", \"Base Unit of Measure\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueSix+"\", \"Copy Of Integration Form\", \"CLASS *\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueSeven+"\", \"Plant Data\", \"MRP Type\")\n" +
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueEight+"\", \"Plant Data\", \"Availibility Check\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueNine+"\", \"Plant Data\", \"Loading Group\")\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueTen+"\", \"Plant Data\", \"ABC Indicator\")\n" + 
    		   "}\n" + 
               "\n" +
               "function fillValuesInDifferentWorksheetInParticularColumn(workbook: ExcelScript.Workbook, valueToBePutOn: String, targetSheetName: String, targetColumnInDifferentSheet: String) {\n" +
               "   let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
               "   let selectedSheet = output_sheet;\n" +
               "\n" +
               "   let row = selectedSheet.getUsedRange().find(targetColumnInDifferentSheet, {\n" +
               "                 completeMatch: true, \n" +
               "                 matchCase: false\n" +
               "            });\n" +
               "\n" +
               "   let requiredColumnIndex = row.getColumnIndex()\n" +
               "   let columnNumberIs = requiredColumnIndex + 1\n" +
               "   let columnCharacter = numberToAlphabet(columnNumberIs);\n" +
               "   let currentRowIndex = row.getRowIndex()\n" +
               "\n" +
               "\n" +
               "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 4)).setValue(valueToBePutOn);\n" +
               "\n" +
               "\n" +
               "}\n" +
               "\n" +
               "\n" +
               "\n" +
               "function numberToAlphabet(number: Number){\n" +
               "    let result = \"\";\n" +
               "    while(number > 0){\n" +
               "        let remainder = (number - 1) % 26;\n" +
               "        result = String.fromCharCode(65 + remainder) + result;\n" +
               "        number = Math.floor((number - 1) / 26);\n" +
               "    }\n" +
               "    return result;\n" +
               "}\n";
    }

	public static String getValuesFromColumnsDeltaSyncPlant(){
        return "function main(workbook: ExcelScript.Workbook){\n" +
                "\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \"Plant Data\", \"Plant\")\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColumn: String){\n" +
                "   let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "   let row = output_sheet.getUsedRange().find(targetColumn, {\n" +
                "            completeMatch: true,\n" +
                "            matchCase: false\n" +
                "   })\n" +
                "   let requiredColumnIndex = row.getColumnIndex()\n" +
                "   let columnNumberIs = requiredColumnIndex + 1\n" +
                "   let columnCharacter = numberToAlphabet(columnNumberIs);\n" +
                "   let currentRowIndex = row.getRowIndex()\n" +
                "   let valueInNextRowOfTargetColumn = output_sheet.getRange(columnCharacter + (currentRowIndex + 3)).getValue();\n" +
                "   console.log(targetColumn + \" : \" + valueInNextRowOfTargetColumn);\n" +
                "}\n" +
                "\n" +
                "function numberToAlphabet(number: number) {\n" +
                "    let result = \"\";\n" +
                "    while (number > 0) {\n" +
                "        let remainder = (number - 1) % 26;\n" +
                "        result = String.fromCharCode(65 + remainder) + result;\n" +
                "        number = Math.floor((number - 1) / 26);\n" +
                "    }\n" +
                "    return result;\n" +
                "}";

    }

	public static String setRightValuesIntoColumns(String sheetName, String columnName, String valueToBeEntered) {
    	return "function main(workbook: ExcelScript.Workbook){\n" + 
               "   fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueToBeEntered+"\", \""+sheetName+"\", \""+columnName+"\")\n" + 
    		   "}\n" + 
               "\n" +
               "function fillValuesInDifferentWorksheetInParticularColumn(workbook: ExcelScript.Workbook, valueToBePutOn: String, targetSheetName: String, targetColumnInDifferentSheet: String) {\n" +
               "   let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
               "   let selectedSheet = output_sheet;\n" +
               "\n" +
               "   let row = selectedSheet.getUsedRange().find(targetColumnInDifferentSheet, {\n" +
               "                 completeMatch: true, \n" +
               "                 matchCase: false\n" +
               "            });\n" +
               "\n" +
               "   let requiredColumnIndex = row.getColumnIndex()\n" +
               "   let columnNumberIs = requiredColumnIndex + 1\n" +
               "   let columnCharacter = numberToAlphabet(columnNumberIs);\n" +
               "   let currentRowIndex = row.getRowIndex()\n" +
               "\n" +
               "\n" +
               "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 4)).setValue(valueToBePutOn);\n" +
               "\n" +
               "\n" +
               "}\n" +
               "\n" +
               "\n" +
               "\n" +
               "function numberToAlphabet(number: Number){\n" +
               "    let result = \"\";\n" +
               "    while(number > 0){\n" +
               "        let remainder = (number - 1) % 26;\n" +
               "        result = String.fromCharCode(65 + remainder) + result;\n" +
               "        number = Math.floor((number - 1) / 26);\n" +
               "    }\n" +
               "    return result;\n" +
               "}\n";
    }

}
