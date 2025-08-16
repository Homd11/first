package Task10;

import java.util.*;
import java.util.stream.Collectors;
import java.util.AbstractMap;

public class Main {
    public static void main(String[] args) {
        Country usa = new Country("US", "United States", "North America", 9833517, 331000000, 21433226, 1);
        Country france = new Country("FR", "France", "Europe", 551695, 67000000, 2715518, 2);
        Country japan = new Country("JP", "Japan", "Asia", 377975, 125800000, 5064873, 3);

        City ny = new City(4, "New York", 8419000, "US");
        City la = new City(5, "Los Angeles", 3980000, "US");
        City dc = new City(1, "Washington D.C.", 705000, "US");
        usa.addCity(ny); usa.addCity(la); usa.addCity(dc);

        City paris = new City(2, "Paris", 2148000, "FR");
        City lyon = new City(6, "Lyon", 515695, "FR");
        france.addCity(paris); france.addCity(lyon);

        City tokyo = new City(3, "Tokyo", 13960000, "JP");
        City osaka = new City(7, "Osaka", 2691000, "JP");
        japan.addCity(tokyo); japan.addCity(osaka);

        List<Country> countries = Arrays.asList(usa, france, japan);

        System.out.println("Highest populated city of each country:");
        countries.forEach(c -> c.getCities().stream()
            .max(Comparator.comparingInt(City::getPopulation))
            .ifPresent(max -> System.out.println(c.getName() + ": " + max.getName())));

        System.out.println("\nMost populated city of each continent:");
        countries.stream()
            .flatMap(c -> c.getCities().stream().map(city -> new AbstractMap.SimpleEntry<>(c.getContinent(), city)))
            .collect(Collectors.groupingBy(Map.Entry::getKey,
                    Collectors.mapping(Map.Entry::getValue, Collectors.toList())))
            .forEach((continent, cities) -> {
                cities.stream().max(Comparator.comparingInt(City::getPopulation))
                        .ifPresent(max -> System.out.println(continent + ": " + max.getName()));
            });

        System.out.println("\nHighest populated capital city:");
        countries.stream()
            .map(c -> c.getCities().stream()
                .filter(city -> city.getId() == c.getCapital())
                .findFirst().orElse(null))
            .filter(Objects::nonNull)
            .max(Comparator.comparingInt(City::getPopulation))
            .ifPresent(maxCapital -> System.out.println(maxCapital.getName()));
    }
}
