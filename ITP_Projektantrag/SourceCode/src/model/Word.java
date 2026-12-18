package model;

/**
 * Represents a single vocabulary or technical term entry in Wordery.
 */
public class Word {
    private final String term;
    private final String definition;
    private final String category;
    private final String hint;

    /**
     * Creates a new Word entry.
     *
     * @param term       the term or question prompt
     * @param definition the correct translation or definition
     * @param category   the subject category (e.g. "Softwareentwicklung (OOP)", "Englisch (Fachvokabular)")
     * @param hint       an optional learning hint shown in the error analysis
     */
    public Word(String term, String definition, String category, String hint) {
        this.term = term;
        this.definition = definition;
        this.category = category;
        this.hint = hint;
    }

    public String getTerm() {
        return term;
    }

    public String getDefinition() {
        return definition;
    }

    public String getCategory() {
        return category;
    }

    public String getHint() {
        return hint;
    }
}
