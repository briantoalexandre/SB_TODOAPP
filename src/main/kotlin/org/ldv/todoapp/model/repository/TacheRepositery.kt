package org.ldv.todoapp.model.repository

import org.ldv.todoapp.model.entity.Tache
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface TacheRepository: JpaRepository<Tache, Long> {

    fun findByUtilisateur_IdUtilisateur(idUtilisateur: Long): List<Tache>

    @Query("""
            SELECT t
            FROM Tache t
            JOIN FETCH t.utilisateur
            ORDER BY t.dateCreation ASC
            """)
    fun findAllAvecUtilisateur(): List<Tache>

    fun findByReferenceDemo(referenceDemo: String): Tache?

    fun findFirstByUtilisateur_IdUtilisateurAndTitreAndReferenceDemoIsNullOrderByIdTacheAsc(
        idUtilisateur: Long,
        titre: String
    ): Tache?

    fun findByIdTacheAndUtilisateur_IdUtilisateur(
        idTache: Long,
        idUtilisateur: Long
    ): Tache?

}