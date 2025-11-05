package com.desafio.fipe.Fipe.modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FipeModelBrands(
        @JsonProperty("code")
        int modelCode,
        @JsonProperty("name")
        String modelName
) {
}
