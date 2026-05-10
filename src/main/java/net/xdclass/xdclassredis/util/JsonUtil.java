package net.xdclass.xdclassredis.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonUtil {

    private static final Logger LOG = LoggerFactory.getLogger(JsonUtil.class);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtil() {
    }
    /**
     21 -     * 把对象转字符串
     22 -     * @param data
     23 -     * @return
     24 -     */
    public static String objectToJson(Object data) {
        try {
            return MAPPER.writeValueAsString(data);
        } catch (JsonProcessingException e) {
            LOG.error("JSON serialization failed", e);
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }
    }

    /**
     38 -     * json字符串转对象
     39 -     * @param jsonData
     40 -     * @param beanType
     41 -     * @param <T>
     42 -     * @return
     43 -     */
    public static <T> T jsonToPojo(String jsonData, Class<T> beanType) {
        try {
            return MAPPER.readValue(jsonData, beanType);
        } catch (JsonProcessingException e) {
            LOG.error("JSON deserialization failed for type: {}", beanType.getName(), e);
            throw new RuntimeException("Failed to deserialize JSON to " + beanType.getName(), e);
        }
    }

}
