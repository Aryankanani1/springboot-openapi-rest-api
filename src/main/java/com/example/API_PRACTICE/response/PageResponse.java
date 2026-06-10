package com.example.API_PRACTICE.response;
import java.util.List;
public class PageResponse<T> {

    private List<T> campaigns;      // Data
    private int currentPage;        // Page client requested
    private int totalPages;         // Total pages
    private long totalElements;     // Total records
    private int pageSize;           // Size per page
    private boolean isFirst;        // First page?
    private boolean isLast;         // Last page?
    private boolean hasNext;        // Has next page?
    private boolean hasPrevious;    // Has previous page?

    // ─────────────────────────────────
    // Constructor
    // ─────────────────────────────────
    public PageResponse() {}

    public PageResponse(
            List<T> campaigns,
            int currentPage,
            int totalPages,
            long totalElements,
            int pageSize,
            boolean isFirst,
            boolean isLast,
            boolean hasNext,
            boolean hasPrevious) {

        this.campaigns      = campaigns;
        this.currentPage    = currentPage;
        this.totalPages     = totalPages;
        this.totalElements  = totalElements;
        this.pageSize       = pageSize;
        this.isFirst        = isFirst;
        this.isLast         = isLast;
        this.hasNext        = hasNext;
        this.hasPrevious    = hasPrevious;
    }

    // ─────────────────────────────────
    // Getters & Setters
    // ─────────────────────────────────
    public List<T> getCampaigns() { return campaigns; }
    public void setCampaigns(List<T> campaigns) { this.campaigns = campaigns; }

    public int getCurrentPage() { return currentPage; }
    public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }

    public long getTotalElements() { return totalElements; }
    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }

    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }

    public boolean isFirst() { return isFirst; }
    public void setFirst(boolean first) { isFirst = first; }

    public boolean isLast() { return isLast; }
    public void setLast(boolean last) { isLast = last; }

    public boolean isHasNext() { return hasNext; }
    public void setHasNext(boolean hasNext) { this.hasNext = hasNext; }

    public boolean isHasPrevious() { return hasPrevious; }
    public void setHasPrevious(boolean hasPrevious) { this.hasPrevious = hasPrevious; }
}
