package Utils.ResourcesForExcelConnect;

public class HierarchyRestrictionValidation {

	
	public static String setScriptForSettingWrongValuesInOnlineExcel(String valueToBeUpdated){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "  // fillValuesAcrossWorksheets(workbook, \"MATE\");\n" +
                "\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueToBeUpdated+"\", \"Plant Data\", \"Planned Delivery Time\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueToBeUpdated+"\",\"Valuation Data\", \"Valuation Cat.\")\n" +
                "  fillValuesInDifferentWorksheetInParticularColumn(workbook, \""+valueToBeUpdated+"\", \"Storage Data\", \"Storage Bin\")\n" +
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
	
	public static String setScriptForExtendingHirarchies_For_Differ_Plants(int numberOfRecords,int numberOfRecordsToBeCopied)
	{
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "let numberOfImportedRecords = "+numberOfRecords+"\r\n"
				+ "let numberOfRecordsToBeCopied ="+numberOfRecordsToBeCopied+"\r\n"
				+ "    copyRecords(workbook,\"Plant Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ " \r\n"
				+ "    copyRecords(workbook, \"Valuation Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ " \r\n"
				+ "    copyRecords(workbook, \"Storage Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ "\r\n"
				+ "    copyRecords(workbook,\"Plant Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ " \r\n"
				+ "    copyRecords(workbook, \"Valuation Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ " \r\n"
				+ "    copyRecords(workbook, \"Storage Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
				+ "}\r\n"
				+ "function copyRecords(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInDifferentSheet: String, numberOfImportedRecords: Int8Array, numberOfRecordsToBeCopied:Int8Array) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n"
				+ " \r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n"
				+ "        matchCase: false\r\n"
				+ "    })\r\n"
				+ " \r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n"
				+ " \r\n"
				+ "    output_sheet.getRange(\"C9:C13\").copyFrom(output_sheet.getRange((ColoumnCharecter + 4) + \":\"+(ColoumnCharecter + numberOfRecordsToBeCopied+3)), ExcelScript.RangeCopyType.all, false, false);\r\n"
				+ " \r\n"
				+ "    \r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function numberToAlphabet(number: number) {\r\n"
				+ "    if (number >= 1 && number <= 26) {\r\n"
				+ "        return String.fromCharCode(64 + number);\r\n"
				+ "    } else {\r\n"
				+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
				+ "    }\r\n"
				+ "}";

	}
	
	public static String setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(int numberOfRecords)
	{
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "    let numberOfExistingRecords = "+numberOfRecords+"\r\n"
				+ "    let startingRowToStartFillingFrom = numberOfExistingRecords\r\n"
				+ "    let endRowToBeFilled = (numberOfExistingRecords * 2) + 3\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0002\", \"Plant Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Plant Data\", \"Planning Cycle\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0002\", \"Valuation Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Valuation Data\", \"Valuation Dummy\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"N.A\", \"Valuation Data\", \"Valuation Type\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0002\", \"Storage Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Storage Data\", \"Storage Bin\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    let startingRowToStartFillingFromInHeaderSheet = numberOfExistingRecords - numberOfExistingRecords\r\n"
				+ " \r\n"
				+ "    let endRowToBeFilledInHeaderSheet = (numberOfExistingRecords * 1) + 3\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"KG\", \"Creation INI Hvys\", \"Unit of Weight * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'01\", \"Creation INI Hvys\", \"Volume unit * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String, startingRowToStartFillingFrom: Int8Array, endRowToBeFilled: Int8Array) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n"
				+ "        matchCase: false\r\n"
				+ "    })\r\n"
				+ " \r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n"
				+ " \r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + (startingRowToStartFillingFrom + 2))) + \":\" + (ColoumnCharecter + (endRowToBeFilled))).setValue(valueToBePuttedOns);\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function numberToAlphabet(number: number) {\r\n"
				+ "    if (number >= 1 && number <= 26) {\r\n"
				+ "        return String.fromCharCode(64 + number);\r\n"
				+ "    } else {\r\n"
				+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
				+ "    }\r\n"
				+ "}";
	}
	
	
public static String setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Next_Five_Records_Selecting_PlantA002(int numberOfRecords) {
		
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "    let numberOfExistingRecords = "+numberOfRecords+"\r\n"
				+ "    let startingRowToStartFillingFrom = numberOfExistingRecords+5\r\n"
				+ "    let endRowToBeFilled = (numberOfExistingRecords * 3) + 3\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A002\", \"Plant Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Plant Data\", \"Planning Cycle\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A002\", \"Valuation Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Valuation Data\", \"Valuation Dummy\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"N.A\", \"Valuation Data\", \"Valuation Type\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A002\", \"Storage Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Storage Data\", \"Storage Bin\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    let startingRowToStartFillingFromInHeaderSheet = numberOfExistingRecords - numberOfExistingRecords\r\n"
				+ " \r\n"
				+ "    let endRowToBeFilledInHeaderSheet = (numberOfExistingRecords * 1) + 3\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"KG\", \"Creation INI Hvys\", \"Unit of Weight * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'01\", \"Creation INI Hvys\", \"Volume unit * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String, startingRowToStartFillingFrom: Int8Array, endRowToBeFilled: Int8Array) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n"
				+ "        matchCase: false\r\n"
				+ "    })\r\n"
				+ " \r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n"
				+ " \r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + (startingRowToStartFillingFrom + 2))) + \":\" + (ColoumnCharecter + (endRowToBeFilled))).setValue(valueToBePuttedOns);\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function numberToAlphabet(number: number) {\r\n"
				+ "    if (number >= 1 && number <= 26) {\r\n"
				+ "        return String.fromCharCode(64 + number);\r\n"
				+ "    } else {\r\n"
				+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
				+ "    }\r\n"
				+ "}";
	}

	public static String getScriptForVerifyingValuesFilledByInitiator() {
		return "function main(workbook:ExcelScript.Workbook){\n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Creation INI Hvys\",\"Unit of Weight*\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Creation INI Hvys\",\"Volume unit* \") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Plant\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Plant Data\",\"Planning Cycle\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Valuation Data\",\"Plant\")  \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Valuation Data\",\"Valuation Dummy\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Valuation Data\",\"Valuation Type\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Plant\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Bin\") \n"
				+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\"Storage Data\",\"Storage Location\") \n"
				+ "}\n" + "\n"
				+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\n"
				+ "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
				+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "    let currentRowIndex = row.getRowIndex()\n"
				+ "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 2))).getValue();\n"
				+ "    console.log(targetSheetName+\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n"
				+ "}\n" + "\n" + "function numberToAlphabet(number: number) {\n" + "    let result = \"\";\n"
				+ "    while (number > 0) {\n" + "        let remainder = (number - 1) % 26;\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\n"
				+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
	}
	
	
public static String setScriptForInitiatior_fillAllExtendedHirarchies_Records_Selecting_PlantA004(int numberOfRecords) {
		
		return "function main(workbook: ExcelScript.Workbook) {\r\n"
				+ "    let numberOfExistingRecords = "+numberOfRecords+"\r\n"
				+ "    let startingRowToStartFillingFrom = numberOfExistingRecords+5\r\n"
				+ "    let endRowToBeFilled = (numberOfExistingRecords * 3) + 3\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A004\", \"Plant Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Plant Data\", \"Planning Cycle\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A004\", \"Valuation Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Valuation Data\", \"Valuation Dummy\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"N.A\", \"Valuation Data\", \"Valuation Type\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'A004\", \"Storage Data\", \"Plant\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"11\", \"Storage Data\", \"Storage Bin\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    let startingRowToStartFillingFromInHeaderSheet = numberOfExistingRecords - numberOfExistingRecords\r\n"
				+ " \r\n"
				+ "    let endRowToBeFilledInHeaderSheet = (numberOfExistingRecords * 1) + 3\r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ " \r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"KG\", \"Creation INI Hvys\", \"Unit of Weight * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'01\", \"Creation INI Hvys\", \"Volume unit * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String, startingRowToStartFillingFrom: Int8Array, endRowToBeFilled: Int8Array) {\r\n"
				+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
				+ "    let selectedSheet = output_sheet;\r\n"
				+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
				+ "        completeMatch: true,\r\n"
				+ "        matchCase: false\r\n"
				+ "    })\r\n"
				+ " \r\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
				+ "    let currentRowIndex = row.getRowIndex()\r\n"
				+ " \r\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + (startingRowToStartFillingFrom + 2))) + \":\" + (ColoumnCharecter + (endRowToBeFilled))).setValue(valueToBePuttedOns);\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "function numberToAlphabet(number: number) {\r\n"
				+ "    if (number >= 1 && number <= 26) {\r\n"
				+ "        return String.fromCharCode(64 + number);\r\n"
				+ "    } else {\r\n"
				+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
				+ "    }\r\n"
				+ "}";

	}

public static String fillValuesInParticularSheetInParticularRange(String sheetName,String sourceRange,String value){
	
        return  "function main(workbook: ExcelScript.Workbook) {\r\n"
		        + "    let output_sheet = workbook.getWorksheet(\""+sheetName+"\");\r\n"
		        + " \r\n"
		        + "    output_sheet.getRange(\""+sourceRange+"\").setValue(\""+value+"\");\r\n"
		        + "}";
    }


public static String setScriptForReviewer_TC_728_fillAllExtendedHirarchies(int numberOfRecords) {
	return "function main(workbook: ExcelScript.Workbook) {\r\n"
			+ "    let numberOfExistingRecords = 10\r\n"
			+ "    let startingRowToStartFillingFrom = numberOfExistingRecords - numberOfExistingRecords\r\n"
			+ " \r\n"
			+ "    let endRowToBeFilled = (numberOfExistingRecords * 1) + 3\r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Plant Data\", \"Planning Cycle\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Valuation Data\", \"Valuation Dummy\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    \r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Storage Data\", \"Storage Bin\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ " \r\n"
			+ " \r\n"
			+ " \r\n"
			+ "    let startingRowToStartFillingFromInHeaderSheet = numberOfExistingRecords - numberOfExistingRecords\r\n"
			+ " \r\n"
			+ "    let endRowToBeFilledInHeaderSheet = (numberOfExistingRecords * 1) - 2\r\n"
			+ " \r\n"
			+ " \r\n"
			+ " \r\n"                    
			+ " \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"G\", \"Creation INI Hvys\", \"Unit of Weight * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
			+ "    \r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String, startingRowToStartFillingFrom: Int8Array, endRowToBeFilled: Int8Array) {\r\n"
			+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
			+ "    let selectedSheet = output_sheet;\r\n"
			+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
			+ "        completeMatch: true,\r\n"
			+ "        matchCase: false\r\n"
			+ "    })\r\n"
			+ " \r\n"
			+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
			+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
			+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
			+ "    let currentRowIndex = row.getRowIndex()\r\n"
			+ " \r\n"
			+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + (startingRowToStartFillingFrom + 2))) + \":\" + (ColoumnCharecter + (endRowToBeFilled))).setValue(valueToBePuttedOns);\r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function numberToAlphabet(number: number) {\r\n"
			+ "    if (number >= 1 && number <= 26) {\r\n"
			+ "        return String.fromCharCode(64 + number);\r\n"
			+ "    } else {\r\n"
			+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
			+ "    }\r\n"
			+ "}";
}

public static String getStatusMessage(String sheetName, String coloumnName)
{
    return "function main(workbook:ExcelScript.Workbook){\n"
    		+ "getValueFromADifferentSheetAndTargetedColoumn(workbook,\""+sheetName+"\",\""+coloumnName+"\") \n"
    		+ "}\n"
    		+ "\n"
    		+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
    		+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\n"
    		+ "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
    		+ "        completeMatch: true,\n"
    		+ "        matchCase: false\n"
    		+ "    })\n"
    		+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
    		+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
    		+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
    		+ "    let currentRowIndex = row.getRowIndex()\n"
    		+ "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 4))).getValue();\n"
    		+ "    console.log(targetSheetName+\"_\"+targetColoumnInTargetSheet+ \" : \" +valueInNextRowOfTargetColoumnNam);\n"
    		+ "}\n"
    		+ "\n"
    		+ "function numberToAlphabet(number: number) {\n"
    		+ "    let result = \"\";\n"
    		+ "    while (number > 0) {\n"
    		+ "        let remainder = (number - 1) % 26;\n"
    		+ "        result = String.fromCharCode(65 + remainder) + result;\n"
    		+ "        number = Math.floor((number - 1) / 26);\n"
    		+ "    }\n"
    		+ "    return result;\n"
    		+ "}";
}


public static String getBundleIdAfterSubmissionByIni(String sheetName, String rowNum)
{
    return "function main(workbook: ExcelScript.Workbook) {\n" +
            "\n" +
            "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook,\""+sheetName+"\", \"ControlData\")\n" +
            "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \""+sheetName+"\", \"ObjectNumber\")\n" +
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
            "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + "+rowNum+"))).getValue();\n" +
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

public static String setScriptForReviewer_TC_729_fillAllExtendedHirarchiesOnReviewer(int numberOfRecords) {
	return "function main(workbook: ExcelScript.Workbook) {\r\n"
			+ "    let numberOfExistingRecords = 5\r\n"
			+ "    let startingRowToStartFillingFrom = numberOfExistingRecords - numberOfExistingRecords\r\n"
			+ " \r\n"
			+ "    let endRowToBeFilled = (numberOfExistingRecords * 1) + 3\r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Plant Data\", \"Planning Cycle\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Valuation Data\", \"Valuation Dummy\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    \r\n"
			+ "    \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"22\", \"Storage Data\", \"Storage Bin\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"'0001\", \"Storage Data\", \"Storage Location\", startingRowToStartFillingFrom, endRowToBeFilled)\r\n"
			+ " \r\n"
			+ " \r\n"
			+ " \r\n"
			+ "    let startingRowToStartFillingFromInHeaderSheet = numberOfExistingRecords - numberOfExistingRecords\r\n"
			+ " \r\n"
			+ "    let endRowToBeFilledInHeaderSheet = (numberOfExistingRecords * 1) + 3\r\n"
			+ " \r\n"
			+ " \r\n"
			+ " \r\n"
			+ " \r\n"
			+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"G\", \"Creation INI Hvys\", \"Unit of Weight * \", startingRowToStartFillingFromInHeaderSheet, endRowToBeFilledInHeaderSheet)\r\n"
			+ "    \r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String, startingRowToStartFillingFrom: Int8Array, endRowToBeFilled: Int8Array) {\r\n"
			+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
			+ "    let selectedSheet = output_sheet;\r\n"
			+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
			+ "        completeMatch: true,\r\n"
			+ "        matchCase: false\r\n"
			+ "    })\r\n"
			+ " \r\n"
			+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
			+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
			+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
			+ "    let currentRowIndex = row.getRowIndex()\r\n"
			+ " \r\n"
			+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + (startingRowToStartFillingFrom + 2))) + \":\" + (ColoumnCharecter + (endRowToBeFilled))).setValue(valueToBePuttedOns);\r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function numberToAlphabet(number: number) {\r\n"
			+ "    if (number >= 1 && number <= 26) {\r\n"
			+ "        return String.fromCharCode(64 + number);\r\n"
			+ "    } else {\r\n"
			+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
			+ "    }\r\n"
			+ "}";
}

