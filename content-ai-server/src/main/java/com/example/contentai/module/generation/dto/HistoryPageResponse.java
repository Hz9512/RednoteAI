package com.example.contentai.module.generation.dto;

import java.util.List;

public class HistoryPageResponse {

    private long total;
    private List<HistoryRecord> records;

    public HistoryPageResponse(long total, List<HistoryRecord> records) {
        this.total = total;
        this.records = records;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public List<HistoryRecord> getRecords() {
        return records;
    }

    public void setRecords(List<HistoryRecord> records) {
        this.records = records;
    }
}
