package com.Pencil.Pencil.Dto;

public class APIResponseDto {
   private PenDto penDto;
   private PencileDto pencileDto;

    public APIResponseDto(PenDto penDto, PencileDto pencileDto) {
        this.penDto = penDto;
        this.pencileDto = pencileDto;
    }

    public APIResponseDto() {
    }

    public PenDto getPenDto() {
        return penDto;
    }

    public void setPenDto(PenDto penDto) {
        this.penDto = penDto;
    }

    public PencileDto getPencileDto() {
        return pencileDto;
    }

    public void setPencileDto(PencileDto pencileDto) {
        this.pencileDto = pencileDto;
    }
}
