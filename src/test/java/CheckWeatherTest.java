import org.example.util.RandomNumber;
import org.example.page.WeatherPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


public class CheckWeatherTest extends BaseTest {
    WeatherPage weatherPage;

    @BeforeEach
    public void setUp() {
        weatherPage = new WeatherPage(page);
    }

    @Test
    @DisplayName("Check weather information for random city")
    public void checkWeatherForCity() throws IOException {
        List<String> cityList = Files.readAllLines(Path.of("src/main/resources/cities.txt"));

        int cityIndex = RandomNumber.getRandomNumber(0, cityList.size());
        String city = cityList.get(cityIndex);

        //WHEN search for city and take 1 result from search list
        weatherPage.fillSearchBox(city)
                .selectCityFromResultByIndex(0);

        //AND get temperature for selected city
        String temperature = weatherPage.getTemperature();

        String actualCity = weatherPage.getCityName();
        //THEN selected city is displayed
        assertThat(actualCity)
                .as(String.format("Weather for city %s is not displayed", city))
                .isEqualTo(city);

        System.out.println(String.format("Current temperature for city %s is %s", city, temperature));
    }

    @Test
    @DisplayName("Check weather information for Kraków")
    public void checkWeatherForCracow() {
        WeatherPage weatherPage = new WeatherPage(page);

        //WHEN search for city and select "Kraków, gm. Kraków, pow. Kraków" from list
        weatherPage.fillSearchBox("Kraków")
                .selectCityFromResultByText("Kraków, gm. Kraków, pow. Kraków");

        //AND get temperature for city
        String temperature = weatherPage.getTemperature();

        //THEN selected city is displayed
        assertThat(weatherPage.getCityName())
                .as("Weather for city Kraków is not displayed")
                .isEqualTo("Kraków");

        //THEN print temperature on console
        System.out.println(String.format("Current temperature for city %s is %s", "Kraków", temperature));
    }
}
