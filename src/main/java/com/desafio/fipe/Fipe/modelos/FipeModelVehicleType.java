package com.desafio.fipe.Fipe.modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FipeModelVehicleType(
        @JsonProperty("code")
        int brandCode,
        @JsonProperty("name")
        String brandName
) {
}
