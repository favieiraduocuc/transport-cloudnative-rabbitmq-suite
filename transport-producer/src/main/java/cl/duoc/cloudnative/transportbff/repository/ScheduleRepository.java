package cl.duoc.cloudnative.transportbff.repository;

import cl.duoc.cloudnative.transportbff.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}
