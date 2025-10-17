package com.ldv.apiseries.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.time.LocalDate

@Entity
class Episode(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    var id: Long? = null,
    var num: Int,
    var titre: String?,
    var duree: Int,
    var date: LocalDate,

    // Relation Many-to-One avec Serie (chaque saison appartient à une série)
    @ManyToOne
    @JoinColumn(name = "saison_id")

    var saison: Saison? = null
    ){

}