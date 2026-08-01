package com.kku.coffee.controller;

import com.kku.coffee.model.Coffee;
import com.kku.coffee.service.CoffeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/coffees")
public class CoffeeController {
    
    private final CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping
    public List<Coffee> getAll() {
        return coffeeService.getAllCoffees();
    }

    @GetMapping("/{id}")
    public Coffee getById(@PathVariable long id) {
        Coffee coffee = coffeeService.getById(id);
        if (coffee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Coffee not found");
        }
        return coffee;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Coffee add(@RequestBody Coffee coffee) {
        return coffeeService.addCoffee(coffee);
    }

    @PutMapping("/{id}")
    public Coffee update(@PathVariable long id, @RequestBody Coffee coffee) {
        Coffee updatedCoffee = coffeeService.updateCoffee(id, coffee);
        if (updatedCoffee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Coffee not found for update");
        }
        return updatedCoffee;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        boolean isRemoved = coffeeService.deleteCoffee(id);
        if (!isRemoved) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Coffee not found for deletion");
        }
    }
}
