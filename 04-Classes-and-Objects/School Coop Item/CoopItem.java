public class CoopItem{
    // attributes
    private String name;
    private double price;
    private int stock;
    
    // constructor with parameters
    public CoopItem(String name, double price, int stock){}
    
    // setter (SETTERS ARE CALLED TO PUT IN THE VALUE!!!!!!!!!!!!!!!!!)
    public void setName(String name){
        this.name = name;
    }
    
    public void setPrice(double price){
        if (price>0){
            this.price = price;
        } else {
            
        }
    }
    
    public void setStock(int stock){
        this.stock = stock;
    }
        

    // getters (GETTERS ARE RETURN!!!! YOU CALL THEM TO GET THE SAVED VALUE)
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStock(){
        return stock;
    }
    

    // methods
    public void showInfo(String name, double price, int stock){
        System.out.printf("Item: %s%n", getName());
        System.out.printf("Price: P%.2f%n", getPrice());
        System.out.printf("Stock: %d%n", getStock());
    }
    
    
    
    
    
    
}