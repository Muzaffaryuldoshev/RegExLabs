import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;
public class test {
    @Test
    public void test1() {
    Pattern p = Pattern.compile("^[a-zA-Z0-9._%+-]+(?!.*\\.{2})@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    assertTrue(p.matcher("muzaffar@gmail.com").matches());
    assertFalse(p.matcher("muzaffar@gmailcom").matches());
    }

}
