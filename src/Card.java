
public class Card {
    private final int id;
    private final String value;
    private boolean flipped;
    private boolean matched;
    
    public Card(int id, String value) {
        this.id = id;
        this.value = value;
        this.flipped = false;
        this.matched = false;
    }
    
    public int getId() { return id; }
    public String getValue() { return value; }
    public boolean isFlipped() { return flipped; }
    public boolean isMatched() { return matched; }
    
    public void flip() { this.flipped = !this.flipped; }
    public void setMatched(boolean matched) { this.matched = matched; }
    public void reset() { this.flipped = false; this.matched = false; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card other = (Card) obj;
        return this.value.equals(other.value);
    }
}