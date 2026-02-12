package com.example.assignment_3.controllers;
import com.example.assignment_3.entities.Impianto;
import com.example.assignment_3.entities.Pubblicita;
import com.example.assignment_3.entities.Report;
import com.example.assignment_3.repositories.ImpiantoRepository;
import com.example.assignment_3.repositories.PubblicitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ReportController {

    @Autowired
    private PubblicitaRepository pubblicitaRepository;

    @Autowired
    private ImpiantoRepository impiantoRepository;

    @GetMapping("/report")
    public String getPubblicita(Model model){
        List<Pubblicita> pubblicita = pubblicitaRepository.findAll();
        model.addAttribute("pubblicita", pubblicita);
        model.addAttribute("currentUri", "report");
        return "report";
    }

    @PostMapping("/report")
    public String getDailyReport(@RequestParam Long idPubblicita, @RequestParam int intervalloTemporale, Model model) {
        //Abitanti di Palermo 2024
        int abitanti = 628165;
        List<Report> reports = new ArrayList<>();
        Pubblicita pubblicita = pubblicitaRepository.findById(idPubblicita).orElse(null);
        if(pubblicita == null){
            return "error";
        }
        List<Impianto> impiantiOfPubblicita = impiantoRepository.findImpiantiByIdPubblicita(idPubblicita);

        LocalDate startDate = LocalDate.now().minusDays(intervalloTemporale);
        LocalDate endDate = LocalDate.now().minusDays(1);


        // Imposta i timestamp per l'inizio e la fine del giorno di ieri
        LocalDateTime startOfDay = startDate.atStartOfDay();
        LocalDateTime endOfDay = endDate.atTime(23, 59, 59);

        // Converti LocalDateTime in Timestamp
        Timestamp startTimestamp = Timestamp.valueOf(startOfDay);
        Timestamp endTimestamp = Timestamp.valueOf(endOfDay);

        int totalImpressions=0;
        int totalApparitions=0;
        for (Impianto i : impiantiOfPubblicita) {
            //Ottengo tutte le segnalazioni arrivate da un impianto in un intervallo di tempo
            int segnalazioniCount = impiantoRepository.countSegnalazioniByImpiantoTimeBetween(i.getIdImpianto(), startTimestamp, endTimestamp);
            System.out.println("Segnalazioni:" + segnalazioniCount);

            //Essendo che una segnalazione arriva ogni 2 minuti,
            // se moltiplico le segnalazioni arrivate ad un impianto per 2,
            // ottengo i minuti per cui quell'impianto è stato attivo

            int totalShowingTime = segnalazioniCount * 2;
            System.out.println("Total Showing Time:" + totalShowingTime);

            //Inizializzo la durata totale del palinsesto
            int durataTotalePalinsesto = pubblicita.getDurata();
            System.out.println("Durata pubblicita:" + durataTotalePalinsesto);
            //Ottengo tutte le pubblicità che sono presenti nello stesso palinsesto della mia pubblicità
            List<Pubblicita> altrePubblicita = pubblicitaRepository.findPubblicitaByIdPubblicitaAndIdImpianto(pubblicita.getIdPubblicita(), i.getIdImpianto());
            //Sommo tutte le durate delle pubblicità che vengono mostrate nell'impianto
            for (Pubblicita p : altrePubblicita){
                durataTotalePalinsesto+= p.getDurata();
            }
            System.out.println("Durata palinsesto:" + durataTotalePalinsesto);
            //Calcolo il tempo di visualizzazione della mia pubblicità come
            // il tempo totale di attività del mio palinsesto per il rapporto durataMiaPubblicità/durataTotalePalinsesto
            int showingTimePubblicita = (int) (totalShowingTime * ( ( (float )pubblicita.getDurata()) / (float)(durataTotalePalinsesto) ));
            System.out.println(showingTimePubblicita);

            //Calcolo il numero di apparizioni della pubblicità nel mio impianto come
            //Tempo di visualizzazione totale / durata della mia pubblicità (in minuti, non in secondi)
            int numDiApparizioni= (int) (showingTimePubblicita/(((float)pubblicita.getDurata())/60));

            //Assumendo che l'applicazione lavori unicamente per l'area del comune di Palermo,
            //calcolo una stima delle impressions generate da un singolo impianto.
            //Ipotizzo che tutti gli abitanti facciano 2 viaggi al giorno in media, ovvero andata e ritorno
            //Assumo che tutti i miei impianti siano posizionati in zone della città che in un giorno vengono attraversate
            //dall'1% degli abitanti della città
            //Calcolo quindi una stima del DEC (Daily Effective Circulation) come:
            //numero di abitanti * viaggi giornalieri per abitante medio * percentuale di popolazione che passa da quella zona

            int DEC = (int) (abitanti*2*0.01);
            float showingTimeInDays = (((float)showingTimePubblicita)/60)/24;
            int impressions = (int) (DEC * showingTimeInDays);

            totalImpressions+=impressions;
            totalApparitions+=numDiApparizioni;

            Report report = new Report(i.getDescrizione(), i.getPalinsesto().getId(), numDiApparizioni, impressions);
            reports.add(report);
        }

        model.addAttribute("titoloPubblicita", pubblicita.getTitolo());
        model.addAttribute("reports", reports);
        model.addAttribute("totalImpressions", totalImpressions);
        model.addAttribute("totalApparitions", totalApparitions);
        return "reportTable";
    }
}
