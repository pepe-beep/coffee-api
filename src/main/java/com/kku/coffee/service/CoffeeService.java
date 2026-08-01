package com.kku.coffee.service;

import com.kku.coffee.model.Coffee;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {
    private List<Coffee> coffees = new ArrayList<>();
    private long nextId = 3;

    public CoffeeService() {
        coffees.add(new Coffee(1L, "Espresso", 45.0));
        coffees.add(new Coffee(2L, "Latte", 55.0));
    }

    public List<Coffee> getAllCoffees() {
        return coffees;
    }

    public Coffee getById(long id) {
        for (Coffee c : coffees) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Coffee addCoffee(Coffee coffee) {
        coffee.setId(nextId++);
        coffees.add(coffee);
        return coffee;
    }

    public Coffee updateCoffee(long id, Coffee updatedCoffee) {
        for (Coffee c : coffees) {
            if (c.getId() == id) {
                c.setName(updatedCoffee.getName());
                c.setPrice(updatedCoffee.getPrice());
                return c;
            }
        }
        return null;
    }

    public boolean deleteCoffee(long id) {
        for (int i = 0; i < coffees.size(); i++) {
            if (coffees.get(i).getId() == id) {
                coffees.remove(i);
                return true;
            }
        }
        return false;
    }
}
