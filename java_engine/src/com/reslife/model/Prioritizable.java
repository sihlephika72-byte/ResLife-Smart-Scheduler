package com.reslife.model;

public interface Prioritizable {
    int calculateUrgencyScore();
    String getUrgencyLabel();
}