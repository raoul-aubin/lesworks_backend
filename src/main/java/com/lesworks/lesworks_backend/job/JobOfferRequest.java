package com.lesworks.lesworks_backend.job;

import java.util.List;

/**
 * Données envoyées par le frontend pour créer / modifier une offre.
 * id, client et createdAt sont fixés par le serveur, jamais par le client HTTP.
 */
public record JobOfferRequest(
        String title,
        String description,
        String location,
        String category,
        String companyName,
        Double salaryAmount,
        SalaryType salaryType,
        String currency,
        List<String> contractTypes,
        List<String> workSchedules,
        Integer positionsCount
) {
    /** Copie les champs de la requête dans l'entité. */
    public void applyTo(JobOffer offer) {
        offer.setTitle(title);
        offer.setDescription(description);
        offer.setLocation(location);
        offer.setCategory(category);
        offer.setCompanyName(companyName);
        offer.setSalaryAmount(salaryAmount);
        offer.setSalaryType(salaryType);
        offer.setCurrency(currency);
        offer.setContractTypes(contractTypes != null ? new java.util.ArrayList<>(contractTypes) : new java.util.ArrayList<>());
        offer.setWorkSchedules(workSchedules != null ? new java.util.ArrayList<>(workSchedules) : new java.util.ArrayList<>());
        offer.setPositionsCount(positionsCount);
    }
}
