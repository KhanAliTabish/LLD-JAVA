public enum Symbol {
    X('X'),O('O'),START('*');

    private final char value;

    Symbol(char value) {
        this.value = value;
    }

    public char getValue() {
      return this.value;
    }
    
}
