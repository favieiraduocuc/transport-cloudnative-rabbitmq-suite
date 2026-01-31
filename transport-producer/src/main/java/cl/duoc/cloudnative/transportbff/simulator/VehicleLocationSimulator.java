package cl.duoc.cloudnative.transportbff.simulator;

import cl.duoc.cloudnative.transportbff.entity.Vehicle;
import cl.duoc.cloudnative.transportbff.messaging.TransportEventPublisher;
import cl.duoc.cloudnative.transportbff.repository.VehicleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class VehicleLocationSimulator {

    private final VehicleRepository repository;
    private final TransportEventPublisher publisher;

    private final AtomicInteger step = new AtomicInteger(0);

    // Ruta simulada
    private final List<double[]> route = List.of(
            new double[]{-33.4569, -70.6483},
            new double[]{-33.4560, -70.6460},
            new double[]{-33.4550, -70.6435},
            new double[]{-33.4540, -70.6410},
            new double[]{-33.4530, -70.6385}
    );

    public VehicleLocationSimulator(VehicleRepository repository,
                                    TransportEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    /**
     * Cada 10 segundos mueve el bus al siguiente punto
     */
    @Scheduled(fixedRate = 10_000)
    @Transactional
    public void simulateMovement() {

        List<Vehicle> vehicles = repository.findAll();
        if (vehicles.isEmpty()) return;

        int index = step.getAndIncrement() % route.size();
        double[] point = route.get(index);

        for (Vehicle v : vehicles) {
            v.setLatitude(point[0]);
            v.setLongitude(point[1]);

            repository.save(v);

            publisher.publish(
            	    "LOCATION_UPDATED",
            	    "Vehicle",
            	    v.getId().toString(),
            	    v
            	);

        }
    }
}
