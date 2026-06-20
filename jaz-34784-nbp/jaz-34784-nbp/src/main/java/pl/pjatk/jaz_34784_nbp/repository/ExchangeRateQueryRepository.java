package pl.pjatk.jaz_34784_nbp.repository;

import pl.pjatk.jaz_34784_nbp.model.ExchangeRateQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExchangeRateQueryRepository extends JpaRepository<ExchangeRateQuery, Long> {
}