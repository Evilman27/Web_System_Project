package com.example.assignment_3.repositories;

import com.example.assignment_3.entities.Impianto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.List;

public interface ImpiantoRepository extends JpaRepository<Impianto, Integer> {

    @Query("Select i\n" +
            "From Pubblicita pu, Contiene c, Palinsesto pa, Impianto i\n" +
            "where pu.idpubblicita=:idpubblicita AND pu.idpubblicita=c.pubblicita.idpubblicita AND c.palinsesto.idpalinsesto=pa.idpalinsesto AND pa.idpalinsesto=i.palinsesto.idpalinsesto")
    List<Impianto> findImpiantiByIdPubblicita(@Param("idpubblicita") Long idpubblicita);

    @Query("SELECT COUNT(s.idsegnalazione) AS count FROM Segnalazione s WHERE s.impianto.idimpianto=:idimpianto AND s.timestamp BETWEEN :from AND :to")
    int countSegnalazioniByImpiantoTimeBetween(@Param("idimpianto") Integer idimpianto, @Param("from") Timestamp from, @Param("to") Timestamp to);
}