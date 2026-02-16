package hu.robertszujo.seleniumproject;

import com.fasterxml.jackson.databind.ObjectMapper;
import hu.robertszujo.seleniumproject.models.LoanCalculatorModel;

import java.io.File;
import java.util.Map;

public class TestDataLoader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> Map<String, T> loadAllTestData(String fileName, Class<T> testdataClass) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                new File(fileName),
                mapper.getTypeFactory().constructMapType(Map.class, String.class, testdataClass)
        );
    }

    public static <T> T getTestData(String testName, Map<String, T> allTestData) {

        T data = allTestData.get(testName);

        if (data == null) {
            throw new RuntimeException("TestData not found for test: " + testName);
        }

        return data;
    }
}