
public class Date {

    // Set instance variables
    private int day;
    private int month;
    private int year;

    // Parameterized constructor for a date
    public Date(int day, int month, int year) {

        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Method to get day
    public int getDay() {

        return this.day;
    }

    // Method to get month
    public int getMonth() {

        return this.month;
    }

    // Method to get year
    public int getYear() {

        return this.year;
    }

    // Method to set day
    public void setDay(int day) {

        this.day = day;
    }

    // Method to set month
    public void setMonth(int month) {

        this.month = month;
    }

    // Method to set year
    public void setYear(int year) {

        this.year = year;
    }

    // Method to set date
    public void setDate(int day, int month, int year) {

        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Method for to string
    public String toString() {

        // Create a day and month string and format to have leading 0(if required)
        String dayStr = String.format("%02d", this.getDay());
        String monthStr = String.format("%02d", this.getMonth());

        return (dayStr + "/" + monthStr + "/" + this.getYear());
    }
}
