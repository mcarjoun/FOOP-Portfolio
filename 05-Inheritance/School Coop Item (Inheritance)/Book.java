public class Book extends CoopItem{
    // fields
    private String author;
    
    // cosntruction
    public Book(String name, double price, String author){
        super(name, price);
        this.author = author;
    }
    
    //getter
    public String getAuthor(){
        return author;
    }
    
    // setter
    public void setAuthor(String author){
        this.author = author;
    }
    
    // other methods
    @Override
    public void showInfo(){
        System.out.printf("Item: %s%nPrice: P%.2f%nAuthor: %s%n", getName(), getPrice(), author);
    }
}