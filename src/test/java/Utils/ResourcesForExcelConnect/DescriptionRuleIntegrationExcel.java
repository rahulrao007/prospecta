package Utils.ResourcesForExcelConnect;

public class DescriptionRuleIntegrationExcel {
	
	public static String getScriptForDescriptionRuleIntegrationExcel()
    {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"MATE\", \"Material Initiator for class\", \"ObjectNumber\")\n" +
                "}\n" +
                "\n" +
                "\n" +
                "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\n" +
                "\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let selectedSheet = output_sheet;\n" +
                "    \n" +
                "    for (let i = 1; i <= 3; i++) {\n" +
                "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\n" +
                "\n" +
                "        columnA.setValues((valueToBePuttedOns) + (i));\n" +
                "\n" +
                "    }\n" +
                "\n" +
                "    }\n" +
                "\n" +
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
	
	public static String setScriptForSettingMandatoryValuesInOnlineExcel()
    {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "    //  fillValuesAcrossWorksheets(workbook, \"MATE\");\n" +
                "\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"ERSA\", \"Material Initiator for class\", \"Material Type * \")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'Abrasive _Cat\", \"Material Initiator for class\", \"CLASS *\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"C\", \"Material Initiator for class\", \"Industry Sector\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"31171504\", \"Material Initiator for class\", \"Material Group\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'EA\", \"Material Initiator for class\", \"Base Unit of Measure\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"39\", \"Material Initiator for class\", \"Price * \")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'G\", \"Material Initiator for class\", \"Unit of Weight\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'09\", \"Material Initiator for class\", \"Volume unit\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"89\", \"Material Initiator for class\", \"Manufacturer Part Number\")\n" +
                "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'MM00040432\", \"Material Initiator for class\", \"Material Number Reference\")\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "\n" +
                "function fillValuesAcrossWorksheets(workbook: ExcelScript.Workbook, valueToBePuttedOns: String) {\n" +
                "    ExcelScript.run(() => {\n" +
                "        workbook.getWorksheets().forEach((worksheet) => {\n" +
                "            // Fill values under column A\n" +
                "\n" +
                "\n" +
                "            for (let i = 1; i <= 3; i++) {\n" +
                "                let columnA = worksheet.getRange(\"C\" + (i + 3));\n" +
                "\n" +
                "                columnA.setValues((valueToBePuttedOns) + (i));\n" +
                "\n" +
                "            }\n" +
                "        });\n" +
                "    });\n" +
                "}\n" +
                "\n" +
                "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let selectedSheet = output_sheet;\n" +
                "\n" +
                "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: true\n" +
                "    })\n" +
                "\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "\n" +
                "\n" +
                "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 6)).setValue(valueToBePuttedOns);\n" +
                "\n" +
                "\n" +
                "}\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "function numberToAlphabet(number: number) {\n" +
                "    let result = \"\";\n" +
                "    while (number > 0) {\n" +
                "        let remainder = (number - 1) % 26;\n" +
                "        result = String.fromCharCode(65 + remainder) + result;\n" +
                "        number = Math.floor((number - 1) / 26);\n" +
                "    }\n" +
                "    return result;\n" +
                "}\n";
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
               "   selectedSheet.getRange((columnCharacter + (currentRowIndex + 2)) + \":\" + (columnCharacter + 103)).setValue(valueToBePutOn);\n" +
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
                "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ControlData\")\n" +
                "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ObjectNumber\")\n" +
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
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 6))).getValue();\n" +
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
        		"    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Type * \")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"CLASS *\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Industry Sector\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Group\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Base Unit of Measure\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Price * \")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Unit of Weight\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Volume unit\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Manufacturer Part Number\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Number Reference\")\n" +
                "  	 getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \" Short Description\")\n" +
                "}\n" +
                "\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "        completeMatch: true,\n" +
                "        matchCase: true\n" +
                "    })\n" +
                "    let requiredColoumnIndex = row.getColumnIndex()\n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
                "    let currentRowIndex = row.getRowIndex()\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\n" +
                "    console.log(targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n" +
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
