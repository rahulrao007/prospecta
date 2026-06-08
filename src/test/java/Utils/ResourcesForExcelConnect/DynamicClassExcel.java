package Utils.ResourcesForExcelConnect;

public class DynamicClassExcel {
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

    public static String getScriptToVerifyValuesFilledByUser() {

        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"Material Type * \")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"Price * \")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"Material Class\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"Excel Automation\")\n" +
                "    getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Class Type Excel\", \"Material Description\")\n" +
                "\n" +
                "}\n" +
                "function getValueFromADifferentSheetAndTargetedColoumn(workbook: ExcelScript.Workbook, targetSheetName: String, targetColoumnInTargetSheet: String) {\n" +
                "    let output_sheet = workbook.getWorksheet(targetSheetName) \n" +
                "    let row = output_sheet.getUsedRange().find(targetColoumnInTargetSheet, {\n" +
                "    \n" +
                "                completeMatch: true,     matchCase: false   }) \n" +
                "    let requiredColoumnIndex = row.getColumnIndex() \n" +
                "    let coloumnNumberIs = requiredColoumnIndex + 1\n" +
                "    let ColoumnCharecter = numberToAlphabet(coloumnNumberIs); \n" +
                "    let currentRowIndex = row.getRowIndex() \n" +
                "   //make it parameterise.\n" +
                "    for(let k=0;k<5;k++){\n" +
                "    let valueInNextRowOfTargetColoumnNam = output_sheet.getRange(ColoumnCharecter + ((currentRowIndex +k+ 4))).getValue();\n" +
                "    console.log(targetColoumnInTargetSheet + \" : \" + valueInNextRowOfTargetColoumnNam);\n" +
                "    }\n" +
                "}\n" +
                "function numberToAlphabet(number: number) {\n" +
                "    let result = \"\";\n" +
                "    while (number > 0) {\n" +
                "        let remainder = (number - 1) % 26;\n" +
                "        result = String.fromCharCode(65 + remainder) + result;\n" +
                "        number = Math.floor((number - 1) / 26);\n" +
                "    } return result;\n" +
                "}";
    }

