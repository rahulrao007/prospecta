package Utils.ResourcesForExcelConnect;

public class ClassTypeExcelFlow {

	public static String getScriptForAttributeAtNextUser(String recordNumber) { 
		return "function main(workbook: ExcelScript.Workbook) {\n" +
				"    let searchText = \""+recordNumber+"\"; // Replace with the text you want to search for\n" +
				"    let numCells = 4; // Number of next cells to retrieve\n" +
				"    let nextValues = getNextCellValuesBasedOnText(searchText, numCells, workbook);\n" +
				"    console.log(\"Next cell values:\", nextValues);\n" +
				"}\n" +
				"\n" +
				"function getNextCellValuesBasedOnText(searchText: string, numCells: number, workbook: ExcelScript.Workbook) {\n" +
				"    if (!workbook) {\n" +
				"        console.log(\"No active workbook found.\");\n" +
				"        return [];\n" +
				"    }\n" +
				"\n" +
				"    let activeWorksheet: ExcelScript.Worksheet = workbook.getActiveWorksheet();\n" +
				"    let usedRange: ExcelScript.Range = activeWorksheet.getUsedRange();\n" +
				"    let numRows: number = usedRange.getRowCount();\n" +
				"    let numCols: number = usedRange.getColumnCount();\n" +
				"\n" +
				"    let nextCellValues: string[] = [];\n" +
				"    for (let i = 0; i < numRows; i++) {\n" +
				"        for (let j = 0; j < numCols; j++) {\n" +
				"            let cell: ExcelScript.Range = usedRange.getCell(i, j);\n" +
				"            if (cell.getValue() === searchText) {\n" +
				"                for (let k = 1; k <= numCells; k++) {\n" +
				"                    if (j + k < numCols) { // Check if next cell is within range\n" +
				"                        let nextCellValue = usedRange.getCell(i, j + k).getValue();\n" +
				"                        nextCellValues.push(String(nextCellValue)); // Convert to string before pushing\n" +
				"                    }\n" +
				"                }\n" +
				"                break; // Exit the loop after finding the first occurrence\n" +
				"            }\n" +
				"        }\n" +
				"    }\n" +
				"\n" +
				"    return nextCellValues;\n" +
				"}\n";
	}

