public class WeatherDataTracker {
    public static void main(String[] args) {
        double[][] temperatures = {
            {17.5, 18.0, 15.5, 10.0, 9.0, 13.5, 15.0}, 
            {40.0, 43.5, 45.0, 42.0, 49.5, 40.0, 47.5}, 
            {28.0, 30.5, 33.0, 29.0, 25.5, 27.0, 31.5}  
        };

        double[] aveTemp = new double[3];
        double[] highTemp = new double[3];

        for (int city = 0; city < temperatures.length; city++) {
            double total = 0;
            double highest = temperatures[city][0];

            for (int day = 0; day < temperatures[city].length; day++) {
                total += temperatures[city][day];
                
                if (temperatures[city][day] > highest) {
                    highest = temperatures[city][day];
                }
            }

            aveTemp[city] = total / temperatures[city].length;
            highTemp[city] = highest;
        }

        for (int city = 0; city < 3; city++) {
            System.out.printf("City %d - Average Temperature: %.2f, Highest Temperature: %.2f\n",
                    city + 1, aveTemp[city], highTemp[city]);
        }
    }
}

//Weather Data Tracker
//Objective: Track daily temperature data for multiple cities and analyze the temperature trends.

//Scenario: You are working for a meteorological department that tracks the daily temperatures for 3 cities over a week (7 days). You need to store the temperature data, calculate the average temperature for each city, and find the highest temperature recorded during the week for each city.

//Task:
//Use a two-dimensional array to store the daily temperature readings for 3 cities over 7 days.
//Calculate the average temperature for each city.
//Find the highest temperature recorded for each city.