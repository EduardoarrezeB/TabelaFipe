package com.desafio.fipe.Fipe.modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FipeBrandModels(
        @JsonProperty("code")
        String modelCode,
        @JsonProperty("name")
        String modelType
) {
}
