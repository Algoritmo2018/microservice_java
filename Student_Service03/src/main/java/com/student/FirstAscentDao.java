package com.student;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class FirstAscentDao {
    private Map<Long, FirstAscent> data = new HashMap<>();

    public FirstAscentDao() {
        data.put(1L, new FirstAscent(1L, "9999", "Edmund Hillary"));
        data.put(2L, new FirstAscent(2L, "9999", "Achille Compagnoni"));
        data.put(3L, new FirstAscent(3L, "9999", "Hans Meyer"));
    }

    public FirstAscent get(Long id) {
        return data.get(id);
    }
}