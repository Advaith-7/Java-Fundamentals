//Implementation of bottle problem
class Bottle{
    String brand;
    String colour;
    Integer volume;
    
    boolean isEmpty = true;
    boolean isFull = false;
    boolean isOpen = false;
    boolean isClosed = true;
    Integer currentVolume = 0;
    
    public void openCap(){
        System.out.println("Opening cap");
        this.isOpen = true;
        this.isClosed = false;
    }
    public void closeCap(){
        System.out.println("Closing Cap");
        this.isOpen = false;
        this.isClosed = true;
    }
    public void fillWater(Integer volume){
        System.out.println("Fill water:"+ volume +"ml");
        this.currentVolume += volume;
        this.currentVolume = Math.min(this.currentVolume, this.volume);
        this.isFull =this.currentVolume.equals(this.volume)? true:this.isFull;
        this.isEmpty = volume>0? false:this.isEmpty;
    }
    public void drinkWater(Integer volume){
        System.out.println("drink water:"+ volume +"ml");
        this.currentVolume -= volume;
        this.currentVolume = Math.max(this.currentVolume,0);
        this.isFull = volume>0? false: this.isEmpty;
        this.isEmpty = this.currentVolume==0? true: this.isFull;
    }
    Bottle(String brand, String colour, Integer volume){
        this.brand = brand;
        this.colour = colour;
        this.volume = volume;
    }
    public void display(){
        System.out.printf("%s\t%s\t%d\t%d\t%b\t%b\t%b\t%b\t", this.brand, this.colour, this.volume, this.currentVolume, this.isOpen, this.isClosed, this.isFull, this.isEmpty);
    }
}

class Main {
    public static void main(String[] args){
        Bottle b1 = new Bottle("Milton", "Black",750);
        b1.display();
        b1.openCap();
        b1.display();
        b1.fillWater(0);  
        b1.display();
        b1.drinkWater(300);
        b1.display();
        b1.fillWater(1000);
        b1.display();
        b1.closeCap();
    }
}