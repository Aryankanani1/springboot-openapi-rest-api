package com.example.API_PRACTICE.response;

import java.util.List;

public class CursorPageResponse<T>{

    private List<T> data;
    private Long nextCursor;
    private Long previousCursor;
    private boolean hashNext;
    private int pageSize;

  public CursorPageResponse()
    {}

    public CursorPageResponse(
            List<T> data,
            Long nextCursor,
            Long previousCursor,
            boolean hashnext,
            int pageSize
    ){
      this.data = data;
      this.nextCursor = nextCursor;
      this.previousCursor = previousCursor;
      this.hashNext = hashnext;
      this.pageSize = pageSize;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public Long getNextCursor() {
        return nextCursor;
    }

    public void setNextCursor(Long nextCursor) {
        this.nextCursor = nextCursor;
    }

    public Long getPreviousCursor() {
        return previousCursor;
    }

    public void setPreviousCursor(Long previousCursor) {
        this.previousCursor = previousCursor;
    }

    public boolean isHashNext() {
        return hashNext;
    }

    public void setHashNext(boolean hashNext) {
        this.hashNext = hashNext;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }


}
