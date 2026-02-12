package br.com.alura.Screenmatch.service;

import java.lang.reflect.GenericArrayType;

public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe);



}