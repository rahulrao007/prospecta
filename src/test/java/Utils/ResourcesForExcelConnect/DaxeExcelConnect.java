package Utils.ResourcesForExcelConnect;

public class DaxeExcelConnect {
	
	public static String getScriptForDaxeValidationExcelFlow(){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Copy OfMaterialCreationFormINI\", \"ObjectNumber\")\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Plant Data\", \"ObjectNumber\")\n" +
                "\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "function fillValuesAcrossWorksheets(workbook: ExcelScript.Workbook, valueToBePuttedOn: String, targetSheetName: String, targetColoumnInDifferentSheet: String){\n" +
                "\n" +
                "  let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "  let selectedSheet = output_sheet\n" +
                "\n" +
                "  for(let i = 1; i <= 10; i++){\n" +
                "     let columnA = selectedSheet.getRange(\"C\" + (i+3));\n" +
                "     columnA.setValues((valueToBePuttedOn) + (i))\n" +
                "}\n" +
                "\n" +
                "}";
    }
	
	public static String setScriptForSettingWrongValuesInOnlineExcel(){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  // fillValuesAcrossWorksheets(workbook, \"MATE\");\n" +
                "\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"ERSA\", \"Copy OfMaterialCreationFormINI\", \"Material Type\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"M\", \"Copy OfMaterialCreationFormINI\", \"Industry Sector\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'BRG--BALL\", \"Copy OfMaterialCreationFormINI\", \"CLASS *\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"31171504\", \"Copy OfMaterialCreationFormINI\", \"Material Group\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"G\", \"Copy OfMaterialCreationFormINI\", \"Unit of Weight\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"L\", \"Copy OfMaterialCreationFormINI\", \"Volume unit\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"Manufact12\", \"Copy OfMaterialCreationFormINI\", \"Manufacturer Part Number\")\n" +
                "\n" +
                "\n" +
                "}\n" +
                "\n" +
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
                "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 13)).setValue(valueToBePutOn);\n" +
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
	
	public static String getBundleIdAfterSubmissionByIni()
    {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Copy OfMaterialCreationFormINI\", \"ControlData\")\n" +
                "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Copy OfMaterialCreationFormINI\", \"ObjectNumber\")\n" +
                "\n" +
                "    console.log(controlData + \"ObjectNumber:\" + objectNumberOfLastCell)\n" +
                "\n" +
                "}\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: false\n" +
                "    })\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n" +
                "\n" +
                "\n" +
                "    return valueInNextRowOfTargetColoumnNam;\n" +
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
	
	public static String getScriptForVerifyingValuesFilledByInitiator()
    {
        return "function main(workbook:ExcelScript.Workbook){\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Division\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Unit of Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Type\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Volume unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"MRP Type\") \n" +
                "}\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: false\n" +
                "    })\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n" +
                "    console.log(targetSheetName+\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n" +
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
	
	
	public static String getScriptForVerifyingValuesFilledByReviewer()
    {
        return "function main(workbook:ExcelScript.Workbook){\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Unit of Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Type\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Volume unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Language\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Additional \")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Description\") \n" +
                "}\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: false\n" +
                "    })\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n" +
                "    console.log(targetSheetName+\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n" +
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
	
	public static String getScriptForVerifyingValuesFilledByReviewerAfterRejection()
    {
        return "function main(workbook:ExcelScript.Workbook){\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Unit of Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Material Type\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Volume unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Copy OfMaterialCreationFormINI\",\"Lab/Office\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Language\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Additional \")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Basic Data Text\",\"Description\") \n" +
                "}\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: false\n" +
                "    })\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n" +
                "    console.log(targetSheetName+\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n" +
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
	
	
	public static String putGeneratedRecordNumber(String sourceSheet, String sourceColumn, String targetSheet, String targetColumn) {
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "\r\n"
				+ "    putGeneratedRecordNumberInDifferentSheet(workbook, \""+sourceSheet+"\", \""+sourceColumn+"\", \""+targetSheet+"\", \""+targetColumn+"\");\r\n"
				+ "\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "\r\n"
				+ "function putGeneratedRecordNumberInDifferentSheet(workbook: ExcelScript.Workbook, sourceSheet: String, sourceColumn: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet\r\n"
				+ "    let dummySheet = workbook.getWorksheet(sourceSheet)\r\n"
				+ "\r\n"
				+ "    for (let i = 1; i <= 100; i++) {\r\n"
				+ "        let columnC = dummySheet.getRange(\"C\" + (i + 3));\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n"
				+ "        columnA.setValues(columnC.getValues());\r\n"
				+ "    }\r\n"
				+ "}";
	}
	
	public static String getValuesFromColumns(String sheetName, String columnName){
        return "function main(workbook: ExcelScript.Workbook){\n" +
                "\n" +
                "  getValueFromADifferentSheetAndTargetedColumn(workbook, \""+sheetName+"\", \""+columnName+"\")\n" +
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
                "   let valueInNextRowOfTargetColumn = output_sheet.getRange(columnCharacter + (currentRowIndex + 4)).getValue();\n" +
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
               "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 13)).setValue(valueToBePutOn);\n" +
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
