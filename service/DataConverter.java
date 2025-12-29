package com.libreria_alure.challenge_literatura.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.libreria_alure.challenge_literatura.model.Book;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DataConverter implements IConverter {
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> classType) {

        try {
            return mapper.readValue(json, classType);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> List<T> getDataList(String json, Class<T> classType) {
        try {
            JsonNode node = mapper.readTree(json);
            if (node.isArray()) {
                return mapper.readValue(json,
                        mapper.getTypeFactory().constructCollectionType(List.class, classType));
            } else if (node.isObject()) {
                T single = mapper.treeToValue(node, classType);
                return Collections.singletonList(Objects.requireNonNull(single));
            } else {
                return Collections.emptyList();
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
