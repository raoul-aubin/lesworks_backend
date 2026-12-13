package com.lesworks.lesworks_backend.job;

import com.lesworks.lesworks_backend.user.User;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Ce que l'API renvoie pour une offre.
 * Le client est réduit à id + nom : on ne renvoie jamais son e-mail ni son mot de passe.
 */
public record JobOfferResponse(
        Long id,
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
        Integer positionsCount,
        LocalDateTime createdAt,
        ClientSummary client
) {
    public record ClientSummary(Long id, String firstName, String lastName) {
        static ClientSummary from(User user) {
            return user == null ? null : new ClientSummary(user.getId(), user.getFirstName(), user.getLastName());
        }
    }

    public static JobOfferResponse from(JobOffer o) {
        return new JobOfferResponse(
                o.getId(),
                o.getTitle(),
                o.getDescription(),
                o.getLocation(),
                o.getCategory(),
                o.getCompanyName(),
                o.getSalaryAmount(),
                o.getSalaryType(),
                o.getCurrency(),
                List.copyOf(o.getContractTypes()),
                List.copyOf(o.getWorkSchedules()),
                o.getPositionsCount(),
                o.getCreatedAt(),
                ClientSummary.from(o.getClient())
        );
    }
}
