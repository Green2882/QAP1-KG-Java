
public class Time {

    // Set instance variables
    private int hour;
    private int minute;
    private int second;

    // Parameterized constructor for time
    public Time(int hour, int minute, int second) {

        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    // Method to get hour
    public int getHour() {

        return this.hour;
    }

    // Method to get minute
    public int getMinute() {

        return this.minute;
    }

    // Method to get second
    public int getSecond() {

        return this.second;
    }

    // Method to set hour
    public void setHour(int hour) {

        this.hour = hour;
    }

    // Method to set minute
    public void setMinute(int minute) {

        this.minute = minute;
    }

    // Method to set second
    public void setSecond(int second) {

        this.second = second;
    }

    // Method for toString
    public String toString() {

        // Create a hour, minute, and second string and format to leading 0(if required)
        String hourStr = String.format("%02d", this.getHour());
        String minStr = String.format("%02d", this.getMinute());
        String secStr = String.format("%02d", this.getSecond());

        return (hourStr + ":" + minStr + ":" + secStr);

    }

    // Method to go ahead one second
    public void nextSecond() {

        this.second += 1;
    }

    // Method to to back one second
    public void previousSecond() {

        this.second -= 1;
    }
}
