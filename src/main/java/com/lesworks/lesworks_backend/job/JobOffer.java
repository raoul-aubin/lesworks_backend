package com.lesworks.lesworks_backend.job;

import com.lesworks.lesworks_backend.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "job_offers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String location;

    // Catégorie (ex : "Travaux champêtres", "Informatique", ...)
    private String category;

    // Nom de l'entreprise (facultatif, cf. maquette)
    private String companyName;

    // Rémunération : montant + type (journalier, à la tâche, mensuel)
    private Double salaryAmount;

    @Enumerated(EnumType.STRING)
    private SalaryType salaryType;

    private String currency;

    // Types de contrat (ex : "CDI", "CDD", "Stage", "Freelance")
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "job_offer_contract_types", joinColumns = @JoinColumn(name = "job_offer_id"))
    @Column(name = "contract_type")
    @Builder.Default
    private List<String> contractTypes = new ArrayList<>();

    // Horaires (ex : "Temps plein", "Temps partiel")
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "job_offer_work_schedules", joinColumns = @JoinColumn(name = "job_offer_id"))
    @Column(name = "work_schedule")
    @Builder.Default
    private List<String> workSchedules = new ArrayList<>();

    // Nombre de jobists recherchés pour ce travail
    private Integer positionsCount;

    // Date de publication
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client;
}