    public static String getScriptForAttributeAtNextUser(String recordNumber) {
        return "function main(workbook: ExcelScript.Workbook) {\r\n"
                + "    let searchText = \""+recordNumber+"\"; // Replace with the text you want to search for\r\n"
                + "    let numCells = 4; // Number of next cells to retrieve\r\n"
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
                + "                for (let k = 1; k <= numCells; k++) {\r\n"
                + "                    if (j + k < numCols) { // Check if next cell is within range\r\n"
                + "                        let nextCellValue = usedRange.getCell(i, j + k).getValue();\r\n"
                + "\r\n"
                + "                        fullRowString += nextCellValue + \" \"\r\n"
                + "\r\n"
                + "\r\n"
                + "                        nextCellValues.push(nextCellValue);\r\n"
                + "                    }\r\n"
                + "\r\n"
                + "                }\r\n"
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
    
    
    public static  String getAttributesValues(){ 
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                "        // Get the range of data in the column to search\\r\\n\"\n" +
                "        let usedRange = activeWorksheet.getUsedRange();\n" +
                "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                "        // Get the values of the cells in the column\\r\\n\"\n" +
                "        let columnValues = columnRange.getValues();\n" +
                "        // Traverse through the column values\\r\\n\"\n" +
                "        for (let i = 0; i < columnValues.length; i++) {\n" +
                "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                "    \n" +
                "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                "    \n" +
                "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                "            if (cellValue === \"CERTIFICATION/STANDARD--CERTIFICATION/STANDARD\") {\n" +
                "                // If match found, update the value in the next column-wise cell\\r\\n\"\n" +
                "               cellToUpdate.setValue(\"TT\"); \n" +
                "              cellToUpdateUom.setValue(\"NN\");\n" +
                "        } else if (cellValue === \"NUMBER OF ROWS--NUMBER OF ROWS\") {\n" +
                "                cellToUpdate.setValue(\"12345678911\");   \n" +
                "               cellToUpdateUom.setValue(\"G\");\n" +
                "            } else if (cellValue === \"TYPES--TYPES\"){ \n" +
                "                cellToUpdate.setValue(\"12\");\n" +
                "                            cellToUpdateUom.setValue(\"KG\");\n" +
                "          } else if (cellValue === \"DIMENSIONS--DIMENSIONS\"){ \n" +
                "                cellToUpdate.setValue(\"'01\");        \n" +
                "                    cellToUpdateUom.setValue(\"NN\");\n" +
                "      } else if (cellValue === \"ADDITIONAL FEATURES--ADDITIONAL FEATURES\") {\n" +
                "               cellToUpdate.setValue(\"\");         \n" +
                "                  cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"NUMBER OF DECKS--NUMBER OF DECKS\") {\n" +
                "               cellToUpdate.setValue(\"abc\");    cellToUpdateUom.setValue(\"\");\n" +
                "         } else if (cellValue === \"DATE--DATE\") {\n" +
                "                cellToUpdate.setValue(\"'22.01.2024\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"HAZARD CLASS--HAZARD CLASS\") {\n" +
                "            cellToUpdate.setValue(\"'AB\");        \n" +
                "               cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"numeric value--NUMERIC VALUE\") {\n" +
                "                cellToUpdate.setValue(\"'a\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"text value--TEXT VALUE\") {\n" +
                "                cellToUpdate.setValue(\"TESTTESTTEST\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"qwert--QWERT\") {\n" +
                "                cellToUpdate.setValue(\"\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            }\n" +
                "            }\n" +
                "           }";
    }


    public static  String getAttributesValues_1(){
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                "        // Get the range of data in the column to search\\r\\n\"\n" +
                "        let usedRange = activeWorksheet.getUsedRange();\n" +
                "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                "        // Get the values of the cells in the column\\r\\n\"\n" +
                "        let columnValues = columnRange.getValues();\n" +
                "        // Traverse through the column values\\r\\n\"\n" +
                "        for (let i = 0; i < columnValues.length; i++) {\n" +
                "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                "    \n" +
                "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                "    \n" +
                "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                "            if (cellValue === \"CERTIFICATION/STANDARD--CERTIFICATION/STANDARD\") {\n" +
                "                // If match found, update the value in the next column-wise cell\\r\\n\"\n" +
                "               cellToUpdate.setValue(\"TT\"); \n" +
                "              cellToUpdateUom.setValue(\"MM\");\n" +
                "        } else if (cellValue === \"NUMBER OF ROWS--NUMBER OF ROWS\") {\n" +
                "                cellToUpdate.setValue(\"123\");   \n" +
                "               cellToUpdateUom.setValue(\"G\");\n" +
                "            }else if (cellValue === \"ADDITIONAL FEATURES--ADDITIONAL FEATURES\") {\n" +
                "               cellToUpdate.setValue(\"'01\");         \n" +
                "                  cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"NUMBER OF DECKS--NUMBER OF DECKS\") {\n" +
                "               cellToUpdate.setValue(\"1\");    cellToUpdateUom.setValue(\"\");\n" +
                "         }  else if (cellValue === \"numeric value--NUMERIC VALUE\") {\n" +
                "                cellToUpdate.setValue(\"12\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"text value--TEXT VALUE\") {\n" +
                "                cellToUpdate.setValue(\"TEST\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"qwert--QWERT\") {\n" +
                "                cellToUpdate.setValue(\"1\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"DIMENSIONS--DIMENSIONS\"){ \n" +
                "                cellToUpdate.setValue(\"'01\");        \n" +
                "                    cellToUpdateUom.setValue(\"\");\n" +
                "      } \n" +
                "            }\n" +
                "           }";
    }

    public static String getBundleIdAfterSubmissionByIni() {
        // TODO Auto-generated method stub
        return "function main(workbook: ExcelScript.Workbook) {\n" + "\n"
                + "    let controlData = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ControlData\")\n"
                + "    let objectNumberOfLastCell = getValueFromADifferentSheetAndTargetedColoumn(workbook, \"Material Initiator for class\", \"ObjectNumber\")\n"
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


    public static String getAttributesValues_2() {
      
            return "function main(workbook: ExcelScript.Workbook) {\n" +
                    "\n" +
                    "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                    "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                    "        // Get the range of data in the column to search\\r\\n\"\n" +
                    "        let usedRange = activeWorksheet.getUsedRange();\n" +
                    "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                    "        // Get the values of the cells in the column\\r\\n\"\n" +
                    "        let columnValues = columnRange.getValues();\n" +
                    "        // Traverse through the column values\\r\\n\"\n" +
                    "        for (let i = 0; i < columnValues.length; i++) {\n" +
                    "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                    "    \n" +
                    "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                    "    \n" +
                    "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                    "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                    "            if (cellValue === \"DATE--DATE\") {\n" +
                    "                // If match found, update the value in the next column-wise cell\\r\\n\"\n" +
                    "               cellToUpdate.setValue(\"'04.03.2024\"); \n" +
                    "              cellToUpdateUom.setValue(\"\");\n" +
                    "        } else if (cellValue === \"TYPES--TYPES\") {\n" +
                    "                cellToUpdate.setValue(\"12\");   \n" +
                    "               cellToUpdateUom.setValue(\"MG\");\n" +
                    "            } \n" +
                    "            }\n" +
                    "           }";
        }

    public static String getScriptForMaterialClass() {
        return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n" + "\r\n" + "\r\n"
                + "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'ABACUS;qwerty;BRG\", \"Class Type Excel\", \"Material Class\")\r\n"
                + "\r\n" + "}\r\n" + "\r\n" + "\r\n"
                + "function fillValuesInDifferentWorksheetInParticularColoumnWithLoop(workbook: ExcelScript.Workbook, valueToBePuttedOns: String, targetSheetName: String, targetColoumnInDifferentSheet: String) {\r\n"
                + "\r\n" + "    let output_sheet = workbook.getWorksheet(targetSheetName)\r\n"
                + "    let selectedSheet = output_sheet;\r\n" + "\r\n" + "    for (let i = 1; i <= 5; i++) {\r\n"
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

    public static String getAttributesValues_3() {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                "        // Get the range of data in the column to search\\r\\n\"\n" +
                "        let usedRange = activeWorksheet.getUsedRange();\n" +
                "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                "        // Get the values of the cells in the column\\r\\n\"\n" +
                "        let columnValues = columnRange.getValues();\n" +
                "        // Traverse through the column values\\r\\n\"\n" +
                "        for (let i = 0; i < columnValues.length; i++) {\n" +
                "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                "    \n" +
                "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                "    \n" +
                "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                "            if (cellValue === \"WIDTH--WIDTH_31171504\") {\n" +
                "               cellToUpdate.setValue(\"12\"); \n" +
                "              cellToUpdateUom.setValue(\"\");\n" +
                "        } else if (cellValue === \"TYPE--TYPE\") {\n" +
                "                cellToUpdate.setValue(\"13\");   \n" +
                "               cellToUpdateUom.setValue(\"MG\");\n" +
                "            } else if (cellValue === \"OUTER DIAMETER--OUTERDIAMETER\") {\n" +
                "                cellToUpdate.setValue(\"14\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } \n" +
                "            }\n" +
                "           }";
    }

    public static String getAttributesValues_4() {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                "        // Get the range of data in the column to search\\r\\n\"\n" +
                "        let usedRange = activeWorksheet.getUsedRange();\n" +
                "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                "        // Get the values of the cells in the column\\r\\n\"\n" +
                "        let columnValues = columnRange.getValues();\n" +
                "        // Traverse through the column values\\r\\n\"\n" +
                "        for (let i = 0; i < columnValues.length; i++) {\n" +
                "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                "    \n" +
                "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                "    \n" +
                "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                "            if (cellValue === \"NUMBER OF ROWS--NUMBER OF ROWS\") {\n" +
                "               cellToUpdate.setValue(\"26\"); \n" +
                "              cellToUpdateUom.setValue(\"\");\n" +
                "        } \n" +
                "            }\n" +
                "           }";
    }


    public static String getScriptForDynamicExelFlowHeaderFields_771() {
        return "function main(workbook: ExcelScript.Workbook) {\r\n" + "  \r\n" + "\r\n"
                + "\r\n"
                + "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"test\", \"Class Type Excel\", \"Material Description\")\r\n"
                + "\r\n"
                + "fillValuesInDifferentWorksheetInParticularColoumnWithRange(workbook, \"'03\", \"Class Type Excel\", \"Excel Automation\")\r\n"
                + "\r\n"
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

    public static String getAttributesValues_5() {
        return "function main(workbook: ExcelScript.Workbook) {\n" +
                "\n" +
                "       let activeWorksheet = workbook.getActiveWorksheet();\n" +
                "        let columnToSearch = 4; // Column A\\r\\n\" + \"\\r\\n\"\n" +
                "        // Get the range of data in the column to search\\r\\n\"\n" +
                "        let usedRange = activeWorksheet.getUsedRange();\n" +
                "        let columnRange = usedRange.getColumn(columnToSearch);\n" +
                "        // Get the values of the cells in the column\\r\\n\"\n" +
                "        let columnValues = columnRange.getValues();\n" +
                "        // Traverse through the column values\\r\\n\"\n" +
                "        for (let i = 0; i < columnValues.length; i++) {\n" +
                "            let cellValue = columnValues[i][0]; // Values are 2D array, so accessing the first element\\r\\n\"\n" +
                "    \n" +
                "         let cellToUpdate = activeWorksheet.getRangeByIndexes(i, columnToSearch+ 1, 1, 1); // Offset by 1 column\\r\\n\"\n" +
                "    \n" +
                "            let cellToUpdateUom = activeWorksheet.getRangeByIndexes(i, columnToSearch + 2, 1, 1);\n" +
                "            // Check if the cell value matches the provided string\\r\\n\"\n" +
                "            if (cellValue === \"HAZARD CLASS--HAZARD CLASS\") {\n" +
                "               cellToUpdate.setValue(\"'ST\"); \n" +
                "              cellToUpdateUom.setValue(\"\");\n" +
                "        } else if (cellValue === \"DIMENSIONS--DIMENSIONS\") {\n" +
                "                cellToUpdate.setValue(\"'02\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            }  else if (cellValue === \"FRAME MATERIAL--FRAME MATERIAL\") {\n" +
                "                cellToUpdate.setValue(\"'CLASSIC\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"ADDITIONAL FEATURES--ADDITIONAL FEATURES\") {\n" +
                "                cellToUpdate.setValue(\"02\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"qwert--QWERT\") {\n" +
                "                cellToUpdate.setValue(\"02\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            } else if (cellValue === \"qwert--QWERT\") {\n" +
                "                cellToUpdate.setValue(\"2\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            }" +
                " else if (cellValue === \"OUTER DIAMETER--OUTERDIAMETER\") {\n" +
                "                cellToUpdate.setValue(\"16\");\n" +
                "                cellToUpdateUom.setValue(\"\");\n" +
                "            }\n" +
                "            }\n" +
                "           }";
    }


}
