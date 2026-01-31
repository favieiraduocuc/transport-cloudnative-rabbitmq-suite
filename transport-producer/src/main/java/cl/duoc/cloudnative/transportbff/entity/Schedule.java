package cl.duoc.cloudnative.transportbff.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TP_SCHEDULE")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "LINE_NAME", nullable = false, length = 80)
    private String lineName;

    @Column(name = "STOP_NAME", nullable = false, length = 120)
    private String stopName;

    /**
     * Hora llegada en formato HH:mm:ss (simple para Oracle + demo)
     */
    @Column(name = "ARRIVAL_TIME", nullable = false, length = 8)
    private String arrivalTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLineName() { return lineName; }
    public void setLineName(String lineName) { this.lineName = lineName; }

    public String getStopName() { return stopName; }
    public void setStopName(String stopName) { this.stopName = stopName; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
}
