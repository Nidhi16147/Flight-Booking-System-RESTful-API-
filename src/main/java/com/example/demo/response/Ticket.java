package com.example.demo.response;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Ticket {

    private Integer ticketId;
    private String from;
    private String to;
    private Integer trainNum;
    private BigDecimal ticketCost;
    private String ticketStatus;

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public Integer getTrainNum() {
        return trainNum;
    }

    public void setTrainNum(Integer trainNum) {
        this.trainNum = trainNum;
    }

    public BigDecimal getTicketCost() {
        return ticketCost;
    }

    public void setTicketCost(BigDecimal ticketCost) {
        if (ticketCost == null || ticketCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Ticket cost must be a positive value.");
        }
        this.ticketCost = ticketCost;
    }

    public String getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(String ticketStatus) {
        if (ticketStatus == null || ticketStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket status cannot be null or empty.");
        }
        this.ticketStatus = ticketStatus;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", trainNum=" + trainNum +
                ", ticketCost=" + ticketCost +
                ", ticketStatus='" + ticketStatus + '\'' +
                '}';
    }
}
