import java.util.Scanner;
class FoodOrder{
	private String foodname;
	private double basePrice;
	private int deliveryTime;
	
	public FoodOrder(String foodname,double basePrice,int deliveryTime){
		this.foodname=foodname;
		this.basePrice=basePrice;
		this.deliveryTime=deliveryTime;
	}
	public String getfoodname(){
		return foodname;
	}
	public double getbasePrice(){
		return basePrice;
	}
	public int getdeliveryTime(){
		return deliveryTime;
	}
	
	public double calculateTotal(){
		return 0;
	}
	public void getOrderDetails(){
		
	}
}
class Pizzaorder extends FoodOrder{
	private int extraTopping;
	
	public Pizzaorder(String foodname,double basePrice,int deliveryTime){
		super(foodname,basePrice,deliveryTime);
	}
	public void setextraTopping(int extraTopping){
		this.extraTopping=extraTopping;
	}
	public double calculateTotal(){
		return (getbasePrice()+(extraTopping*200));
	}
	public void getOrderDetails(){
		System.out.println("Food Name      : " + getfoodname());
        System.out.println("Base Price     : " + getbasePrice());
        System.out.println("Delivery Time  : " + getdeliveryTime() + " minutes");
        System.out.println("Extra Toppings : " + extraTopping);
        System.out.println("Topping Cost   : " + (extraTopping * 200));
        System.out.println("Total Cost     : " + calculateTotal());
	}
}
class SandwichOrder extends FoodOrder{
	private int extraFilling;
	
	public SandwichOrder(String foodname,double basePrice,int deliveryTime){
		super(foodname,basePrice,deliveryTime);
	}
	public void setextraFilling(int extraFilling){
		this.extraFilling=extraFilling;
	}
	public double calculateTotal(){
		return (getbasePrice()+(extraFilling*150));
	}
	public void getOrderDetails(){
		System.out.println("Food Name      : " + getfoodname());
        System.out.println("Base Price     : " + getbasePrice());
        System.out.println("Delivery Time  : " + getdeliveryTime() + " minutes");
        System.out.println("Extra Toppings : " + extraFilling);
        System.out.println("Topping Cost   : " + (extraFilling * 150));
        System.out.println("Total Cost     : " + calculateTotal());
	}
}
class SaladOrder extends FoodOrder{
	private boolean isLarge;
	
	public SaladOrder(String foodname,double basePrice,int deliveryTime){
		super(foodname,basePrice,deliveryTime);
	}
	public void setisLarge(boolean isLarge){
		this.isLarge=isLarge;
	}
	public double calculateTotal(){
		if(isLarge==true){
			return getbasePrice()+60;
		}
		
		return getbasePrice();	
	}
	public void getOrderDetails(){
		System.out.println("Food Name      : " + getfoodname());
        System.out.println("Base Price     : " + getbasePrice());
        System.out.println("Delivery Time  : " + getdeliveryTime() + " minutes");
        System.out.println("Large Portion  : " + isLarge);
        System.out.println("Total Cost     : " + calculateTotal());
	}
}

class FoodDeliverySystem{
	public static void main (String [] args){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Food : ");
		String foodName=sc.nextLine();
		
		switch(foodName){
			case"Pizza":
				Pizzaorder pz = new Pizzaorder("Pizza",100,10);	
				System.out.print("Extra Topping: ");
				int extraTopping=sc.nextInt();
				pz.setextraTopping(extraTopping);
				
				pz.getOrderDetails();
				System.out.println("Total Cost : "+pz.calculateTotal());
				break;
				
			case"Sandwitch":
				SandwichOrder sn = new SandwichOrder("Sandwitch",80,6);	
				System.out.print("Extra Filling: ");
				int extraFilling=sc.nextInt();
				sn.setextraFilling(extraFilling);
				
				sn.getOrderDetails();
				System.out.println("Total Cost : "+sn.calculateTotal());
				break;
				
			case"Salad":
				SaladOrder sd = new SaladOrder("Salad",120,5);	
				System.out.print("Large Portion : ");
				boolean isLarge=sc.nextBoolean();
				sd.setisLarge(isLarge);
				
				sd.getOrderDetails();
				System.out.println("Total Cost : "+sd.calculateTotal());
				break;
			default:
				System.out.println("Wrong Input");
				break;
		}
		
	}
}