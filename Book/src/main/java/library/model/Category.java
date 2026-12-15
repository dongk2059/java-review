package library.model;

public enum Category {
    PROGRAMMING("Lập trình"),
    SCIENCE("Khoa học"),
    NOVEL("Tiểu thuyết");

    private final String label;

    Category(String label) {
        this.label = label;
    }
    public String getLabel() {
        return label;
    }

}
