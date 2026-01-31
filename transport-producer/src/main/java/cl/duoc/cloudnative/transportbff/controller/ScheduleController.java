package cl.duoc.cloudnative.transportbff.controller;

import cl.duoc.cloudnative.transportbff.dto.ScheduleRequest;
import cl.duoc.cloudnative.transportbff.entity.Schedule;
import cl.duoc.cloudnative.transportbff.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Schedule> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Schedule get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Schedule create(@Valid @RequestBody ScheduleRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public Schedule update(@PathVariable Long id, @Valid @RequestBody ScheduleRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
