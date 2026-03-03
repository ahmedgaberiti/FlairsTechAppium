package org.example.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.models.GeneralStoreTestData;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class JsonDataProvider {

    private static final String GENERAL_STORE_DATA_PATH = "/testdata/general_store_test_data.json";

    @DataProvider(name = "generalStoreData")
    public static Object[][] generalStoreData() throws IOException {
        List<GeneralStoreTestData> data = readTestData();
        Object[][] result = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        return result;
    }

    private static List<GeneralStoreTestData> readTestData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = JsonDataProvider.class.getResourceAsStream(GENERAL_STORE_DATA_PATH)) {
            if (is == null) {
                throw new IllegalStateException("Test data file not found at path: " + GENERAL_STORE_DATA_PATH);
            }
            return mapper.readValue(is, new TypeReference<List<GeneralStoreTestData>>() {});
        }
    }
}

