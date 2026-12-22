package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = List.of(
            new Car("Toyota", 2, 2000),
            new Car("Nissan", 3, 2005),
            new Car("Mazda", 4, 2010),
            new Car("Subaru", 5, 2015),
            new Car("Honda", 6, 2020)
    );

    @Override
    public List<Car> getCars(int count) {
        if (count < 1) {
            return List.of();
        }
        List<Car> returncars = cars.stream().limit(count).toList();
        return returncars;
    }
}
