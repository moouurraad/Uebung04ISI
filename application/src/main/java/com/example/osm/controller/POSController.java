package com.example.osm.controller;

import com.example.osm.model.POS;
import com.example.osm.service.POSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pos")
public class POSController {

    @Autowired
    private POSService posService;

    /**
     * API endpoint to fetch and save POS data based on the OSM Node ID
     * @param osmNodeId OSM Node ID
     * @return The saved POS entity
     */
    @GetMapping("/{osmNodeId}")
    @ResponseStatus(HttpStatus.CREATED)
    public POS getPOS(@PathVariable Long osmNodeId) {
        try {
            return posService.fetchAndSavePOS(osmNodeId);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching OSM data", e);
        }
    }
}
