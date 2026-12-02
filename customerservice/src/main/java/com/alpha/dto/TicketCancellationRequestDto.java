package com.alpha.dto;


import java.util.List;

public class TicketCancellationRequestDto {

    private long showId;
    private List<String> seats;

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

    public List<String> getSeats() {
        return seats;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }
}
