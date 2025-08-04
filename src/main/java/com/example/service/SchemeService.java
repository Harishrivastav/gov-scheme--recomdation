package com.example.service;

import com.example.entity.Scheme;
import com.example.repository.SchemeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchemeService {

    private final SchemeRepository schemeRepository;

    public SchemeService(SchemeRepository schemeRepository) {
        this.schemeRepository = schemeRepository;
    }

    public List<Scheme> getRecommendedSchemes(String caste, Integer age, String differentlyAbled, Double income) {
        List<Scheme> filteredByBasic = schemeRepository.findMatchingSchemes(caste, age, differentlyAbled);

        // Now filter by income in Java since income is varchar like "3lpa"
        return filteredByBasic.stream()
                .filter(scheme -> {
                    String inc = scheme.getIncome();
                    if (inc == null || inc.trim().isEmpty()) return true;

                    // Remove non-numeric characters (lpa, commas etc)
                    String incomeStr = inc.toLowerCase().replaceAll("[^0-9.]", "");
                    if (incomeStr.isEmpty()) return true;

                    try {
                        double schemeIncome = Double.parseDouble(incomeStr);
                        return schemeIncome >= income;
                    } catch (NumberFormatException e) {
                        return true; // if parsing fails, allow
                    }
                })
                .collect(Collectors.toList());
    }
}
