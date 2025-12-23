package com.example.movieInfo.mapper;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class MapperUtils {
    public <T, R> Set<R> mapSet(Set<T> source, Function<T, R> mapper) {
        return source.stream().map(mapper).collect(Collectors.toSet());
    }

    public <T, R> List<R> mapList(List<T> source, Function<T, R> mapper) {
        return source.stream().map(mapper).collect(Collectors.toList());
    }
}

