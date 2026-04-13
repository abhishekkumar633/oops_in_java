import java.util.Scanner;

class Call {
    protected int duration;  // protected so child classes can access

    public Call(int duration) {
        this.duration = duration;
    }

    public double calculate_bill() {
        return 0.0;
    }
}

class Local extends Call {

    public Local(int duration) {
        super(duration);
    }

    @Override
    public double calculate_bill() {
        int unit = (int) Math.ceil(duration / 3.0);
        double rate = 1.0;
        return unit * rate;
    }
}

class Std extends Call {
    private String time_of_call;
    private String origin_of_code;
    private String destination_of_code;

    public Std(int duration, String origin_of_code, String destination_of_code, String time_of_call) {
        super(duration);
        this.origin_of_code = origin_of_code;
        this.destination_of_code = destination_of_code;
        this.time_of_call = time_of_call.toLowerCase();
    }

    @Override
    public double calculate_bill() {
        double base_rate = 2.0;

        switch (time_of_call) {
            case "day":
                base_rate *= 1.0;
                break;
            case "evening":
                base_rate *= 0.75;
                break;
            case "night":
                base_rate *= 0.5;
                break;
            default:
                base_rate *= 1.0;
        }

        return duration * base_rate;
    }
}

public class Main {
    public static void main(String[] args) {

        Call local = new Local(7);  // 7 minutes local call
        Call std = new Std(10, "011", "022", "night");  // 10 min STD call

        System.out.println("Local Call Bill: ₹" + local.calculate_bill());
        System.out.println("STD Call Bill: ₹" + std.calculate_bill());
    }
}