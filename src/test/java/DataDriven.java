import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class DataDriven {
    public ArrayList<String> getData(String testcaseName,String SheetName) throws IOException {
            FileInputStream file=new FileInputStream("/Users/dheerajv/Downloads/DemoTestData.xlsx");
            XSSFWorkbook workbook= new XSSFWorkbook(file);
            ArrayList<String> arrayList=new ArrayList<>(); //To store the values present in purchase row.

            int sheet=workbook.getNumberOfSheets();

            for(int i=0;i<sheet;i++){

                if(workbook.getSheetName(i).equalsIgnoreCase(SheetName)){
                    XSSFSheet sheets=workbook.getSheetAt(i);
                    //Identify the TestCase column by scanning the complete first row
                    Iterator<Row> rows =sheets.iterator();
                    Row firstRow=rows.next();
                    Iterator<Cell> cell=firstRow.cellIterator();
                    int k=0; //To count the current indexing of column
                    int column=0; //To store the desired column index
                    while(cell.hasNext()){
                        Cell value=cell.next();
                        if(value.getStringCellValue().equalsIgnoreCase("TestCases")){
                            //we get the desired column
                            column=k;
                        }
                        k++;
                    }

                    //Now column is identified, we have to look for purchase row in that column.
                    while(rows.hasNext()){
                        Row r= rows.next();
                        if(r.getCell(column).getStringCellValue().equalsIgnoreCase(testcaseName)){
                            //When we get our purchase row than we have to store the all store values.
                            Iterator<Cell> cellValues=r.cellIterator();
                            while(cellValues.hasNext()){
                                Cell cell1=cellValues.next();
                                if(cell1.getCellType()== CellType.STRING)
                                {
                                arrayList.add(cell1.getStringCellValue());
                                }
                                else{
                                    arrayList.add(NumberToTextConverter.toText(cell1.getNumericCellValue()));
                                }
                            }
                        }
                    }
                }
            }
        return arrayList;
    }
}
