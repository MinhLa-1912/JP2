package main;

public class HoDan {
    private String number;
    private String name;
    private int month;
    private int electricUsed;
    private int totalPrice;

    public HoDan(String number, String name, int month, int electricUsed) {
        this.number = number;
        this.name = name;
        this.month = month;
        this.electricUsed = electricUsed;
        this.totalPrice = electricUsed * 2500;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getElectricUsed() {
        return electricUsed;
    }

    public void setElectricUsed(int electricUsed) {
        this.electricUsed = electricUsed;
        this.totalPrice = electricUsed * 2500;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return "HoDan{" +
                "number='" + number + '\'' +
                ", name='" + name + '\'' +
                ", month=" + month +
                ", electricUsed=" + electricUsed +
                ", totalPrice=" + totalPrice +
                '}';
    }
}


