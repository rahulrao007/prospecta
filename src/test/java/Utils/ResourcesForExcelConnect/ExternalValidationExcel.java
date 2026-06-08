package Utils.ResourcesForExcelConnect;

public class ExternalValidationExcel {
	
	public static String getScriptForObjectNumberExternalValidationRule() {
		   return "function main(workbook: ExcelScript.Workbook) {\r\n"
		   		+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"MATE\", \"External Validation Form 1\")\r\n"
		   		+ "    fillValuesInDifferentWorksheetInParticularColoumn(workbook, \"MATE\", \"Plant Data\")\r\n"
		   		+ "}\r\n"
		   		+ "\r\n"
		   		+ "function fillValuesInDifferentWorksheetInParticularColoumn(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String) {\r\n"
		   		+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
		   		+ "    let selectedSheet = output_sheet;\r\n"
		   		+ "    for (let i = 1; i <= 6; i++) {\r\n"
		   		+ "        let columnA = selectedSheet.getRange(\"C\" + (i + 3));\r\n"
		   		+ "        columnA.setValues((valueToBePuttedOns) + (i));\r\n"
		   		+ "    }\r\n"
		   		+ "}";
	   }
	
	
	public static String getScriptForExternalValidationInExcelAtInitiator() {

		return "function main(workbook: ExcelScript.Workbook) {\n"
				+ "\n" + "\n"
				+ ""
				+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 1\", \"CLASS *\")\n"

				+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'CBAU\", \"External Validation Form 1\", \"Material Type\")\n"
				
                 + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
			


			/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
				+ "// Set range J4 on selectedSheet\r\n"
				+ "selectedSheet.getRange(\"J4\").select();"
				
				+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




				+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
				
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
				+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
				+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
				+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
				+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
				+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
				+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +9)).setValue(valueToBePuttedOns);\n"
				+ "\n" + "\n" + "}\n" + "\n" + "\n"
				+ "function numberToAlphabet(number: number) {\n"
				+ "    let result = \"\";\n" + "    while (number > 0) {\n"
				+ "        let remainder = (number - 1) % 26;\n"
				+ "        result = String.fromCharCode(65 + remainder) + result;\n"
				+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
		
		   
	
	}
	
	 public static String getDynamicScriptToFocusCellAndGetValueforExternalValRule(String sheetName,String coloumnName)
	   {
	       return "function main(workbook: ExcelScript.Workbook) {\n" +
	               "  moveFocusOnCell(workbook, \""+sheetName+"\", \""+coloumnName+"\", 4)\n" +
	               "\n" +
	               "}\n" +
	               "\n" +
	               "function moveFocusOnCell(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String, targetRow: number) {\n" +
	               "  let output_sheet = workbook.getWorksheet(targetSheetName)\n" +
	               "  let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
	               "    completeMatch: true,\n" +
	               "    matchCase: false\n" +
	               "  })\n" +
	               "  let requiredColoumnIndex = row.getColumnIndex()\n" +
	               "  let coloumnNumberIs = requiredColoumnIndex + 1\n" +
	               "  let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n" +
	               "  let currentRowIndex = row.getRowIndex()\n" +
	               "  let targetCell = output_sheet.getRange(ColoumnCharecter + ((targetRow)));\n" +
	               "targetCell.select();\n" +
	               "console.log(\"Text at target cell is : \" + targetCell.getValue());\n" +
	               "}\n" +
	               "\n" +
	               "function numberToAlphabet(number: number) {\n" +
	               "  let result = \"\";\n" +
	               "  while (number > 0) {\n" +
	               "    let remainder = (number - 1) % 26;\n" +
	               "    result = String.fromCharCode(65 + remainder) + result;\n" +
	               "    number = Math.floor((number - 1) / 26);\n" +
	               "  }\n" +
	               "  return result;\n" +
	               "}";
	   }
	 
	 public static String enterCorrectValuesAtFirstStep() {

			return "function main(workbook: ExcelScript.Workbook) {\n"
					+ "\n" + "\n"
					+ ""
					+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 1\", \"CLASS *\")\n"

					+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ERSA\", \"External Validation Form 1\", \"Material Type\")\n"
					+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'EA\", \"External Validation Form 1\", \"Base Unit of Measure * \")\n"
					
	                 + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
	                 + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ND\", \"Plant Data\", \"MRP Type * \")\n"
				


				/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
					+ "// Set range J4 on selectedSheet\r\n"
					+ "selectedSheet.getRange(\"J4\").select();"
					
					+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




					+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
					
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
					+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
					+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
					+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
					+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
					+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
					+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +9)).setValue(valueToBePuttedOns);\n"
					+ "\n" + "\n" + "}\n" + "\n" + "\n"
					+ "function numberToAlphabet(number: number) {\n"
					+ "    let result = \"\";\n" + "    while (number > 0) {\n"
					+ "        let remainder = (number - 1) % 26;\n"
					+ "        result = String.fromCharCode(65 + remainder) + result;\n"
					+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
			
			   }
		public static String getProcessIdAndRecordNoFromSheet(String sheetName) {
			return "function main(workbook: ExcelScript.Workbook) {\n" + "\n"
					+ "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \""+sheetName+"\", \"ControlData\")\n"
					+ "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \""+sheetName+"\", \"ObjectNumber\")\n"
					+ "\n" + "    console.log(controlData + \"ObjectNumber:\" + objectNumberOfLastCell)\n" + "\n" + "}\n"
					+ "\n"
					+ "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n"
					+ "    let output_sheet = workbook.getWorksheet(targetSheetName)\n"
					+ "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n"
					+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n"
					+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
					+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
					+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
					+ "    let currentRowIndex = row.getRowIndex()\n"
					+ "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex + 5))).getValue();\n"
					+ "\n" + "\n" + "    return valueInNextRowOfTargetColoumnNam;\n" + "}\n" + "\n"
					+ "function numberToAlphabet(number: number) {\n" + "    let result = \"\";\n"
					+ "    while (number > 0) {\n" + "        let remainder = (number - 1) % 26;\n"
					+ "        result = String.fromCharCode(65 + remainder) + result;\n"
					+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
		}
		
		public static String getScriptForExternalValidationInExcelAtReviewerStep() {

			return "function main(workbook: ExcelScript.Workbook) {\n"
					+ "\n" + "\n"
					+ ""
					+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 2\", \"CLASS *\")\n"

			//		+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'CBAU\", \"External Validation Form 1\", \"Material Type\")\n"
					
	        //         + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
	                 
+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External Validation Form 2\", \"Base Unit of Measure\")\n"
+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'\", \"Plant Data\", \"MRP Type\")\n"
				


				/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
					+ "// Set range J4 on selectedSheet\r\n"
					+ "selectedSheet.getRange(\"J4\").select();"
					
					+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




					+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
					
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
					+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
					+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
					+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
					+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
					+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
					+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +9)).setValue(valueToBePuttedOns);\n"
					+ "\n" + "\n" + "}\n" + "\n" + "\n"
					+ "function numberToAlphabet(number: number) {\n"
					+ "    let result = \"\";\n" + "    while (number > 0) {\n"
					+ "        let remainder = (number - 1) % 26;\n"
					+ "        result = String.fromCharCode(65 + remainder) + result;\n"
					+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
			
			   
		
		}
		
		 public static String enterInCorrectValuesAtSecondStep() {

				return "function main(workbook: ExcelScript.Workbook) {\n"
						+ "\n" + "\n"
						+ ""
					//	+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 1\", \"CLASS *\")\n"

						+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'CBAU\", \"External Validation Form 2\", \"Material Type\")\n"
					//	+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'EA\", \"External Validation Form 1\", \"Base Unit of Measure * \")\n"
						
		              //   + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
		              //   + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'VS\", \"Plant Data\", \"MRP Type * \")\n"
					


					/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
						+ "// Set range J4 on selectedSheet\r\n"
						+ "selectedSheet.getRange(\"J4\").select();"
						
						+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




						+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
						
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
						+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
						+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
						+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
						+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
						+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
						+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +6)).setValue(valueToBePuttedOns);\n"
						+ "\n" + "\n" + "}\n" + "\n" + "\n"
						+ "function numberToAlphabet(number: number) {\n"
						+ "    let result = \"\";\n" + "    while (number > 0) {\n"
						+ "        let remainder = (number - 1) % 26;\n"
						+ "        result = String.fromCharCode(65 + remainder) + result;\n"
						+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
				
				   }

		 
		 public static String enterClassValueAtApproverSteps() {

				return "function main(workbook: ExcelScript.Workbook) {\n"
						+ "\n" + "\n"
						+ ""
						+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 1\", \"CLASS *\")\n"

				//		+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'CBAU\", \"External Validation Form 1\", \"Material Type\")\n"
						
		        //         + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
		                 
	//+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External Validation Form 2\", \"Base Unit of Measure\")\n"
	//+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'\", \"Plant Data\", \"MRP Type\")\n"
					


					/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
						+ "// Set range J4 on selectedSheet\r\n"
						+ "selectedSheet.getRange(\"J4\").select();"
						
						+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




						+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
						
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
						+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
						+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
						+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
						+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
						+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
						+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +6)).setValue(valueToBePuttedOns);\n"
						+ "\n" + "\n" + "}\n" + "\n" + "\n"
						+ "function numberToAlphabet(number: number) {\n"
						+ "    let result = \"\";\n" + "    while (number > 0) {\n"
						+ "        let remainder = (number - 1) % 26;\n"
						+ "        result = String.fromCharCode(65 + remainder) + result;\n"
						+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
				
				   
			
			}
		 
		 public static String getScriptForExternalValidationInExcelAtApproverStep() {

				return "function main(workbook: ExcelScript.Workbook) {\n"
						+ "\n" + "\n"
						+ ""
					//	+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"ABACUS\", \"External Validation Form 2\", \"CLASS *\")\n"

					+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ERSA\", \"External Validation Form 1\", \"Material Type\")\n"
						
		//                + "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'0001\", \"Plant Data\", \"Plant\")\n"
		                 
	+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'EA\", \"External Validation Form 1\", \"Base Unit of Measure * \")\n"
	+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ND\", \"Plant Data\", \"MRP Type * \")\n"
	+ "      fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'L\", \"External Validation Form 1\", \"Volume unit\")\n"
					


					/*	+"let selectedSheet = workbook.getActiveWorksheet();\r\n"
						+ "// Set range J4 on selectedSheet\r\n"
						+ "selectedSheet.getRange(\"J4\").select();"
						
						+ "    fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"\", \"External lookup form\", \"Header lookup\")\n"  */




						+ "\n" + "\n" + "\n" + "\n" + "\n" + "}\n" + "\n" + "\n"  
						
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
						+ "        completeMatch: true,\n" + "        matchCase: false\n" + "    })\n" + "\n"
						+ "    let requiredColoumnIndex = row.getColumnIndex()\n"
						+ "    let coloumnNumberIs = requiredColoumnIndex + 1\n"
						+ "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs);\n"
						+ "    let currentRowIndex = row.getRowIndex()\n" + "\n" + "\n"
						+ "    selectedSheet.getRange((ColoumnCharecter + (currentRowIndex + 2)) + \":\" + (ColoumnCharecter +6)).setValue(valueToBePuttedOns);\n"
						+ "\n" + "\n" + "}\n" + "\n" + "\n"
						+ "function numberToAlphabet(number: number) {\n"
						+ "    let result = \"\";\n" + "    while (number > 0) {\n"
						+ "        let remainder = (number - 1) % 26;\n"
						+ "        result = String.fromCharCode(65 + remainder) + result;\n"
						+ "        number = Math.floor((number - 1) / 26);\n" + "    }\n" + "    return result;\n" + "}";
				
				   
			
			}
		 
		  public static String getScriptForVerifyingValuesInObjectNumber() {

				return "function main(workbook: ExcelScript.Workbook) {\n"
						+ "  getValueFromADifferentSheetAndTargetedColoumn(workbook, \"External Validation Form 1\", \"ObjectNumber\")\n"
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

		
		  
			
}
