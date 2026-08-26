package EvalRecorder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

class TemplateResourceTest {

    @Test
    void packagedTemplateHasExpectedEvaluationLayout() throws Exception {
        try (InputStream template = EvalRecorder.class.getResourceAsStream(
                "/templates/evaluation-template.xlsx")) {
            assertNotNull(template, "The evaluation template must be packaged as a classpath resource");

            try (XSSFWorkbook workbook = new XSSFWorkbook(template)) {
                assertNotNull(workbook.getSheet("Sheet1"));
                assertEquals(1, workbook.getNumberOfSheets());
                assertTrue(workbook.getSheet("Sheet1").getLastRowNum() >= 75);
            }
        }
    }
}
