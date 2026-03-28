package com.example.fipe_api_java.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import com.fasterxml.jackson.databind.type.CollectionType;

public class ConvertData implements iConvertData {
    ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T convertData(String data, Class<T> type) {
        try {
            return mapper.readValue(data, type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public <T> List<T> convertList(String data, Class<T> type) {
        CollectionType list = mapper.getTypeFactory().constructCollectionType(List.class, type);

        try {
            return mapper.readValue(data, list);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
