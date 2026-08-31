public class ReportData {

  //variables to store the data
    private String ProductCode;
    private String ProductName;
    private String Categories;
    private double Price;
    private int StockLevel;
    private String Warranty;

    // getter for productcode , returns the product cod
    public String GetProductCode() {
        return ProductCode;
    }

    public String GetProductName() {
        return ProductName;
    }

    public String GetCategories() {
        return Categories;
    }

    public double GetPrice() {
        return Price;
    }

    public int GetStockLevel() {
        return StockLevel;
    }

    public String Getwarranty() {
        return Warranty;
    }


    // setter for product code, stores a new product code
    public void setProductCode(String setProductCode) {
        ProductCode = setProductCode;
    }

    public void setProductName(String setProductName) {
        ProductName = setProductName;
    }

    public void setCategories(String setCategories) {
        Categories = setCategories;
    }

    public void setPrice(double setPrice) {
        Price = setPrice;
    }

    public void setStockLevel(int setStockLevel) {
        StockLevel = setStockLevel;
    }

    public void setwarranty(String setWarranty) {
        Warranty = setWarranty;
    }
}