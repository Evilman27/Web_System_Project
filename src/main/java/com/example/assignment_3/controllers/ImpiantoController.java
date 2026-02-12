package com.example.assignment_3.controllers;
import com.example.assignment_3.entities.Impianto;
import com.example.assignment_3.entities.Palinsesto;
import com.example.assignment_3.repositories.ImpiantoRepository;
import com.example.assignment_3.repositories.PalinsestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
public class ImpiantoController {

    @Autowired
    private ImpiantoRepository impiantoRepository;
    @Autowired
    private PalinsestoRepository palinsestoRepository;

    @GetMapping(value={"/gestione-impianti","/"})
    public String getImpianti(Model model) {
        List<Impianto> impianti = impiantoRepository.findAll();
        List<Palinsesto> palinsesto = palinsestoRepository.findAll();
        model.addAttribute("impianti", impianti);
        model.addAttribute("palinsesti", palinsesto);
        model.addAttribute("currentUri", "gestione-impianti");
        return "gestioneImpianti";
    }

    @PostMapping("/update-impianto")
    @ResponseBody
    public String updateImpianto(@RequestParam Integer idimpianto, @RequestParam String descrizione, @RequestParam double latitudine, @RequestParam double longitudine, @RequestParam Integer idpalinsesto, @RequestParam Boolean attivo) {
        Impianto impianto = impiantoRepository.findById(idimpianto).orElse(null);
        Palinsesto palinsesto = palinsestoRepository.findById(idpalinsesto).orElse(null);
        if (impianto != null && palinsesto != null) {
            impianto.setPalinsesto(palinsesto);
            impianto.setDescrizione(descrizione);
            impianto.setLatitudine(latitudine);
            impianto.setLongitudine(longitudine);
            impianto.setAttivo(attivo);
            impiantoRepository.save(impianto);
            return "success";
        }
        return "error";
    }

    @PostMapping("/delete-impianto")
    @ResponseBody
    public String deleteImpianto(@RequestParam Integer idimpianto){
        Impianto impianto = impiantoRepository.findById(idimpianto).orElse(null);
        if (impianto != null){
            impiantoRepository.delete(impianto);
            return "success";
        }
        return "error";
    }

    @PostMapping("/insert-impianto")
    @ResponseBody
    public String insertImpianto(@RequestParam String descrizione, @RequestParam double latitudine, @RequestParam double longitudine, @RequestParam Integer idpalinsesto, @RequestParam Boolean attivo) {
        Impianto impianto = new Impianto();
        Palinsesto palinsesto = palinsestoRepository.findById(idpalinsesto).orElse(null);
        if (palinsesto != null) {
            impianto.setPalinsesto(palinsesto);
            impianto.setDescrizione(descrizione);
            impianto.setLatitudine(latitudine);
            impianto.setLongitudine(longitudine);
            impianto.setAttivo(attivo);
            impiantoRepository.save(impianto);
            return "success";
        }
        return "error";
    }
}

