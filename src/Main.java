

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Product {
	private int id;
	private String name;
	private Long price;
	private long quantity;

	public Product(int id, String name, Long price, long quantity) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPrice() {
		return price;
	}

	public void setPrice(Long price) {
		this.price = price;
	}

	public long getQuantity() {
		return quantity;
	}

	public void setQuantity(long quantity) {
		this.quantity = quantity;
	}
}

public class Main {
	private static List<Product> products = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		printConsole();
	}

	public static void addProduct() {
		displayHeader("ADD ITEM");
		System.out.print("Item name:");
		String name;
		name = scanner.nextLine();
		while (name.isEmpty()) {
			System.out.println("Nama barang tidak boleh kosong:");
			System.out.print("Item name:");
			name = scanner.nextLine();
		}

		long price = inputNumber("Price");
		long quantity = inputNumber("Quantity");
		int size = products.size();
		Product product = new Product(++size, name, price, quantity);
		products.add(product);
		System.out.println("Item successfully added!");
	}

	private static long inputNumber(String field) {
		long result = -1;
		while (result <= 0) {
			System.out.print("%s :".formatted(field));
			try {
				String input = scanner.nextLine();
				result = Long.parseLong(input);
				if (result <= 0) {
					System.out.println("%s tidak boleh negative:".formatted(field));
				}
			} catch (NumberFormatException exception) {
				System.out.println("Input harus berupa angka yang valid!");
				result = -1;
			}
		}
		return result;
	}

	public static void getListProduct() {
		displayHeader("SHOPPING LIST");
		System.out.println("%s | %s | %s | %s | %s".formatted("No.", "Item Name", "Price", "Qty", "SubTotal"));
		products.forEach(product -> {
			Long subTotal = product.getQuantity() * product.getPrice();
			System.out.println("%d | %s | %d | %d | %d".formatted(product.getId(), product.getName(), product.getPrice(), product.getQuantity(),
					subTotal));
		});
	}


	private static void displayHeader(String headerName) {
		System.out.print("=".repeat(10));
		System.out.print(" %s ".formatted(headerName));
		System.out.println("=".repeat(10));
	}

	public static long totalPrice() {
		int total = 0;
		for (Product product : products) {
			total += product.getPrice() * product.getQuantity();
		}

		System.out.println("Total :" + total);

		if (total >= 500000) {
			total -= (total * 10 / 100);
		} else if (total >= 200000) {
			total -= (total * 5 / 100);
		}
		System.out.println("Total Payment: " + total);
		return total;
	}


	public static void printConsole() {
		displayHeader("SHOPPING CALCULATOR");
		System.out.println("1. Add Item");
		System.out.println("2. Display Shopping List");
		System.out.println("3. Calculate Total");
		System.out.println("4. Exit");
		System.out.print("Choose menu: ");
		String command = scanner.nextLine();
		while (!command.equals("4")) {
			switch (command) {
				case "1":
					addProduct();
					printConsole();
					break;
				case "2":
					getListProduct();
					printConsole();
					break;
				case "3":
					displayHeader("CALCULATE TOTAL");
					totalPrice();
					printConsole();
					break;
				case "4":
					break;
				default:
			}
			return;
		}
	}


}