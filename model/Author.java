package com.libreria_alure.challenge_literatura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Author(
       @JsonAlias("name") String name,
       @JsonAlias("birth_year") String birthYear,
       @JsonAlias("death_year") String deathYear
) {
}
