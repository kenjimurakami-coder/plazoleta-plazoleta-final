package com.pragma.powerup.domain.api;

import com.pragma.powerup.domain.model.DishModel;

import java.util.List;

public interface IDishServicePort {

    void saveDish(DishModel dishModel);

    List<DishModel> getAllDishes();

    DishModel getDishById(Long id);

    void deleteDishById(Long id);

    //HU04 UpdateDish

    void updateDish(Long id, DishModel dishModel);
}
