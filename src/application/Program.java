package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import entities.Product;

public class Program {

	public static void main(String[] args) {
		
		String path = "C:\\Users\\João\\OneDrive\\Desktop\\in.txt"; 
		
		List<Product> list = new ArrayList<>();
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			
			String line = br.readLine(); // nesse primeiro é a leitura do cabeçalho: name, price, quantity	
			line = br.readLine(); // leitura da 2a linha, já com os produtos ordenados
			
			while (line != null) {
				
				String[] vect = line.split(",");
				String name = vect[0];
				Double price = Double.parseDouble(vect[1]);
				Integer qtt = Integer.parseInt(vect[2]);
				
				Product prod = new Product(name, price, qtt);
				list.add(prod);
				
				line = br.readLine(); // vai para a próxima linha
			}
			
			System.out.println("PRODUCTS: ");
			for(Product p : list) {
				System.out.println(p);
			}
		}
		catch (IOException e) {
			System.out.println("ERROR: " + e.getMessage());
		}
		
	}

}
