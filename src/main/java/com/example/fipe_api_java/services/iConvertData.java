package com.example.fipe_api_java.services;

import java.util.List;

public interface iConvertData {
    <T> T convertData(String data, Class<T> type);

    <T> List<T> convertList(String data, Class<T> type);
}
