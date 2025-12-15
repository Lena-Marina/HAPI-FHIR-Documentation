package org.example.Ressourcen_erstellen

import ca.uhn.fhir.context.FhirContext

// Hauptprogramm
fun main() {
    /*
    * FHIR Context:
    * Das International Patient Summary (IPS) basiert auf FHIR R4,
    * daher muss der verwendete FhirContext ebenfalls R4 sein.
    *
    * Der FhirContext enthält das Wissen darüber,
    * - wie FHIR-Ressourcen aufgebaut sind,
    * - wie sie geparst werden(JSON/XML → Objekt),
    * - serialisiert werden(Objekt → JSON/XML)
    * - und validiert werden.
    *
    * Die Initialisierung des FhirContext ist vergleichsweise aufwändig,
    * da Metadaten geladen, Reflection verwendet und Parser initialisiert werden.
    * Deshalb sollte er pro FHIR-Version in einer Anwendung nur einmal erzeugt
    * und wiederverwendet werden.
    *
    * In produktiven Anwendungen wird der FhirContext typischerweise
    * über Dependency Injection bereitgestellt.
    * In diesen Anschauungsbeispielen wird er aus Einfachheitsgründen
    * direkt dort erstellt, wo er benötigt wird.
    */
    val ctx = FhirContext.forR4()
    val patient = CreatePatient.create()

    // Patient als JSON ausgeben → der Context (ctx) weiß, wie das geht
    val json = ctx.newJsonParser().setPrettyPrint(true).encodeResourceToString(patient)
    println(json)
}