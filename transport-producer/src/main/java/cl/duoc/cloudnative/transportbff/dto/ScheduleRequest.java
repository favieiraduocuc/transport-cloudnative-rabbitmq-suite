package cl.duoc.cloudnative.transportbff.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ScheduleRequest {

    @NotBlank
    @Size(max = 80)
    private String lineName;

    @NotBlank
    @Size(max = 120)
    private String stopName;

    @NotBlank
    @Pattern(
    	    regexp = "^([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d$",
    	    message = "arrivalTime must be HH:mm:ss"
    	)
    	private String arrivalTime;

    public String getLineName() { return lineName; }
    public void setLineName(String lineName) { this.lineName = lineName; }

    public String getStopName() { return stopName; }
    public void setStopName(String stopName) { this.stopName = stopName; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
}
