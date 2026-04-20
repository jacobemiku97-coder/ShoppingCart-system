package ShoppingCart;

import java.util.ArrayList;

public class ShoppingCart {
	private ArrayList<Product> products;
	public ShoppingCart() {
		this.products=new ArrayList<>();
	}
	
	public void add(Product c) {
		this.products.add(c);
	}
	public void remove(String name) {
		for(int i=0;i<this.products.size();i++) {
			if(name.equals(this.products.get(i).getName())){
				
			
		
		this.products.remove(this.products.get(i));
	}
		}
	}
	public void display() {
		for(int i=0;i<this.products.size();i++) {
			System.out.println(this.products.get(i));
		}
	}
	public void totalPrice() {
		double total=0.0;
		for(int i=0;i<this.products.size();i++) {
			total=total+this.products.get(i).getPrice();
			
		}
		
		System.out.println(total);
	}
	public static void main(String[] args) {
		Product c=new Product("Crisps",78.99);
		Product n=new Product("Maze",98.99);
		
		ShoppingCart o=new ShoppingCart();
		o.add(c);
		o.add(n);
		
		o.totalPrice();
		o.remove("Maze");
		o.display();
		
	}
	

}
