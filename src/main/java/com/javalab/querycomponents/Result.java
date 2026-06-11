package com.javalab.querycomponents;

import java.util.Map;
import java.util.HashMap;

public class Result {

    private Map<String, String> sort;
    private int limit;

    public Result() {
        sort = new HashMap<String, String>();
        limit = 10; // default result count
    }

    public Map<String, String> getSort() {
        return sort;
    }

    public void addSortCondition(String field, String order) {
        this.sort.put(field, order);
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

}
