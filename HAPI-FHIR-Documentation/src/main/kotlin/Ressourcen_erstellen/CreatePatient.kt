package org.example.Ressourcen_erstellen


import org.hl7.fhir.r4.model.Patient
import org.hl7.fhir.r4.model.HumanName
import org.hl7.fhir.r4.model.Identifier
import org.hl7.fhir.r4.model.ContactPoint
import org.hl7.fhir.r4.model.Address
import org.hl7.fhir.r4.model.Enumerations.AdministrativeGender
import java.util.Date

class CreatePatient {
    companion object {
        fun create(): Patient {

            val patient = Patient()

            // Identifier
            patient.addIdentifier(
                Identifier()
                    .setSystem("http://hospital.example.org/patients")
                    .setValue("12345") // In einem echten IPS würde man hier eine UUID oder FHIR-Server-ID nutzen.
            )

            // Name
            val name = HumanName()
            name.family = "Mustermann"
            name.given = mutableListOf(org.hl7.fhir.r4.model.StringType("Max"))
            patient.addName(name)

            // Geschlecht
            patient.gender = AdministrativeGender.MALE
            // Setzt das Geschlecht des Patienten.
            // FHIR definiert AdministrativeGender als ENUM: MALE, FEMALE, OTHER, UNKNOWN.

            // Geburtsdatum
            patient.birthDate = Date(90, 0, 1) // 1. Januar 1990

            // Adresse
            val address = Address()
            address.line = mutableListOf(org.hl7.fhir.r4.model.StringType("Musterstraße 1"))
            address.city = "Musterstadt"
            address.postalCode = "12345"
            address.country = "Deutschland"
            patient.addAddress(address)

            // Kontaktinformationen
            val contact = ContactPoint()
            contact.system = ContactPoint.ContactPointSystem.PHONE
            contact.value = "+49 123 456789"
            patient.addTelecom(contact)

            return patient
        }
    }
}


