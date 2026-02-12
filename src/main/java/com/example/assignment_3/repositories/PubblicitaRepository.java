package com.example.assignment_3.repositories;

import com.example.assignment_3.entities.Impianto;
import com.example.assignment_3.entities.Pubblicita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PubblicitaRepository extends JpaRepository<Pubblicita, Long> {
    @Query("Select pu\n" +
            "From Pubblicita pu, Contiene c, Palinsesto pa, Impianto i\n" +
            "where i.idimpianto=:idimpianto AND pu.idpubblicita != :idpubblicita AND pu.idpubblicita=c.pubblicita.idpubblicita AND c.palinsesto.idpalinsesto=pa.idpalinsesto AND pa.idpalinsesto=i.palinsesto.idpalinsesto\n")
    List<Pubblicita> findPubblicitaByIdPubblicitaAndIdImpianto(@Param("idpubblicita") Long idpubblicita, @Param("idimpianto") Integer idimpianto);
}
