package Utils.ResourcesForExcelConnect;

public class MultilingualDescriptionRule {
	
	public static String getScriptForClassTypeExcel(){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  fillValuesAcrossWorksheets(workbook, \"MATE\", \"Material Initiator for class\", \"ObjectNumber\")\n" +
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
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"ERSA\", \"Material Initiator for class\", \"Material Type * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"C\", \"Material Initiator for class\", \"Industry Sector\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'abrsv_ball\", \"Material Initiator for class\", \"CLASS *\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"EA\", \"Material Initiator for class\", \"Base Unit of Measure\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"32\", \"Material Initiator for class\", \"Price * \")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"'MM00043564\", \"Material Initiator for class\", \"Material Number Reference\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \"1234\", \"Material Initiator for class\", \"Manufacturer Part Number\")\n" +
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
                "                 matchCase: true\n" +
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
        return "function main(workbook: ExcelScript.Workbook) {\r\n"
        		+ "    \r\n"
        		+ "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ControlData\")\r\n"
        		+ "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ObjectNumber\")\r\n"
        		+ "        \r\n"
        		+ "            console.log(controlData + \"ObjectNumber:\" + objectNumberOfLastCell)\r\n"
        		+ "        \r\n"
        		+ "        }\r\n"
        		+ "        \r\n"
        		+ "        function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\r\n"
        		+ "            let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
        		+ "            let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\r\n"
        		+ "                completeMatch: true,\r\n"
        		+ "                matchCase: false\r\n"
        		+ "            })\r\n"
        		+ "            let requiredColoumnIndex = row.getColumnIndex()\r\n"
        		+ "            let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
        		+ "            let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
        		+ "            let currentRowIndex = row.getRowIndex()\r\n"
        		+ "            let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\r\n"
        		+ "        \r\n"
        		+ "        \r\n"
        		+ "            return valueInNextRowOfTargetColoumnNam;\r\n"
        		+ "        }\r\n"
        		+ "        \r\n"
        		+ "        function numberToAlphabet(number: number) {\r\n"
        		+ "            let result = \"\";\r\n"
        		+ "            while (number > 0) {\r\n"
        		+ "                let remainder = (number - 1) % 26;\r\n"
        		+ "                result = String.fromCharCode(65 + remainder) + result;\r\n"
        		+ "                number = Math.floor((number - 1) / 26);\r\n"
        		+ "            }\r\n"
        		+ "            return result;\r\n"
        		+ "        }";
    }
	
	public static String getScriptForVerifyingValuesFilledByInitiator() {
		
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Base Unit of Measure\")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"CLASS *\")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Price * \")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Manufacturer Part Number\")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Number Reference\")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Type * \")\r\n"
				+ "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Industry Sector\")\r\n"
				+ "}\r\n"
				+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\r\n"
				+ "        completeMatch: true,\r\n"
				+ "        matchCase: true\r\n"
				+ "    })\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n"
				+ "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\r\n"
				+ "    console.log(targetSheetName +\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\r\n"
				+ "                }\r\n"
				+ "\r\n"
				+ "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n"
				+ "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n"
				+ "    }\r\n"
				+ "    return result;\r\n"
				+ "}";
		
	}


}
