/*Product class: name, price. 

Add 5 products in an ArrayList<Product>. 

Find and print all products with price > 500 without using Streams. 

Bonus: Sort by price descending after filtering. */

 

 

package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Products {
	String name;
	int price;
	
	Products(String name,int price){
		this.name=name;
		this.price=price;
	}

public String toString() {
        return name + "-" + price;
    }
}
 class Product{
	 
	public static void main(String[] args) {
		ArrayList<Products> items=new ArrayList<>();
		items.add(new Products("bag",800));
		items.add(new Products("book",50));
		items.add(new Products("laptop",80000));
		items.add(new Products("pen",8));
		items.add(new Products("charger",1500));
		System.out.println(items);
		
		ArrayList<Products>Item=new ArrayList<>();
		for(Products i:items) {
			if(i.price>500) {
				Item.add(i);
			}
		}
		
			System.out.println(Item);
			//ArrayList<Products>Item=new ArrayList<>();
		Collections.sort(items,new Comparator<Products>() {
			public int compare(Products p1, Products p2) {
				return p1.price-p2.price;
			}
		});
		for(Products p:items) {
			System.out.println(p);
		}
}}
