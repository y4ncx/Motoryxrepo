package org.y4ncx.domain.ports.out;

import org.y4ncx.domain.model.Moto;
import java.util.List;
import java.util.Optional;

public interface MotoRepository {

    Moto save(Moto moto);

    Optional<Moto> findById(Long id);

    List<Moto> findAll();

    void deleteById(Long id);
}