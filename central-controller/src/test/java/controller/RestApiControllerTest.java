package controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RestApiControllerTest {

    private Integer invokeExtractJsonInt(String json, String key) throws Exception {
        Method method = RestApiController.class.getDeclaredMethod(
                "extractJsonInt", String.class, String.class);
        method.setAccessible(true);
        return (Integer) method.invoke(null, json, key);
    }

    private String invokeEscapeJson(String value) throws Exception {
        Method method = RestApiController.class.getDeclaredMethod(
                "escapeJson", String.class);
        method.setAccessible(true);
        return (String) method.invoke(null, value);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{}",
            "{\"destinationFloor\":5}",
            "{\"sourceFloor\":null,\"destinationFloor\":5}",
            "{\"sourceFloor\":\"abc\",\"destinationFloor\":5}"
    })
    void extractJsonIntReturnsNullForMissingOrInvalidField(String payload) throws Exception {
        assertNull(invokeExtractJsonInt(payload, "sourceFloor"));
    }

    @Test
    void extractJsonIntParsesNegativeAndValidFloors() throws Exception {
        assertEquals(-1, invokeExtractJsonInt("{\"sourceFloor\":-1,\"destinationFloor\":5}", "sourceFloor"));
        assertEquals(9, invokeExtractJsonInt("{\"sourceFloor\":0,\"destinationFloor\":9}", "destinationFloor"));
    }

    @Test
    void escapeJsonHandlesQuotesAndNewlines() throws Exception {
        assertEquals("a\\\"b\\\\c\\nd", invokeEscapeJson("a\"b\\c\nd"));
    }
}