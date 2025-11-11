package com.example.osm.service;

import com.example.osm.model.POS;

public interface POSService {
    POS fetchAndSavePOS(Long osmNodeId) throws Exception;
}
