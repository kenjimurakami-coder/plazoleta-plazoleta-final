package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.api.IRestaurantServicePort;
import com.pragma.powerup.domain.exception.OwnerMustOnlyOwnARestaurantException;
import com.pragma.powerup.domain.exception.UserMustBeOwnerException;
import com.pragma.powerup.domain.exception.UserNotExistException;
import com.pragma.powerup.domain.model.RestaurantModel;
import com.pragma.powerup.domain.model.UserModel;
import com.pragma.powerup.domain.spi.IRestaurantPersistencePort;
import com.pragma.powerup.domain.spi.IUserFeignClientPort;

import java.util.List;

public class RestaurantServiceImpl implements IRestaurantServicePort {

    private  final IRestaurantPersistencePort restaurantPersistencePort;

    private  final IUserFeignClientPort userFeignClient;

    public RestaurantServiceImpl(IRestaurantPersistencePort restaurantPersistencePort, IUserFeignClientPort userFeignClient) {
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.userFeignClient = userFeignClient;
    }

    @Override
    public void saveRestaurant(RestaurantModel restaurantModel) {
        boolean existUser = userFeignClient.existsUserById(restaurantModel.getIdPropietario());
        if (!existUser) throw new UserNotExistException();
        UserModel user = userFeignClient.getUserById(restaurantModel.getIdPropietario());
        if (user.getRol().getId() != 2) throw new UserMustBeOwnerException();

        RestaurantModel restaurantModel2 =restaurantPersistencePort.getRestaurantByIdPropietario(user.getId());
        if(restaurantModel2 != null) throw new OwnerMustOnlyOwnARestaurantException();

        restaurantPersistencePort.saveRestaurant(restaurantModel);
    }

    @Override
    public RestaurantModel getRestaurantById(Long id) {
        return restaurantPersistencePort.getRestaurantById(id);
    }

    @Override
    public RestaurantModel getRestaurantByIdPropietario(Long id_propietario) {
        return restaurantPersistencePort.getRestaurantByIdPropietario(id_propietario);
    }

    @Override
    public List<RestaurantModel> getAllRestaurants() {
        return restaurantPersistencePort.getAllRestaurants();
    }

    @Override
    public void deleteRestaurantById(Long id) {
        restaurantPersistencePort.deleteRestaurantById(id);
    }
}
