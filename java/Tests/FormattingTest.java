package Tests;

import org.apache.poi.ss.usermodel.*;
import org.junit.Test;
import dom.gantt.Formatting;
import static org.junit.Assert.*;

public class FormattingTest {

    @Test
    public void testCreateAndSaveNewStyle() {
        String testFilePath = "test.xlsx";
        Formatting formatting = new Formatting(testFilePath);
        String newStyleName = "CustomStyle";

        CellStyle customStyle = formatting.createCustomStyle(
                "Calibri",
                (short) 12,
                true,
                false,
                false,
                HorizontalAlignment.RIGHT,
                IndexedColors.LIGHT_GREEN
        );

        formatting.addCustomStyle(newStyleName, customStyle);
        CellStyle retrievedStyle = formatting.getStyle(newStyleName);

        assertNotNull("new style not saved", retrievedStyle);
        assertEquals("saved style is not same with the prototype", customStyle, retrievedStyle);

        Font retrievedFont = formatting.getWorkbook().getFontAt(retrievedStyle.getFontIndex());
        assertEquals("not correct font", "Calibri", retrievedFont.getFontName());
        assertEquals("the height of the font is not correct", (short) 12, retrievedFont.getFontHeightInPoints());
        assertTrue("style not bold", retrievedFont.getBold());
        assertEquals(IndexedColors.LIGHT_GREEN.getIndex(), retrievedFont.getColor());
    }
}