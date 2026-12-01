package br.com.etec.BoasPraticas.repository;

import br.com.etec.BoasPraticas.model.Conceito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConceitoRepository extends JpaRepository<Conceito, Long> {
}
