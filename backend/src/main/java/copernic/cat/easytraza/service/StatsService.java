/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.ProductesMensualsDto;
import copernic.cat.easytraza.repository.StatsRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
public class StatsService {

    private final StatsRepository statsRepository;

    public StatsService(StatsRepository statsRepository) {
        this.statsRepository = statsRepository;
    }

    public List<ProductesMensualsDto> getProductesMensuals(int year, int month) {
        return statsRepository.getProductesMensuals(year, month);
    }
}
   
