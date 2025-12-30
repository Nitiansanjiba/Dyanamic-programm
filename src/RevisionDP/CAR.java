package RevisionDP;

public class CAR {
    private String model;
    private String color;
    private int price;
    CAR(String model,String color,int price){
        this.model=model;
        this.color=color;
        this.price=price;
    }
     String getModel(){
     return  this.model;

    }
    String getColor(){
       return   this.color;
    }
    String getPrice(){
       return  " $"+ this.price ;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(int price){
        if (price < 100) {

            System.out.println(" sorry guys you can't buy this car");
        }
        else{
            System.out.println(" you can buy");
        }
    }

}
