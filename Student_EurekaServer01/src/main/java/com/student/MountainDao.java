package com.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Component
public class MountainDao {

    @Autowired
    private RestTemplate restTemplate;

    private Map<Long, Mountain> mountains = new HashMap<>();

    public MountainDao() {
        mountains.put(1L, new Mountain(1L, "Everest", 8848));
        mountains.put(2L, new Mountain(2L, "K2", 8611));
        mountains.put(3L, new Mountain(3L, "Kilimanjaro", 5895));
    }

    public Mountain get(Long id) {
        Mountain m = mountains.get(id);
        if (m != null) {
            try {
                // Ribbon vai resolver "service02" pelo Eureka, não precisas de IP/porta
                FirstAscent fa = restTemplate.getForObject("http://service02/" + id, FirstAscent.class);
                if (fa != null) {
                    m.setFirstAscent(fa.getYear() + " - " + fa.getClimber());
                }
            } catch (Exception e) {
                System.out.println("Service02 ainda não respondeu: " + e.getMessage());
            }
        }
        return m;
    }
}