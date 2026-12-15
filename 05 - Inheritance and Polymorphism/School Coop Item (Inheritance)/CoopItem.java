public class CoopItem{
    // private attributes (why arent they proteced tho if this is parent)
    private String name;
    private double price;
    
    // constructor time 
    public CoopItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    // getters
    // do i add static. why use static again? do getters or setters have void??? neither right????? unless its just print???/
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    // setters 
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        } else {
            
        }
    }
    
    // other methods
    public void showInfo(){
        System.out.printf("Item: %s%nPrice: P%.2f%n", name, price);
    }
}