public static String deletingRowsWithIndexandNoOfRows_from_Hirarchies(int startingRowNumber, int numberOfRowsToBeDeleted) {
	
	return "function main(workbook: ExcelScript.Workbook) {\r\n"
			+ " \r\n"
			+ "    let startRowIndex = "+startingRowNumber+"; \r\n"
			+ "    let numRowsToDelete = "+numberOfRowsToBeDeleted+";\r\n"
			+ " \r\n"
			+ "    deleteRows(workbook, startRowIndex, numRowsToDelete,\"Plant Data\")\r\n"
			+ "    deleteRows(workbook, startRowIndex, numRowsToDelete,\"Valuation Data\")\r\n"
			+ "    deleteRows(workbook, startRowIndex, numRowsToDelete,\"Storage Data\")\r\n"
			+ "   \r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function deleteRows(workbook: ExcelScript.Workbook, startRowIndex: number, numRowsToDelete: number, sheetName: string)\r\n"
			+ "{\r\n"
			+ "if (!workbook) { console.log(\"No active workbook found.\"); \r\n"
			+ "return; }\r\n"
			+ "let activeWorksheet = workbook.getWorksheet(sheetName);\r\n"
			+ "let rangeToDelete = activeWorksheet.getRangeByIndexes(startRowIndex, 0, numRowsToDelete, activeWorksheet.getUsedRange().getColumnCount());\r\n"
			+ "rangeToDelete.delete(ExcelScript.DeleteShiftDirection.left);\r\n"
			+ "}";
}

