import java.util.Scanner;

public class project1 {

    static public void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //the default status (medium difficulity)
        int Tavg = 15, A = 6;
        double targetTemp = 22.0, K = 0.08, G = 1.0;
        String roomName = "Room1", difficulity = "Medium";

        //starting the loop
        int menuChoice;
        do {
            //starting with the menu 
            System.out.print("\n-----------------------------");//organizing
            System.out.println("\t\n****THE MENU****");
            System.out.print(" 1-Change the room name. "
                    + "\n 2-Set target temperature (C)."
                    + "\n 3-Set difficulty/insultion."
                    + "\n 4-Start 1-month stimulation."
                    + "\n 5-Exit.\n");
            System.out.print("**Enter your choice: ");
            menuChoice = in.nextInt();
            System.out.print("\n-----------------------------\n");
            in.nextLine(); //to store the enter

            switch (menuChoice) {
                case 1:
                    System.out.print("\nEnter the room name: ");
                    roomName = in.nextLine();
                    break;
                case 2:
                    System.out.print("\nEnter the target temperature: ");
                    targetTemp = in.nextDouble();
                    break;
                case 3:
                    System.out.print("\n**The difficulty**"
                            + "\n1-Easy."
                            + "\n2-Medium."
                            + "\n3-Hard.\n ");
                    System.out.print("**Enter your choice: ");

                    switch (in.nextInt()) {
                        case 1:
                            Tavg = 28;
                            A = 5;
                            K = 0.05;
                            G = 1.2;
                            difficulity = "Easy";//summer 
                            break;
                        case 2:
                            Tavg = 15;
                            A = 6;
                            K = 0.08;
                            G = 1.0;
                            difficulity = "Medium";//spring/autumn 
                            break;
                        case 3:
                            Tavg = 5;
                            A = 7;
                            K = 0.12;
                            G = 0.8;
                            difficulity = "Hard";//winter 
                            break;
                        default:
                            System.out.println("INVALID CHOICE!");
                            System.exit(0);
                    }
                    break;
                case 4:
                    int comfortHours = 1;//as TinPerHour=targetTemp in the first hour
                    int heaterState = 0;
                    int heaterONHours = 0;
                    double ToutPerHour;
                    double TinNextHour;
                    double comfortPercentage = 0;
                    double TinPerHour = targetTemp;
                    //the room intialized to the target so the heater is OFF
                    double sumOfTout = 0;
                    double energyUsage = 0;
                    //setting the 1st hour temp as a refference
                    double maxTin = targetTemp;
                    double minTin = targetTemp;

                    // a while loop to for each hour 
                    int h = 1;
                    while (h <= 720) {
                        //the outer tempereture
                        double noise = (Math.random() * 3) - 1.5; //[-1.5,1.5)
                        ToutPerHour = Tavg + A * Math.sin((2 * Math.PI * (h % 24)) / 24.0) + noise;
                        sumOfTout += ToutPerHour;

                        //the indoor temp
                        TinNextHour = TinPerHour + K * (ToutPerHour - TinPerHour) + G * heaterState;

                        //heater control
                        if (TinPerHour < (targetTemp - 0.3)) {//heater on
                            heaterState = 1;
                            heaterONHours++;
                        } else if (TinPerHour > (targetTemp + 0.3))//heater off
                        {
                            heaterState = 0;
                        } else {
                        } //otherwise do nothing keep the previous state

                        //max and min room temp
                        if (TinNextHour > maxTin) {
                            maxTin = TinNextHour;
                        }
                        if (TinNextHour < minTin) {
                            minTin = TinNextHour;
                        }

                        //comfort hour counter
                        if (Math.abs(TinNextHour - targetTemp) <= 1.0) {
                            comfortHours++;
                        }

                        //initializing the constatnts
                        final double Pbase = 1.0, alpha = 0.20;
                        //energy usage
                        if (heaterState == 1) {
                            if (targetTemp > TinNextHour) {
                                energyUsage += Pbase + alpha * (targetTemp - TinNextHour);
                            } else {
                                energyUsage += Pbase + alpha * 0;
                            }
                        } else {
                            energyUsage += 0;
                        }

                        //shifting hours
                        TinPerHour = TinNextHour;

                        h++;
                    }

                    //the perecentage to the nearest 2 deciamal
                    comfortPercentage = Math.round(((comfortHours / 720.0) * 100) * 100.0) / 100.0;

                    System.out.print("****Smart Thermostat Report****"
                            + "\nRoom:" + roomName
                            + "\nTarget: " + targetTemp + " C"
                            + "\nDifficulty: " + difficulity + " (K= " + K + " G= " + G + ")\n");
                    System.out.print("\nHours simulated: 720"
                            + "\nHeater ON hours: " + heaterONHours);
                    System.out.printf("\nTotal energy used: %.2f kWh\n", energyUsage);
                    System.out.printf("\nOutdoor temperature (C): "
                            + "\n avg= %.2f C\n", (sumOfTout / 720));
                    System.out.printf("\nIndoor temperature (C): "
                            + "\n min= %.1f\tmax= %.1f", minTin, maxTin);
                    System.out.print("\nComfort hours (±1.0C): " + comfortHours);
                    System.out.print("\t(" + comfortPercentage + "%)");
                    System.out.print("\n ****Simulation complete****");
                    System.out.print("\n-----------------------------\n");
                    System.out.println("\n1-Return to the menu."
                            + "\n2-Exit.");
                    System.out.print("\n**Enter your choice: ");
                    switch (in.nextInt()) {
                        case 1:
                            break;
                        case 2:
                            System.exit(0);
                        default:
                            System.out.println("\tINVALID CHOICE!");
                            System.exit(0);
                    }
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("INVALID CHOICE!");
                    System.exit(0);

            }

        } while (menuChoice != 5);
    }
}
