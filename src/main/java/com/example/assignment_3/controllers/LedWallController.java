package com.example.assignment_3.controllers;

import com.example.assignment_3.entities.Impianto;
import com.example.assignment_3.entities.Palinsesto;
import com.example.assignment_3.repositories.ImpiantoRepository;
import com.example.assignment_3.repositories.PalinsestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LedWallController {

    @Autowired
    private ImpiantoRepository impiantoRepository;
    @Autowired
    private PalinsestoRepository palinsestoRepository;

    @GetMapping("/ledwall")
    public String getLedWall(@RequestParam("id") Integer id, Model model) {
        Impianto impianto = impiantoRepository.findById(id).orElse(null);

        if (impianto == null || !impianto.isAttivo()) {
            return "error";
        }

        model.addAttribute("impianto", impianto);
        model.addAttribute("palinsestoPath", impianto.getPalinsesto().getPath());
        return "ledwall";
    }

    @GetMapping("/palinsesto")
    public String getPalinsesto(@RequestParam("id") Integer id, Model model) {
        Palinsesto palinsesto = palinsestoRepository.findById(id).orElse(null);

        if (palinsesto == null) {
            return "error";
        }

        model.addAttribute("palinsestoPath", palinsesto.getPath());
        model.addAttribute("idPalinsesto", palinsesto.getId());
        return "palinsesto";
    }
}