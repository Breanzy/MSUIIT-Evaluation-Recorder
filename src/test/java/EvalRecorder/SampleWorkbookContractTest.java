package EvalRecorder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

class SampleWorkbookContractTest {

    private static final Path SAMPLE = Path.of("samples", "anonymized-raw-record.xlsx");

    @Test
    void trackedSampleMatchesTheLegacyRawRecordContract() throws Exception {
        assertTrue(Files.isRegularFile(SAMPLE), "The documented sample workbook must be tracked");

        try (XSSFWorkbook workbook = new XSSFWorkbook(Files.newInputStream(SAMPLE))) {
            var sheet = workbook.getSheet("Sheet1");
            assertNotNull(sheet, "The reader requires a Sheet1 worksheet");
            assertEquals(38, sheet.getLastRowNum(), "The fixture must contain only its 33 course rows after row 6");

            DataFormatter formatter = new DataFormatter();
            for (int rowIndex = 6; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                XSSFRow row = sheet.getRow(rowIndex);
                assertNotNull(row, "Course records must not contain blank rows");

                String courseCode = formatter.formatCellValue(row.getCell(2));
                String grade = formatter.formatCellValue(row.getCell(7));
                assertFalse(courseCode.isBlank(), "Column C must contain a course code");
                assertFalse(grade.isBlank(), "Column H must contain a grade");
                assertTrue(courseCode.matches("[A-Za-z]+\\d+(?:\\.\\d+)?"),
                        "Course codes must be a letter prefix followed by a numeric suffix: " + courseCode);
            }

            assertEquals("GEC101", formatter.formatCellValue(sheet.getRow(6).getCell(2)));
            assertEquals("CPE201", formatter.formatCellValue(sheet.getRow(38).getCell(2)));
            assertEquals("INC", formatter.formatCellValue(sheet.getRow(24).getCell(7)));
        }
    }
}
