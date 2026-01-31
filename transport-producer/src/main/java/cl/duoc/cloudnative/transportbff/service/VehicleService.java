package cl.duoc.cloudnative.transportbff.service;

import cl.duoc.cloudnative.transportbff.dto.VehicleRequest;
import cl.duoc.cloudnative.transportbff.entity.Vehicle;
import cl.duoc.cloudnative.transportbff.exception.BadRequestException;
import cl.duoc.cloudnative.transportbff.exception.NotFoundException;
import cl.duoc.cloudnative.transportbff.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import cl.duoc.cloudnative.transportbff.messaging.TransportEventPublisher;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;
    private final TransportEventPublisher publisher;

    public VehicleService(VehicleRepository repository, TransportEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    public List<Vehicle> findAll() {
        return repository.findAll();
    }

    public Vehicle findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Vehicle not found: " + id));
    }

    @Transactional
    public Vehicle create(VehicleRequest req) {
        if (repository.existsByPlate(req.getPlate())) {
            throw new BadRequestException("Plate already exists: " + req.getPlate());
        }
        Vehicle v = new Vehicle();
        apply(v, req);
        var saved = repository.save(v);
        publisher.publish("CREATED", "Vehicle", String.valueOf(saved.getId()), saved);
        return saved;
    }

    @Transactional
    public Vehicle update(Long id, VehicleRequest req) {
        Vehicle v = findById(id);
        // si cambian la patente, validar unique
        if (!v.getPlate().equalsIgnoreCase(req.getPlate()) && repository.existsByPlate(req.getPlate())) {
            throw new BadRequestException("Plate already exists: " + req.getPlate());
        }
        apply(v, req);
        var saved = repository.save(v);
        publisher.publish("UPDATED", "Vehicle", String.valueOf(saved.getId()), saved);
        return saved;
    }

    @Transactional
    public void delete(Long id) {
        Vehicle v = findById(id);
        repository.delete(v);
    }

    private void apply(Vehicle v, VehicleRequest req) {
        v.setPlate(req.getPlate());
        v.setLineName(req.getLineName());
        v.setStatus(req.getStatus());
        v.setLatitude(req.getLatitude());
        v.setLongitude(req.getLongitude());
    }
}
