package com.libreria_alure.challenge_literatura.service;

import java.util.List;

public interface IConverter {
    <T> T getData(String json, Class<T> classType);
    <T> List<T> getDataList(String json, Class<T> classType);
}
