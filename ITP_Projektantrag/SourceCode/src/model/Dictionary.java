package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages in-memory word catalogs grouped by subject category.
 * Provides default sample catalogs for Softwareentwicklung (OOP) and Englisch (Fachvokabular)
 * without requiring a database connection.
 */
public class Dictionary {
    public static final String CATEGORY_SEW = "Softwareentwicklung (OOP)";
    public static final String CATEGORY_ENGLISH = "Englisch (Fachvokabular)";

    private final Map<String, List<Word>> catalogs = new LinkedHashMap<>();
    private String activeCategory;

    public Dictionary() {
        loadDefaultCatalogs();
        this.activeCategory = CATEGORY_SEW;
    }

    private void loadDefaultCatalogs() {
        List<Word> sewWords = new ArrayList<>();
        sewWords.add(new Word(
                "Kapselung (Encapsulation)",
                "Verbergen interner Zustände und Zugriff nur über definierte Schnittstellen",
                CATEGORY_SEW,
                "Schützt Attribute durch private Sichtbarkeit und Getter/Setter."
        ));
        sewWords.add(new Word(
                "Polymorphie",
                "Fähigkeit von Objekten, unter demselben Methodennamen unterschiedliche Implementierungen auszuführen",
                CATEGORY_SEW,
                "Polymorphie bedeutet Vielgestaltigkeit (z. B. Überladen/Überschreiben von Methoden)."
        ));
        sewWords.add(new Word(
                "Vererbung (Inheritance)",
                "Weitergabe von Eigenschaften und Methoden einer Basisklasse an abgeleitete Klassen",
                CATEGORY_SEW,
                "Ermöglicht Wiederverwendung über eine Ist-ein-Beziehung (extends)."
        ));
        sewWords.add(new Word(
                "Abstraktion",
                "Reduktion auf wesentliche Merkmale unter Ausblendung unwichtiger Implementierungsdetails",
                CATEGORY_SEW,
                "Wird in Java oft durch Interfaces oder abstrakte Klassen umgesetzt."
        ));
        sewWords.add(new Word(
                "MVC-Muster",
                "Trennung einer Anwendung in Datenmodell, Benutzeroberfläche und Steuerungslogik",
                CATEGORY_SEW,
                "Model, View und Controller bleiben sauber voneinander entkoppelt."
        ));
        sewWords.add(new Word(
                "Interface (Schnittstelle)",
                "Vertrag, der Methodensignaturen ohne konkrete Implementierung vorgibt",
                CATEGORY_SEW,
                "Klassen verpflichten sich mit implements zur Umsetzung der Methoden."
        ));
        sewWords.add(new Word(
                "Konstruktor",
                "Spezielle Methode zur Initialisierung eines neu erzeugten Objekts",
                CATEGORY_SEW,
                "Trägt denselben Namen wie die Klasse und hat keinen Rückgabetyp."
        ));
        sewWords.add(new Word(
                "Singleton-Pattern",
                "Entwurfsmuster, das sicherstellt, dass von einer Klasse genau eine Instanz existiert",
                CATEGORY_SEW,
                "Nutzt meist einen privaten Konstruktor und eine statische getInstance()-Methode."
        ));

        List<Word> englishWords = new ArrayList<>();
        englishWords.add(new Word(
                "resilient",
                "widerstandsfähig / belastbar",
                CATEGORY_ENGLISH,
                "Wird in der IT oft für ausfallsichere Systeme verwendet."
        ));
        englishWords.add(new Word(
                "maintainable",
                "wartbar / leicht pflegbar",
                CATEGORY_ENGLISH,
                "Beschreibt Code, der sich einfach anpassen und erweitern lässt."
        ));
        englishWords.add(new Word(
                "deployment",
                "Bereitstellung / Auslieferung einer Software",
                CATEGORY_ENGLISH,
                "Der Prozess, Software in einer Zielumgebung lauffähig zu machen."
        ));
        englishWords.add(new Word(
                "requirement",
                "Anforderung / Vorgabe an ein System",
                CATEGORY_ENGLISH,
                "Grundlage für Lastenheft und Softwarearchitektur."
        ));
        englishWords.add(new Word(
                "scalability",
                "Skalierbarkeit / Anpassungsfähigkeit an wachsende Last",
                CATEGORY_ENGLISH,
                "Fähigkeit eines Systems, bei steigenden Nutzerzahlen stabil zu bleiben."
        ));
        englishWords.add(new Word(
                "refactoring",
                "Strukturverbesserung von Code ohne Änderung des Verhaltens",
                CATEGORY_ENGLISH,
                "Macht bestehenden Code lesbarer und reduziert technische Schulden."
        ));
        englishWords.add(new Word(
                "constraint",
                "Randbedingung / Einschränkung",
                CATEGORY_ENGLISH,
                "Technische oder organisatorische Vorgabe, die eingehalten werden muss."
        ));
        englishWords.add(new Word(
                "usability",
                "Gebrauchstauglichkeit / Benutzerfreundlichkeit",
                CATEGORY_ENGLISH,
                "Misst, wie effektiv und zufriedenstellend Nutzer eine App bedienen."
        ));

        catalogs.put(CATEGORY_SEW, sewWords);
        catalogs.put(CATEGORY_ENGLISH, englishWords);
    }

    public List<String> getAvailableCategories() {
        return new ArrayList<>(catalogs.keySet());
    }

    public String getActiveCategory() {
        return activeCategory;
    }

    public void setActiveCategory(String category) {
        if (catalogs.containsKey(category)) {
            this.activeCategory = category;
        }
    }

    public List<Word> getActiveWords() {
        return Collections.unmodifiableList(catalogs.getOrDefault(activeCategory, List.of()));
    }

    public List<Word> getWordsForCategory(String category) {
        return Collections.unmodifiableList(catalogs.getOrDefault(category, List.of()));
    }

    /**
     * Adds a word to the active in-memory catalog if both term and definition are non-blank.
     */
    public boolean addWordToActiveCatalog(String term, String definition, String hint) {
        if (term == null || term.isBlank() || definition == null || definition.isBlank()) {
            return false;
        }
        String cleanHint = (hint == null || hint.isBlank()) ? "Keine zusätzliche Erklärung hinterlegt." : hint.trim();
        catalogs.get(activeCategory).add(new Word(term.trim(), definition.trim(), activeCategory, cleanHint));
        return true;
    }
}
