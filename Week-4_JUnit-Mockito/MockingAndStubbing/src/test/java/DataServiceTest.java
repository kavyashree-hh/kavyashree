import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DataServiceTest {

    @Test
    void testFetchData() {

        // Create mock object
        ExternalApi api = mock(ExternalApi.class);

        // Stub the method
        when(api.getData()).thenReturn("Hello Mockito");

        // Use the mock
        DataService service = new DataService(api);

        // Verify result
        assertEquals("Hello Mockito", service.fetchData());
    }
}