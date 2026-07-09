package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Analytics> items = new ArrayList<>();
    private long seq = 0;

    public List<Analytics> findAll() {
        return items;
    }

    public Analytics create(String name) {
        Analytics item = new Analytics(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Analytics item) {
        System.out.println("created analytics " + item.getId());
    }
}
