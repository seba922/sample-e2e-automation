package org.example.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class WeatherPage {
    private final Locator input;
    private final Locator searchResult;
    private final Locator temperature;
    private final Locator cityName;

    public WeatherPage(Page page) {
        this.input = page.locator("(//input[@role='searchbox'])[1]");
        this.searchResult = page.locator("//li[@role='option']");
        this.temperature = page.locator("//div[@class='temperature--font ng-star-inserted']");
        this.cityName = page.locator("//div[starts-with(@class, 'location-info')]//h1");
    }

    public WeatherPage fillSearchBox(String cityName) {
        input.fill(cityName);

        return this;
    }

    public WeatherPage selectCityFromResultByText(String cityName) {
        searchResult.filter(new Locator.FilterOptions().setHasText(cityName))
                .click();

        return this;
    }

    public WeatherPage selectCityFromResultByIndex(int index) {
        searchResult.nth(1).waitFor();
        searchResult.all().get(index).click();

        return this;
    }

    public String getTemperature() {
        return temperature.textContent();
    }

    public String getCityName() {
        return cityName.textContent();
    }
}
