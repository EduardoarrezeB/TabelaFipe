package com.desafio.fipe.Fipe.services;

import java.util.List;

public interface IDataConverted {
    <T> T gettingData(String json, Class<T> classe);
    <T> List<T> gettingList(String json, Class<T> classe);
}
