import javax.swing.JOptionPane;

public class products {

     public void DisplayMenu() {

      //stores users menu choice
      int choice = 0;

      //keeps displaying the menu until user choose 6
      while (choice !=6) {
         
   


          String menu = JOptionPane.showInputDialog(null,("===EXTREME IT PRODUCT==="+"\n1 captureprodut"+"\n2 searchproduct"+"\n3 updateproduct"+"\n4 deleteproduct "+"\n5 printproduct "+"\n6 exitapplication"));
          choice = Integer.parseInt(menu);

 
        if (choice == 1) {
        CaptureProduct();

        } else if (choice == 2) {
    SearchProduct();

       } else if (choice == 3) {
        UpdateProduct();

        } else if (choice == 4) {
       DeleteProduct();

      } else if (choice == 5) {
       PrintReport();

        } else if (choice == 6) {
        ExitApplication();
        }
      }
     }



     public void CaptureProduct() {
    
      // checks if the array is full before adding another product
      if (productCount >= products.length) {

    JOptionPane.showMessageDialog(null, "Product storage is full.");
    return;

     }
     
        // creates new report data to store one product
       ReportData product = new ReportData();


      String productCode = JOptionPane.showInputDialog(null,"enter the product code :");

        product.setProductCode(productCode);


      String productName = JOptionPane.showInputDialog(null,"enter product name:");
       
        product.setProductName(productName);
       

        int choose = 0;

        while (choose < 1 || choose > 5) {

      String categories=JOptionPane.showInputDialog(null,"select category types :" +"\n1 desktop computer" +"\n2 laptop" + " \n3 tablet" + "\n4 printer" + "\n5 gaming console");
       choose = Integer.parseInt(categories);

       if (choose == 1) {
        product.setCategories("Desktop Computer");
         } 
      
         else if (choose == 2) {
        product.setCategories("Laptop");
         } 

         else if (choose == 3) {
    product.setCategories("Tablet");
      } 

      else if (choose == 4) {
    product.setCategories("Printer");
      } 

      else if (choose == 5) {
    product.setCategories("Gaming Console");
         }

         else {
        JOptionPane.showMessageDialog(null, "Invalid category. Please select 1 to 5.");
         }
      }


     double price = Double.parseDouble( JOptionPane.showInputDialog(null,"how much do you want the product to be?"));
           product.setPrice(price);

     int stockLevel = Integer.parseInt( JOptionPane.showInputDialog(null, "what stock level do you want"));
        product.setStockLevel(stockLevel);


     String option = JOptionPane.showInputDialog(null,"which warranty do you want " +  "\n1 6 months"+"\n2 2 years");
      int take = Integer.parseInt(option);


     if (take == 1) {
    product.setwarranty("6 months");
      } 

      else  {
    product.setwarranty("2 years");
       }

       //store the completed product to the next available array position
       products[productCount] = product;

       //increases the product count so the next product uses next position
      productCount = productCount + 1;


      JOptionPane.showMessageDialog(null," your product has been saved successfully");



     }



     public void SearchProduct() {

       String searchCode = JOptionPane.showInputDialog(null,"please enter product code to search");
        
       boolean found = false;

       // goes from all the products that have been saved in the array
       for (int i = 0; i < productCount; i++) {

           // checks if the product code in the current array position matches entered code
           if (products[i].GetProductCode().equals(searchCode)) {

            JOptionPane.showMessageDialog(null,
           "Product Code: " + products[i].GetProductCode() +
          "\nProduct Name: " + products[i].GetProductName() +
          "\nCategory: " + products[i].GetCategories() +
          "\nPrice: " + products[i].GetPrice() +
         "\nStock Level: " + products[i].GetStockLevel() +
          "\nWarranty: " + products[i].Getwarranty() );
           
            found = true;
            break;
        }
       }

         if (found == false) {
        JOptionPane.showMessageDialog(null, "Product code not found.");
        }
    }

     public void UpdateProduct() {

       String updateCode = JOptionPane.showInputDialog(null, "Enter product code to update:");

       // goes through all stored products array
        for (int i = 0; i < productCount; i++) {

         //checks if the current code matches the code entered
    if (products[i].GetProductCode().equals(updateCode)) {


    String newName = JOptionPane.showInputDialog(null,
        "Enter new product name:");

        //update the product new product name using setter
    products[i].setProductName(newName);

    int newChoose = 0;

    while (newChoose < 1 || newChoose > 5) {

       String newCategory = JOptionPane.showInputDialog(null,
    "Select new category:" +
    "\n1 Desktop Computer" +
    "\n2 Laptop" +
    "\n3 Tablet" +
    "\n4 Printer" +
    "\n5 Gaming Console");

    newChoose = Integer.parseInt(newCategory);

   if (newChoose == 1) {
    products[i].setCategories("Desktop Computer");
   } 

   else if (newChoose == 2) {
    products[i].setCategories("Laptop");
   } 

   else if (newChoose == 3) {
    products[i].setCategories("Tablet");
   }

    else if (newChoose == 4) {
    products[i].setCategories("Printer");
   }

    else if (newChoose == 5) {
    products[i].setCategories("Gaming Console");
     }

     else {
        JOptionPane.showMessageDialog(null,  "Invalid category. Please select 1 to 5.");
        }
     }

     double newPrice = Double.parseDouble(
    JOptionPane.showInputDialog(null, "Enter new price:"));

      products[i].setPrice(newPrice);



     int newStockLevel = Integer.parseInt(
    JOptionPane.showInputDialog(null, "Enter new stock level:")
    );

    products[i].setStockLevel(newStockLevel); 

    String newWarranty = JOptionPane.showInputDialog(null,
    "Select new warranty:" +
    "\n1 6 months" +
    "\n2 2 years");

     int newWarrantyChoice = Integer.parseInt(newWarranty);

      if (newWarrantyChoice == 1) {
        products[i].setwarranty("6 months");
      } else  {
       products[i].setwarranty("2 years");
       }

       JOptionPane.showMessageDialog(null,"Product updated successfully");

       }
      }
     }
 
     public void DeleteProduct() {

    String deleteCode = JOptionPane.showInputDialog(null,
        "Enter product code to delete:");

    for (int i = 0; i < productCount; i++) {

        if (products[i].GetProductCode().equals(deleteCode)) {

            int confirm = JOptionPane.showConfirmDialog(null,   "Are you sure you want to delete this product?",  "Confirm Delete",JOptionPane.YES_NO_OPTION );

            if (confirm == JOptionPane.YES_OPTION) {

            for (int j = i; j < productCount - 1; j++) {

            products[j] = products[j + 1];
                }

            productCount = productCount - 1;

                JOptionPane.showMessageDialog(null, "Product deleted successfully");
            }

            return;
        }
    }

    JOptionPane.showMessageDialog(null,
        "Product code not found.");
}
 
     public void  PrintReport() {

        String report = "";//empty string

    for (int i = 0; i < productCount; i++) {

        report += "Product Code: " + products[i].GetProductCode()
                + "\nProduct Name: " + products[i].GetProductName()
                + "\nCategory: " + products[i].GetCategories()
                + "\nPrice: " + products[i].GetPrice()
                + "\nStock Level: " + products[i].GetStockLevel()
                + "\nWarranty: " + products[i].Getwarranty()
                + "\n-------------------------\n";
        }

    JOptionPane.showMessageDialog(null, report);

     }

     public void ExitApplication() {

     }


     //array that store product from 0 up to 9
     ReportData[] products = new ReportData[10];


     //store product 
     int productCount = 0;

     


}
