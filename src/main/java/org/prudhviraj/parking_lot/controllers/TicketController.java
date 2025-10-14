package org.prudhviraj.parking_lot.controllers;

import org.prudhviraj.parking_lot.dtos.*;
import org.prudhviraj.parking_lot.models.Ticket;
import org.prudhviraj.parking_lot.services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }
    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto requestDto){
        IssueTicketResponseDto issueTicketResponseDto = new IssueTicketResponseDto();
        try{
            Ticket ticket = ticketService.issueTicket(
                    requestDto.getVehicleNumber(),
                    requestDto.getVehicleOwnerName(),
                    requestDto.getVehicleType(),
                    requestDto.getGateId(),
                    requestDto.getOperatorId());
            issueTicketResponseDto.setTicket(ticket);
            issueTicketResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
        }
        catch (Exception e){
            issueTicketResponseDto.setResponseStatus(ResponseStatus.FAILURE);
        }

        return issueTicketResponseDto;
    }
    public DeleteTicketResponseDto deleteTicket(DeleteTicketRequestDto requestDto){
        return null;
    }
}
