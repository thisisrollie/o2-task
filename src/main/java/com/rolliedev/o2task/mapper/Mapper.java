package com.rolliedev.o2task.mapper;

public interface Mapper<F, T> {

    T map(F from);
}
