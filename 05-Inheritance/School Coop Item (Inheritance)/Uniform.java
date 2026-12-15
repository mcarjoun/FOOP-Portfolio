public class Uniform extends CoopItem{
    // fields
    private String size;
    
    // cosntruction
    public Uniform(String name, double price, String size){
        super(name, price);
        this.size = size;
    }
    
    //getter
    public String getSize(){
        return size;
    }
    
    // setter
    public void setSize(String size){
        if (size.equals("S") || size.equals("M") || size.equals("L") || size.equals("XL")){
        this.size = size;
        } else {
            System.out.printf("Invalid size: %s. Only S, M, L, or XL is allowed.%n", size);
        }
    }
    
    // other methods
    @Override
    public void showInfo(){
        System.out.printf("Item: %s%nPrice: P%.2f%nSize: %s%n", getName(), getPrice(), size);
    }
}