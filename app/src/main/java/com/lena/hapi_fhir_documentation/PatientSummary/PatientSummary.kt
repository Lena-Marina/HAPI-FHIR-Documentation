package com.lena.hapi_fhir_documentation


class PatientSummary {

    private val ctx = FhirContext.forR4()

    fun createIpsBundle(): Bundle {
        val patient = createPatient()
        val composition = createComposition(patient)

        return Bundle().apply {
            type = Bundle.BundleType.DOCUMENT
            addEntry().resource = composition
            addEntry().resource = patient
        }
    }

    private fun createPatient(): Patient =
        Patient().apply {
            id = "Patient/123"
            addName()
                .setFamily("Müller")
                .addGiven("Max")
            gender = Enumerations.AdministrativeGender.MALE
        }

    private fun createComposition(patient: Patient): Composition =
        Composition().apply {
            status = Composition.CompositionStatus.FINAL
            type = CodeableConcept(
                Coding("http://loinc.org", "60591-5", "Patient summary")
            )
            subject = Reference(patient)
            date = Date()
            title = "International Patient Summary"
        }

    fun toJson(bundle: Bundle): String =
        ctx.newJsonParser()
            .setPrettyPrint(true)
            .encodeResourceToString(bundle)
}