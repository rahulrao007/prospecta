package Utils.ResourcesForExcelConnect;

public class UDRExcelConnect {

	public static String getScriptForSequentialFlow(){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Material Creation Form INI\", \"ObjectNumber\")\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Plant Data\", \"ObjectNumber\")\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"HERS Material Grid\", \"ObjectNumber\")\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Storage Data\", \"ObjectNumber\")\n" +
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
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"ERSA\", \"Material Creation Form INI\", \"Material Type * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"M\", \"Material Creation Form INI\", \"Industry Sector * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'BRG--BALL\", \"Material Creation Form INI\", \"CLASS *\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"31171504\", \"Material Creation Form INI\", \"Material Group\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"EA\", \"Material Creation Form INI\", \"Base Unit of Measure\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"G\", \"Material Creation Form INI\", \"Unit of Weight * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"1\", \"Material Creation Form INI\", \"Volume unit * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"CR-93101\", \"Material Creation Form INI\", \"Manufacturer Part Number\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"CREMICA\", \"Material Creation Form INI\", \"Manufacturer\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"EA\", \"Material Creation Form INI\", \"Order Unit\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"170.000\", \"Material Creation Form INI\", \"Gross Weight\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"17\", \"Material Creation Form INI\", \"Net Weight\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"BRG,BALL,100MM\", \"Material Creation Form INI\", \"Material Description\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"27\", \"Plant Data\", \"Reorder Point\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"20\", \"Plant Data\", \"Maximum Stock Level\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"F\", \"Plant Data\", \"Procurement Type\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"20\", \"Plant Data\", \"Planned Delivery Time\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"CR2931\", \"HERS Material Grid\", \"Manufacturer Part Number (Hers)\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"R###\", \"HERS Material Grid\", \"Manufacturer\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'0001\", \"Storage Data\", \"Plant\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"11\", \"Storage Data\", \"Storage Bin * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\")\n" +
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
    
    public static String getScriptForVerifyingValuesFilledByInitiator()
    {
        return "function main(workbook:ExcelScript.Workbook){\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Gross Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Net Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Unit of Weight * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Order Unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Manufacturer\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Material Type * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Volume unit * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Planned Delivery Time\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Reorder Point\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Location\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Bin * \") \n" +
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
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\n" +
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
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Gross Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Net Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Unit of Weight * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Order Unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Manufacturer\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Material Type * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Volume unit * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"Quality View\")\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form APP\",\"General Item Cat. Group\")\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Planned Delivery Time\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Reorder Point\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Location\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Bin * \") \n" +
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
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\n" +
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
    
    public static String getBundleIdAfterSubmissionByIni()
    {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Creation Form INI\", \"ControlData\")\n" +
                "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Creation Form INI\", \"ObjectNumber\")\n" +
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
    
    public static String getAllGeneratedRecordNumbers() {

        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  getRecords(workbook, \"Material Creation Form INI\", \"ObjectNumber\")\n" +
                "\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "function getRecords(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInDifferentSheet: String){\n" +
                "\n" +
                "  let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "  let selectedSheet = output_sheet\n" +
                "\n" +
                "  for(let i = 1; i <= 10; i++){\n" +
                "     let columnA = selectedSheet.getRange(\"C\" + (i+3));\n" +
                "     console.log(\"ObjectNumber\" + \" : \" + columnA.getValues())\n" +
                "}\n" +
                "\n" +
                "}";
    
    }
    
    public static String getScriptForVerifyingValuesFilledByReviewerAfterRejection()
    {
        return "function main(workbook:ExcelScript.Workbook){\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Base Unit of Measure\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Gross Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Net Weight\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Unit of Weight * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Manufacturer Part Number\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Order Unit\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Manufacturer\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Material Group\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Material Type * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Industry Sector\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Volume unit * \") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"Quality View\")\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Material Creation Form REV\",\"General Item Cat. Group * \")\n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Planned Delivery Time\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Reorder Point\")  \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Plant\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Location\") \n" +
                "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Bin * \") \n" +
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
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\n" +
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

	
}
