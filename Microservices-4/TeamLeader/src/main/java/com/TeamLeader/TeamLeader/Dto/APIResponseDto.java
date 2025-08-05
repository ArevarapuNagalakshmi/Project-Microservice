package com.TeamLeader.TeamLeader.Dto;

public class APIResponseDto {
    private ManagerDto managerDto;
    private TeamLeadDto teamLeadDto;

    public APIResponseDto(ManagerDto managerDto, TeamLeadDto teamLeadDto) {
        this.managerDto = managerDto;
        this.teamLeadDto = teamLeadDto;
    }

    public APIResponseDto() {
    }

    public ManagerDto getManagerDto() {
        return managerDto;
    }

    public void setManagerDto(ManagerDto managerDto) {
        this.managerDto = managerDto;
    }

    public TeamLeadDto getTeamLeadDto() {
        return teamLeadDto;
    }

    public void setTeamLeadDto(TeamLeadDto teamLeadDto) {
        this.teamLeadDto = teamLeadDto;
    }
}
