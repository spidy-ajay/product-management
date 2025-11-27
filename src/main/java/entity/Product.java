package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table(name="product")
public class Product {

	@Id
	 @GeneratedValue(strategy = GenerationType.AUTO) 
	private int id ;
	private String Name;
	private double price;	
	private int quantity ;
	private String manufacturer;
	

	
	
	
	public Product() {
		
	}
	
	 public Product(String name, double price, int quantity, String manufacturer) {
	        this.Name = name;
	        this.price = price;
	        this.quantity = quantity;
	        this.manufacturer = manufacturer;
	    }
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	@Override
	public String toString() {
		return "Product [id=" + id + ", Name=" + Name + ", price=" + price + ", quantity=" + quantity
				+ ", manufacturer=" + manufacturer + "]";
	}

	
	
	
	
	
	
	
	
	
}
