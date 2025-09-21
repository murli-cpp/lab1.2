public enum Operation {
    NONE(""),
    SUM("+"),
    SUB("-"),
    MUL("*"),
    DIV("/"),
    ;
    private final String abbreviation;

    Operation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public static Operation fromString(String key) {
        for (Operation value : Operation.values()) {
            if (value.abbreviation.equals(key)) {
                return value;
            }
        }
        throw new IllegalArgumentException("No enum constant with custom key: " + key);
    }

}