package CapgeminiAssesment28Feb;

import java.util.*;
import java.util.stream.Collectors;

public class StreamApiCarOwner {
    public static void main(String[] args) {
        List<Owner> owners = CarRepository.owners;
        List<Car> cars = CarRepository.cars;

        List<String> noCarOwners = owners.stream()
                .filter(o -> o.getCars() == null)
                .map(o -> o.getName())
                .collect(Collectors.toList());

        System.out.println("Owners with no cars:");
        System.out.println(noCarOwners);

        Map<String, Integer> carCountMap = owners.stream()
                .collect(Collectors.toMap(
                        o -> o.getName(),
                        o -> (o.getCars() == null) ? 0 : o.getCars().size()
                ));
        System.out.println("\nOwner and number of cars:");
        System.out.println(carCountMap);

        List<Car> ownedCars = owners.stream()
                .filter(o -> o.getCars() != null)
                .flatMap(o -> o.getCars().stream())
                .collect(Collectors.toList());

        List<Car> notOwned = cars.stream()
                .filter(c -> !ownedCars.contains(c))
                .collect(Collectors.toList());

        System.out.println("\nCars not owned by anyone:");
        System.out.println(notOwned);
    }
}