package cl.duoc.cloudnative.transportbff.service;

import cl.duoc.cloudnative.transportbff.dto.ScheduleRequest;
import cl.duoc.cloudnative.transportbff.entity.Schedule;
import cl.duoc.cloudnative.transportbff.exception.NotFoundException;
import cl.duoc.cloudnative.transportbff.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import cl.duoc.cloudnative.transportbff.messaging.TransportEventPublisher;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleService {

    private final ScheduleRepository repository;
    private final TransportEventPublisher publisher;

    public ScheduleService(ScheduleRepository repository, TransportEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    public List<Schedule> findAll() {
        return repository.findAll();
    }

    public Schedule findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Schedule not found: " + id));
    }

    @Transactional
    public Schedule create(ScheduleRequest req) {
        Schedule s = new Schedule();
        apply(s, req);
        var saved = repository.save(s);
        publisher.publish("CREATED", "Schedule", String.valueOf(saved.getId()), saved);
        return saved;
    }

    @Transactional
    public Schedule update(Long id, ScheduleRequest req) {
        Schedule s = findById(id);
        apply(s, req);
        var saved = repository.save(s);
        publisher.publish("UPDATED", "Schedule", String.valueOf(saved.getId()), saved);
        return saved;
    }

    @Transactional
    public void delete(Long id) {
        Schedule s = findById(id);
        repository.delete(s);
    }

    private void apply(Schedule s, ScheduleRequest req) {
        s.setLineName(req.getLineName());
        s.setStopName(req.getStopName());
        s.setArrivalTime(req.getArrivalTime());
    }
}
