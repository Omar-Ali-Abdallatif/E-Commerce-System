
<!-- =========================
FILE: README.md
========================= -->

# Market System (Java) 🛒

A simple market/checkout system written in **Java** showcasing core **OOP** concepts like **inheritance**, **interfaces**, **polymorphism**, and a basic **checkout workflow** with validations (stock, expiry, shipping).

---


## ✨ Features

- **Products**
  - Base `Product` (name, price, quantity)
  - `ElectronicsProduct` (**shippable** with weight)
  - `PerishableProduct` (**shippable + expirable**)
- **Cart**
  - Add items with quantity validation
  - Detect empty cart
- **Checkout**
  - Prevent checkout if cart is empty
  - Prevent buying if requested quantity exceeds stock
  - Prevent buying expired items (`ExpirableService`)
  - Calculate subtotal + shipping fees
  - Print shipment notice for shippable items (`ShippableService`)
  - Deduct customer balance & reduce product quantities

---

## 🧩 UML Class Diagram
## 🧬 UML Generation (PlantUML)
The UML diagram source is located at:
<img width="2376" height="1003" alt="MarketSystem-Market_System___UML_Class_Diagram" src="https://github.com/user-attachments/assets/1f910624-ed45-49e1-ad29-d8795112352d" />


---

## 🏗️ Project Structure

```txt
src/
 ├─ system/
 │  ├─ market/
 │  │  ├─ goods/
 │  │  │  ├─ ElectronicsProduct.java
 │  │  │  └─ PerishableProduct.java
 │  │  └─ types/
 │  │     ├─ Product.java
 │  │     ├─ ShippableService.java
 │  │     └─ ExpirableService.java
 │  └─ user/
 │     ├─ Cart.java
 │     ├─ CheckoutService.java
 │     └─ Customer.java
 └─ Main.java
docs/
 └─ uml/
    ├─ MarketSystem.puml
    └─ MarketSystem.svg (or .png)
```

---

## ⚙️ Tech Stack

- **Language:** Java
- **Concepts:** OOP (Inheritance, Interfaces, Polymorphism), Exception Handling

---

## 🚀 How It Works (High-Level)

1) Create product instances (perishable/electronics/regular).
2) Create a `Customer` with a balance.
3) Add items to `Cart`.
4) Call `CheckoutService.checkout(customer, cart)`:
   - Validates the cart is not empty
   - Checks stock quantities
   - Blocks expired products
   - Computes subtotal and shipping
   - Deducts customer balance
   - Reduces inventory quantities
   - Prints shipment notice + receipt

---

## ▶️ Example Usage

```java
Product cheese = new PerishableProduct("Cheese", 100, 2, false, 200);
Product biscuits = new PerishableProduct("Biscuits", 150, 50, false, 700);

Product tv = new ElectronicsProduct("TV", 5000, 5, 15000);
Product scratchCard = new Product("Mobile Scratch Card", 100, 100);

Customer customer = new Customer(1000);

Cart cart = new Cart(cheese, 2);
cart.add(cheese, 2);
cart.add(biscuits, 1);

CheckoutService.checkout(customer, cart);
```

---

## 🧪 Validation Rules

- Quantity added to cart must be **positive**
- Checkout fails when:
  - the cart is empty
  - requested quantity exceeds available stock
  - product is expired (if it implements `ExpirableService`)
  - customer balance is insufficient

---

## 🛠️ Possible Improvements

- Split cart model into:
  - `Cart` (container)
  - `CartItem` (line item: product + quantity)
- Add an `Order` entity for persistent checkout results
- Add unit tests for checkout validations and workflow

---

## 📄 License

This project is for educational purposes.
You may add a license file (e.g., **MIT**) if needed.

---

## FILE: LICENSE (Optional - MIT)

```text
MIT License

Copyright (c) 2026

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## Quick Setup Commands

```bash
# 1) Create folders
mkdir -p docs/uml

# 2) Generate UML SVG
plantuml -tsvg docs/uml/MarketSystem.puml

# 3) Commit and push
git add README.md docs/uml/MarketSystem.puml docs/uml/MarketSystem.svg .gitignore LICENSE
git commit -m "Add professional README + UML diagram + license"
git push
```