	public static String getScriptForClassTypeExelFlowInitiater_1_632() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n"
				+ "  fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook, \"MATE\", \"Material Initiator for class\", \"ObjectNumber\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'abrsv_ball\", \"Material Initiator for class\", \"CLASS *\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ERSA\", \"Material Initiator for class\", \"Material Type * \")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"32\", \"Material Initiator for class\", \"Price * \")\r\n"
				+ "\r\n" + "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";

	}

	public static String getScriptForClassTypeExelFlowInInitiator_1_610() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'qwerty;BRG\", \"Material Initiator for class\", \"Material Class\")\r\n"
				+ "\r\n" + "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 4));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";

	}

	public static String switchToMaterialclassSheet() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "  moveFocusOnCell(workbook, \"Material Class\", \"CLASS *\", 4)\r\n" + " \r\n" + "}\r\n" + " \r\n"
				+ "function moveFocusOnCell(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String, targetRow: number) {\r\n"
				+ "  let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\r\n"
				+ "    completeMatch: true,\r\n" + "    matchCase: false\r\n" + "  })\r\n"
				+ "  let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "  let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "  let currentRowIndex = row.getRowIndex()\r\n"
				+ "  let targetCell = output_sheet.getRange(ColoumnCharecter + ((targetRow)));\r\n"
				+ "targetCell.select();\r\n" + "console.log(\"Text at target cell is : \" + targetCell.getValue());\r\n"
				+ "}\r\n" + " \r\n" + "function numberToAlphabet(number: number) {\r\n" + "  let result = \"\";\r\n"
				+ "  while (number > 0) {\r\n" + "    let remainder = (number - 1) % 26;\r\n"
				+ "    result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "    number = Math.floor((number - 1) / 26);\r\n" + "  }\r\n" + "  return result;\r\n" + "}";
	}

	public static String switchToMaterialClassCell(int cellNum) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "  moveFocusOnCell(workbook, \"Material Initiator for class\", \"Material Class\", \"" + cellNum
				+ "\")\r\n" + " \r\n" + "}\r\n" + " \r\n"
				+ "function moveFocusOnCell(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String, targetRow: number) {\r\n"
				+ "  let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\r\n"
				+ "    completeMatch: true,\r\n" + "    matchCase: false\r\n" + "  })\r\n"
				+ "  let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "  let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "  let currentRowIndex = row.getRowIndex()\r\n"
				+ "  let targetCell = output_sheet.getRange(ColoumnCharecter + ((targetRow)));\r\n"
				+ "targetCell.select();\r\n" + "console.log(\"Text at target cell is : \" + targetCell.getValue());\r\n"
				+ "}\r\n" + " \r\n" + "function numberToAlphabet(number: number) {\r\n" + "  let result = \"\";\r\n"
				+ "  while (number > 0) {\r\n" + "    let remainder = (number - 1) % 26;\r\n"
				+ "    result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "    number = Math.floor((number - 1) / 26);\r\n" + "  }\r\n" + "  return result;\r\n" + "}";
	}

	public static String fillValuesInCharacteristics(String qwert, String num, String text, String width, String type,
			String dia) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F4:F9\").setValues([[\"" + qwert + "\"], [\"" + num + "\"], [\"" + text
				+ "\"], [\"" + width + "\"], [\"" + type + "\"], [\"" + dia + "\"]]);\r\n" + "	let r = 10;\r\n"
				+ "	let R = \"F\" + r;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n" + "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F4:F9\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 6;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String getBundleIdAfterSubmissionByIni() {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\n" +
				"\n" +
				"    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"ControlData\");\n" +
				"    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"ObjectNumber\");\n" +
				"\n" +
				"    console.log(controlData + \" ObjectNumber: \" + objectNumberOfLastCell);\n" +
				"}\n" +
				"\n" +
				"function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: string, targetColoumnInTargetSheet: string) {\n" +
				"    let output_sheet = workbook.getWorksheet(targetSheetName);\n" +
				"\n" +
				"    if (!output_sheet) {\n" +
				"        console.log(\"Worksheet with name '\" + targetSheetName + \"' not found in the workbook.\");\n" +
				"        return undefined;\n" +
				"    }\n" +
				"\n" +
				"    let usedRange = output_sheet.getUsedRange();\n" +
				"\n" +
				"    if (!usedRange) {\n" +
				"        console.log(\"Used range is undefined in worksheet '\" + targetSheetName + \"'.\");\n" +
				"        return undefined;\n" +
				"    }\n" +
				"\n" +
				"    let row = usedRange.find(targetColoumnInTargetSheet, {\n" +
				"        completeMatch: true,\n" +
				"        matchCase: false\n" +
				"    });\n" +
				"\n" +
				"    if (!row) {\n" +
				"        console.log(\"Column '\" + targetColoumnInTargetSheet + \"' not found in worksheet '\" + targetSheetName + \"'.\");\n" +
				"        return undefined;\n" +
				"    }\n" +
				"\n" +
				"    let requiredColoumnIndex = row.getColumnIndex();\n" +
				"    let coloumnNumberIs = requiredColoumnIndex + 1;\n" +
				"    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
				"    let currentRowIndex = row.getRowIndex();\n" +
				"    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + (currentRowIndex + 5)).getValue();\n" +
				"\n" +
				"    return valueInNextRowOfTargetColoumnNam;\n" +
				"}\n" +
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

	public static String getScriptForClassTypeExelFlowInNextUser_632_610() {

		return "function main(workbook: ExcelScript.Workbook) {\n" + "    \n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'abrsv_ball\", \"Material Initiator for class\", \"CLASS *\")\n"

				+ "\n" + "\n" + "}\n" + "\n" + "\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\n"
				+ "\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "    let selectedSheet = output_sheet;\n" + "    \n" + "    for (let i = 1; i <= 7; i++) {\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\n" + "\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\n" + "\n" + "    }\n" + "\n" + "    }\n"
				+ "\n" + " \n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "    let selectedSheet = output_sheet;\n" + "\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\n"
				+ "        completeMatch: true,\n" + "        matchCase: true\n" + "    })\n" + "\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\n"
				+ "\n" + "\n" + "}\n" + "\n" + "\n" + "function numberToAlphabet(number: number) {\n"
				+ "    let result = \"\";\n" + "    while (number > 0) {\n"
				+ "        let remainder = (number - 1) % 26;\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\n"
				+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
	}

	public static String getScriptForVerifyingValuesFilledByInitiator_632_610() {

		return "function main(workbook: ExcelScript.Workbook) {\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Type * \")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Price * \")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Class\")\n"
				+ "\n" + "}\n" + "\n"
				+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
				+ "  let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
				+ "    completeMatch: true,\n" + "    matchCase: false\n" + "  })\n"
				+ "  let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "  let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "  let currentRowIndex = row.getRowIndex()\n"
				+ "  let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n"
				+ "  console.log(targetColoumnInTargetSheet + \" : \" + valueInNextRowOfTargetColoumnNam);\n" + "}\n"
				+ "\n" + "function numberToAlphabet(number: number) {\n" + "  let result = \"\";\n"
				+ "  while (number > 0) {\n" + "    let remainder = (number - 1) % 26;\n"
				+ "    result = String.fromCharCode(65 + remainder) + result;\n"
				+ "    number = Math.floor((number - 1) / 26);\n" + "  }\n" + "  return result;\n" + "}";
	}

	public static String fillValuesInCharacteristicsReviewer(String num, String qwert, String text, String dia,
			String width, String type) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F4:F9\").setValues([[\"" + num + "\"], [\"" + qwert + "\"], [\"" + text
				+ "\"], [\"" + dia + "\"], [\"" + width + "\"], [\"" + type + "\"]]);\r\n" + "	let r = 10;\r\n"
				+ "	let R = \"F\" + r;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n" + "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F4:F9\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 6;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsReviewer2(String designation, String numRows) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F46:F47\").setValues([[\"" + designation + "\"], [\"" + numRows
				+ "\"]]);\r\n" + "	let r = 48;\r\n" + "	let R = \"F\" + r;\r\n"
				+ "	for (let i = 1; i <7; i++) {\r\n" + "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F46:F47\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 2;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsReviewer_2_632(String dimension, String hazard) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F46:F47\").setValues([[\"" + dimension + "\"],[\"" + hazard + "\"]]);\r\n"
				+ "	let r = 48;\r\n" + "	let R = \"F\" + r;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n"
				+ "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F46:F47\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 2;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String getScriptForClassTypeExelFlowInitiater_2_632() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ABACUS\", \"Material Initiator for class\", \"Material Class\")\r\n"
				+ "\r\n" + "}\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 4));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";

	}

	public static String fillValuesInCharacteristicsInitiator_632(String certification, String rows, String decs,
			String dimension, String type, String additional, String date, String uom1, String uom2, String uom3,
			String uom4, String uom5, String uom6, String uom7) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F4:F10\").setValues([[\"" + certification + "\"], [\"" + rows + "\"], [\""
				+ decs + "\"],[\"" + dimension + "\"], [\"" + type + "\"], [\"" + additional + "\"],  [\"" + date
				+ "\"]]);\r\n" + "	selectedSheet.getRange(\"G4:G10\").setValues([[\"" + uom1 + "\"], [\"" + uom2
				+ "\"], [\"" + uom3 + "\"], [\"" + uom4 + "\"], [\"" + uom5 + "\"], [\"" + uom6 + "\"], [\"" + uom7
				+ "\"]]);\r\n" + "	let r = 11;\r\n" + "	let k = 11;\r\n" + "	let R = \"F\" + r;\r\n"
				+ "	let K = \"G\" + k;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n" + "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F4:F10\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		selectedSheet.getRange(K).copyFrom(selectedSheet.getRange(\"G4:G10\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 7;\r\n" + "		k += 7;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsReviewer_632(String rows, String type, String additional,
			String certification, String decs, String date, String uom1, String uom2, String uom3, String uom4,
			String uom5, String uom6) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F4:F9\").setValues([[\"" + rows + "\"], [\"" + type + "\"], [\""
				+ additional + "\"],[\"" + certification + "\"], [\"" + decs + "\"], [\"" + date + "\"]]);\r\n"
				+ "	selectedSheet.getRange(\"G4:G9\").setValues([[\"" + uom1 + "\"], [\"" + uom2 + "\"], [\"" + uom3
				+ "\"], [\"" + uom4 + "\"], [\"" + uom5 + "\"], [\"" + uom6 + "\"]]);\r\n" + "	let r = 10;\r\n"
				+ "	let k = 10;\r\n" + "	let R = \"F\" + r;\r\n" + "	let K = \"G\" + k;\r\n"
				+ "	for (let i = 1; i < 7; i++) {\r\n" + "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F4:F9\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		selectedSheet.getRange(K).copyFrom(selectedSheet.getRange(\"G4:G9\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 6;\r\n" + "		k += 6;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsReviewer_632(String rows, String type, String additional,
			String dimension, String certification, String decs, String date, String hazard, String uom1, String uom2,
			String uom3, String uom4, String uom5, String uom6, String uom7, String uom8) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F4:F11\").setValues([[\"" + rows + "\"], [\"" + type + "\"], [\""
				+ additional + "\"],[\"" + dimension + "\"],[\"" + certification + "\"], [\"" + decs + "\"], [\"" + date
				+ "\"],[\"" + hazard + "\"]]);\r\n" + "	selectedSheet.getRange(\"G4:G11\").setValues([[\"" + uom1
				+ "\"], [\"" + uom2 + "\"], [\"" + uom3 + "\"], [\"" + uom4 + "\"], [\"" + uom5 + "\"], [\"" + uom6
				+ "\"],[\"" + uom7 + "\"],[\"" + uom8 + "\"]]);\r\n" + "	let r = 12;\r\n" + "	let k = 12;\r\n"
				+ "	let R = \"F\" + r;\r\n" + "	let K = \"G\" + k;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n"
				+ "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F4:F11\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		selectedSheet.getRange(K).copyFrom(selectedSheet.getRange(\"G4:G11\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 2;\r\n" + "		k += 2;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsApprover_1_632() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "    let activeWorksheet = workbook.getActiveWorksheet();\r\n"
				+ "    let columnToSearch = 4; // Column A\r\n" + "\r\n"
				+ "    // Get the range of data in the column to search\r\n"
				+ "    let usedRange = activeWorksheet.getUsedRange();\r\n"
				+ "    let columnRange = usedRange.getColumn(columnToSearch);\r\n" + "\r\n"
				+ "    // Get the values of the cells in the column\r\n"
				+ "    let columnValues = columnRange.getValues();\r\n" + "\r\n"
				+ "    // Traverse through the column values\r\n"
				+ "    for (let i = 0; i < columnValues.length; i++) {\r\n"
				+ "        let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\r\n"
				+ "\r\n"
				+ "        let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch + 1, 1, 1); // Offset by 1 column\r\n"
				+ "\r\n"
				+ "        let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\r\n"
				+ "        // Check if the cell value matches the provided string\r\n"
				+ "        if (cellValue === \"CERTIFICATION/STANDARD--CERTIFICATION/STANDARD\") {\r\n"
				+ "            // If match found, update the value in the next column-wise cell\r\n"
				+ "            cellToUpdate.setValue(\"TT\");\r\n" + "            cellToUpdateUom.setValue(\"CM\");\r\n"
				+ "\r\n" + "        } else if (cellValue === \"NUMBER OF ROWS--NUMBER OF ROWS\") {\r\n"
				+ "            cellToUpdate.setValue(\"123\");\r\n" + "            cellToUpdateUom.setValue(\"G\");\r\n"
				+ "        } else if (cellValue === \"TYPES--TYPES\"){ \r\n"
				+ "            cellToUpdate.setValue(\"12\");\r\n" + "            cellToUpdateUom.setValue(\"KG\");\r\n"
				+ "        } else if (cellValue === \"DIMENSIONS--DIMENSIONS\"){ \r\n"
				+ "            cellToUpdate.setValue(\"'01\");\r\n" + "            cellToUpdateUom.setValue(\"\");\r\n"
				+ "\r\n" + "        } else if (cellValue === \"ADDITIONAL FEATURES--ADDITIONAL FEATURES\") {\r\n"
				+ "            cellToUpdate.setValue(\"'01\");\r\n" + "            cellToUpdateUom.setValue(\"\");\r\n"
				+ "\r\n" + "        } else if (cellValue === \"NUMBER OF DECKS--NUMBER OF DECKS\") {\r\n"
				+ "            cellToUpdate.setValue(\"'1\");\r\n" + "            cellToUpdateUom.setValue(\"\");\r\n"
				+ "\r\n" + "        } else if (cellValue === \"DATE--DATE\") {\r\n"
				+ "            cellToUpdate.setValue(\"'22.01.2024\");\r\n"
				+ "            cellToUpdateUom.setValue(\"\");\r\n" + "\r\n"
				+ "        } else if (cellValue === \"HAZARD CLASS--HAZARD CLASS\") {\r\n"
				+ "            cellToUpdate.setValue(\"'AB\");\r\n" + "            cellToUpdateUom.setValue(\"\");\r\n"
				+ "\r\n" + "        }\r\n" + "\r\n" + "\r\n" + "\r\n" + "\r\n" + "\r\n" + "\r\n" + "    }\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsApprover(String num) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F11:F11\").setValues([[\"" + num + "\"]]);\r\n"

				+ "	let r = 19;\r\n" + "	let R = \"F\" + r;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n"
				+ "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F11:F11\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 8;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String fillValuesInCharacteristicsApprover_2_632(String fuse) {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "\r\n"
				+ "	let output_sheet = workbook.getWorksheet(\"Material Class\")\r\n"
				+ "	let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "	selectedSheet.getRange(\"F60:F60\").setValues([[\"" + fuse + "\"]]);\r\n"

				+ "	let r = 61;\r\n" + "	let R = \"F\" + r;\r\n" + "	for (let i = 1; i < 7; i++) {\r\n"
				+ "		let R = \"F\" + r;\r\n"
				+ "		selectedSheet.getRange(R).copyFrom(selectedSheet.getRange(\"F60:F60\"), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ "		r += 1;\r\n" + "\r\n" + "	}\r\n" + "}";
	}

	public static String getScriptForClassTypeExelFlowInitiater_1_161() {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n"
				+ "  fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook, \"MATE\", \"Material Initiator for class\", \"ObjectNumber\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'abrsv_ball\", \"Material Initiator for class\", \"CLASS *\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ERSA\", \"Material Initiator for class\", \"Material Type * \")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"32\", \"Material Initiator for class\", \"Price * \")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"1234\", \"Material Initiator for class\", \"Manufacturer Part Number\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'EA\", \"Material Initiator for class\", \"Base Unit of Measure\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'A\", \"Material Initiator for class\", \"Industry Sector\")\r\n"
				+ "\r\n" + "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";
	}

	public static String getScriptForClassTypeExelFlowInitiater_2_161() {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'MM00001510\", \"Material Initiator for class\", \"Material Number Reference\")\r\n"
				+ "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";
	}

	public static String getScriptForClassTypeExelFlowReviewer_161() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'abrsv_ball\", \"Material Initiator for class\", \"CLASS *\")\r\n"
				+ "\r\n" + "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 4));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";

	}

	public static String getScriptForClassTypeExelFlowApprover_161() {
		// TODO Auto-generated method stub
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"M\", \"Material Initiator for class\", \"Industry Sector\")\r\n"
				+ "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"12345\", \"Material Initiator for class\", \"Manufacturer Part Number\")\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'MM00001513\", \"Material Initiator for class\", \"Material Number Reference\")\r\n"
				+ "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";
	}

	public static String getScriptForClassTypeExelFlowIni2_165() {
		return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'BRG--BALL\", \"Material Initiator for class\", \"CLASS *\")\r\n"
				+ "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"Material Initiator for class\", \"Base Unit of Measure\")\r\n"
				+ "\r\n" + "}\r\n" + "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 7; i++) {\r\n"
				+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 4));\r\n" + "\r\n"
				+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n" + "\r\n" + "    }\r\n" + "\r\n" + "}\r\n"
				+ "\r\n" + "\r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n" + "\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n" + "        matchCase: true\r\n" + "    })\r\n" + "\r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n" + "\r\n" + "\r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter + 10)).setValue(valueToBePuttedOns);\r\n"
				+ "\r\n" + "\r\n" + "}\r\n" + "\r\n" + "\r\n" + "function numberToAlphabet(number: number) {\r\n"
				+ "    let result = \"\";\r\n" + "    while (number > 0) {\r\n"
				+ "        let remainder = (number - 1) % 26;\r\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\r\n"
				+ "        number = Math.floor((number - 1) / 26);\r\n" + "    }\r\n" + "    return result;\r\n" + "}";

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

	public static String getScriptToVerifyValuesInMessageBox(String recordNumber) {
		

			return "function main(workbook: ExcelScript.Workbook) {\r\n"
					+ "    let searchText = \""+recordNumber+"\"; // Replace with the text you want to search for\r\n"
					+ "    let numCells = 1; // Number of next cells to retrieve\r\n"
					+ "    let nextValues = getNextCellValuesBasedOnText(searchText, numCells, workbook);\r\n"
					+ "    //   console.log(\"Next cell values:\", nextValues);\r\n"
					+ "\r\n"
					+ "}\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "function getNextCellValuesBasedOnText(searchText: string, numCells: number, workbook: ExcelScript.Workbook) {\r\n"
					+ "    //   let workbook: ExcelScript.Workbook = ExcelScript.Workbook.getActiveWorkbook();\r\n"
					+ "    if (!workbook) {\r\n"
					+ "        console.log(\"No active workbook found.\");\r\n"
					+ "        return;\r\n"
					+ "    }\r\n"
					+ "\r\n"
					+ "    let activeWorksheet: ExcelScript.Worksheet = workbook.getActiveWorksheet();\r\n"
					+ "    let usedRange: ExcelScript.Range = activeWorksheet.getUsedRange();\r\n"
					+ "    let numRows: number = usedRange.getRowCount();\r\n"
					+ "    let numCols: number = usedRange.getColumnCount();\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "    let fullRowString: string = \"\";\r\n"
					+ "\r\n"
					+ "    let nextCellValues: string[] = [];\r\n"
					+ "    for (let i = 0; i < numRows; i++) {\r\n"
					+ "        for (let j = 0; j < numCols; j++) {\r\n"
					+ "            let cell: ExcelScript.Range = usedRange.getCell(i, j);\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "            if (cell.getValue() === searchText) {\r\n"
					+ "          \r\n"
					+ "                    if (j  < numCols) { // Check if next cell is within range\r\n"
					+ "                        let errorMessage = usedRange.getCell(i, 1).getValue();\r\n"
					+ "                        let correspondingCharateristic = usedRange.getCell(i, 4).getValue();\r\n"
					+ "\r\n"
					+ "                        fullRowString = errorMessage + \":\" + correspondingCharateristic\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "                    }\r\n"
					+ "\r\n"
					+ "       \r\n"
					+ "                console.log(fullRowString)\r\n"
					+ "\r\n"
					+ "                fullRowString = \"\";\r\n"
					+ "            }\r\n"
					+ "        }\r\n"
					+ "    }\r\n"
					+ "\r\n"
					+ "    return nextCellValues;\r\n"
					+ "}";
		
	}

	public static String getScriptForVerifyingValuesInStatusBox() {
		return "function main(workbook: ExcelScript.Workbook) {\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Class\", \"Status\")\n"
				+ "\n" + "\n" + " \n" + "\n" + "\n" + "}\n" + "\n"
				+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
				+ "  let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
				+ "    completeMatch: true,\n" + "    matchCase: false\n" + "  })\n"
				+ "  let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "  let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "  let currentRowIndex = row.getRowIndex()\n"
				+ "  let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n"
				+ "  console.log(targetColoumnInTargetSheet + \" : \" + valueInNextRowOfTargetColoumnNam);\n" + "}\n"
				+ "\n" + "function numberToAlphabet(number: number) {\n" + "  let result = \"\";\n"
				+ "  while (number > 0) {\n" + "    let remainder = (number - 1) % 26;\n"
				+ "    result = String.fromCharCode(65 + remainder) + result;\n"
				+ "    number = Math.floor((number - 1) / 26);\n" + "  }\n" + "  return result;\n" + "}";

	}

	public static String getScriptForVerifyingValuesFilledByUser_165() {
		return "function main(workbook: ExcelScript.Workbook) {\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Type * \")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Price * \")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Base Unit of Measure\")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \" Short Description\")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Long Description\")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Material Number Reference\")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Manufacturer Part Number\")\n"
				+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"Industry Sector\")\n"
				+ "\n" + "}\n" + "\n"
				+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
				+ "  let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
				+ "    completeMatch: true,\n" + "    matchCase: false\n" + "  })\n"
				+ "  let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "  let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "  let currentRowIndex = row.getRowIndex()\n"
				+ "  let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n"
				+ "  console.log(targetColoumnInTargetSheet + \" : \" + valueInNextRowOfTargetColoumnNam);\n" + "}\n"
				+ "\n" + "function numberToAlphabet(number: number) {\n" + "  let result = \"\";\n"
				+ "  while (number > 0) {\n" + "    let remainder = (number - 1) % 26;\n"
				+ "    result = String.fromCharCode(65 + remainder) + result;\n"
				+ "    number = Math.floor((number - 1) / 26);\n" + "  }\n" + "  return result;\n" + "}";
	}
	
	
}