public static String setScriptForExtendingHirarchies_Only_Five_Record(int numberOfRecords,int numberOfRecordsToBeCopied)
{
	return "function main(workbook: ExcelScript.Workbook) {\r\n"
			+ "let numberOfImportedRecords = "+numberOfRecords+"\r\n"
			+ "let numberOfRecordsToBeCopied ="+numberOfRecordsToBeCopied+"\r\n"
			+ "    copyRecords(workbook,\"Plant Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
			+ " \r\n"
			+ "    copyRecords(workbook, \"Valuation Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
			+ " \r\n"
			+ "    copyRecords(workbook, \"Storage Data\", \"ObjectNumber\", numberOfImportedRecords, numberOfRecordsToBeCopied)\r\n"
			+ "}\r\n"
			+ "function copyRecords(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInDifferentSheet: String, numberOfImportedRecords: Int8Array, numberOfRecordsToBeCopied:Int8Array) {\r\n"
			+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
			+ "    let selectedSheet = output_sheet;\r\n"
			+ " \r\n"
			+ "    let row = selectedSheet.getUsedRange().find(targetColoumnInDifferentSheet, {\r\n"
			+ "        completeMatch: true,\r\n"
			+ "        matchCase: false\r\n"
			+ "    })\r\n"
			+ " \r\n"
			+ "    let requiredColoumnIndex = row.getColumnIndex()\r\n"
			+ "    let coloumnNumberIs = requiredColoumnIndex + 1\r\n"
			+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\r\n"
			+ "    let currentRowIndex = row.getRowIndex()\r\n"
			+ " \r\n"
			+ "    output_sheet.getRange(\"C9:C13\").copyFrom(output_sheet.getRange((ColoumnCharecter + 4) + \":\"+(ColoumnCharecter + numberOfRecordsToBeCopied+3)), ExcelScript.RangeCopyType.all, false, false);\r\n"
			+ " \r\n"
			+ "    \r\n"
			+ "}\r\n"
			+ " \r\n"
			+ "function numberToAlphabet(number: number) {\r\n"
			+ "    if (number >= 1 && number <= 26) {\r\n"
			+ "        return String.fromCharCode(64 + number);\r\n"
			+ "    } else {\r\n"
			+ "        return \"Invalid input. Please provide a number between 1 and 26.\";\r\n"
			+ "    }\r\n"
			+ "}";
}








}
