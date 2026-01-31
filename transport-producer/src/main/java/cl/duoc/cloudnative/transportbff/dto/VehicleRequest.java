package cl.duoc.cloudnative.transportbff.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class VehicleRequest {

    @NotBlank
    @Size(max = 20)
    private String plate;

    @NotBlank
    @Size(max = 80)
    private String lineName;

    @NotBlank
    @Size(max = 30)
    private String status;

    private Double latitude;
    private Double longitude;

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getLineName() { return lineName; }
    public void setLineName(String lineName) { this.lineName = lineName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
}
