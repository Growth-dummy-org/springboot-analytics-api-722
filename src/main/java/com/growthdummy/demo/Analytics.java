package com.growthdummy.demo;

public class Analytics {
    private Long id;
    private String name;
    private String archived;

    public Analytics() {
    }

    public Analytics(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getArchived() {
        return archived;
    }

    public void setArchived(String archived) {
        this.archived = archived;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
