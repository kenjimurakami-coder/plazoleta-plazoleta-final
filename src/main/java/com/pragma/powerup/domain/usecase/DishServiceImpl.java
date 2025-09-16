package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.api.ICategoryServicePort;
import com.pragma.powerup.domain.api.IDishServicePort;
import com.pragma.powerup.domain.exception.*;
import com.pragma.powerup.domain.model.DishModel;
import com.pragma.powerup.domain.spi.IDishPersistencePort;
import com.pragma.powerup.domain.spi.IRestaurantPersistencePort;
import com.pragma.powerup.domain.spi.IToken;

import java.util.List;

public class DishServiceImpl implements IDishServicePort {

    private final IDishPersistencePort dishPersistencePort;

    private  final IRestaurantPersistencePort restaurantPersistencePort;

    private  final IToken token;

    private  final ICategoryServicePort categoryServicePort;

    public DishServiceImpl(IDishPersistencePort dishPersistencePort, IRestaurantPersistencePort restaurantPersistencePort, IToken token, ICategoryServicePort categoryServicePort) {
        this.dishPersistencePort = dishPersistencePort;
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.token = token;
        this.categoryServicePort = categoryServicePort;
    }

    @Override
    public void saveDish(DishModel dishModel) {
        if(restaurantPersistencePort.getRestaurantById(dishModel.getRestauranteId().getId())==null) throw new RestaurantNotExistException();
        if(categoryServicePort.getCategoryById(dishModel.getCategoriaId().getId())==null) throw new CategoryNotExistException();

        validateOwnerAuthWithOwnerRestaurant(dishModel);

        dishModel.setActivo(true);
        dishPersistencePort.saveDish(dishModel);
    }


    @Override
    public DishModel getDishById(Long id) {
        return dishPersistencePort.getDishById(id);
    }

    private void validateOwnerAuthWithOwnerRestaurant(DishModel dishModel){
        String bearerToken = token.getBearerToken();
        if(bearerToken==null) throw new OwnerNotAuthenticatedException();
        Long idOwnerAuth = token.getUsuarioAutenticadoId(bearerToken);
        Long idOwnerRestaurant =  restaurantPersistencePort.getRestaurantById(dishModel.getRestauranteId().getId()).getIdPropietario();
        if(idOwnerAuth!=idOwnerRestaurant) throw new OwnerAuthMustBeOwnerRestaurantException();
    }


    @Override
    public void deleteDishById(Long id) {
        dishPersistencePort.deleteDishById(id);
    }

    @Override
    public List<DishModel> getAllDishes() {
        return dishPersistencePort.getAllDishes();
    }

    //HU04 UpdateDish

    @Override
    public void updateDish(Long id, DishModel dishModel) {
        DishModel dishModel2 = dishPersistencePort.getDishById(id);
        if(dishModel2==null) throw new DishNotExistException();

        validateOwnerAuthWithOwnerRestaurant(dishModel2);
        dishModel2.setPrecio(dishModel.getPrecio());
        dishModel2.setDescripcion(dishModel.getDescripcion());

        dishPersistencePort.saveDish(dishModel2);
    }
}
