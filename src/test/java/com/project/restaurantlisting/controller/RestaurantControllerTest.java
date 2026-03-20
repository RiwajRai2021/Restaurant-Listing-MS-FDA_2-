package com.project.restaurantlisting.controller;

import com.project.restaurantlisting.dto.RestaurantDTO;
import com.project.restaurantlisting.entity.Restaurant;
import com.project.restaurantlisting.mapper.RestaurantMapper;
import com.project.restaurantlisting.repository.RestaurantRepo;
import com.project.restaurantlisting.service.RestaurantService;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class RestaurantControllerTest {

    @Mock
    RestaurantRepo restaurantRepo;

    @InjectMocks
    RestaurantController restaurantController;

    @Mock
    RestaurantService restaurantService;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this); // in order for Mock and InjectMocks annotations to take effect
    }

    @Test
    public void testFetchAllRestaurants(){
        //Mock the service behavior
        List<RestaurantDTO>mockRestaurants = Arrays.asList(
                new RestaurantDTO(1, "Restaurant 1", "Address 1", "city 1", "Desc 1"),
                new RestaurantDTO(2, "Restaurant 2", "Address 2","city 2", "Desc 2")
        );
        when(restaurantService.findAllRestaurants()).thenReturn(mockRestaurants);

        //Call the service method
        ResponseEntity<List<RestaurantDTO>>response = restaurantController.fetchAllRestaurants();

        //Verify the result
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockRestaurants,response.getBody());


        //Verify that the repository method was called
        verify(restaurantService, times(1)).findAllRestaurants();

    }
    @Test
    public void testFindRestaurantById(){
        //Create a mock restaurant ID
        Integer mockRestaurantId = 1;

        //Create a mock restaurant to be returned by the service
        RestaurantDTO mockRestaurant = new RestaurantDTO(1,"Restaurant 1", "Address 1", "city 1", "Desc 1");

        //Mock the service behavior
        when(restaurantService.addRestaurantInDB(mockRestaurant)).thenReturn(mockRestaurant);

        //Call the controller method
        ResponseEntity<RestaurantDTO>response = restaurantController.saveRestaurant(mockRestaurant);

        //Verify the response
        assertEquals(HttpStatus.CREATED,response.getStatusCode());
        assertEquals(mockRestaurant, response.getBody());

        //verify that the service method was called
        verify(restaurantService,times(1)).addRestaurantInDB(mockRestaurant);

    }

    @Test
    public void testSaveRestaurant(){

        //Create a mock restaurant to be saved
        RestaurantDTO mockRestaurant = new RestaurantDTO(1, "Restaurant 1", "Address 1", "city 1", "Desc 1");

        //Mock the service behavior
        when(restaurantService.addRestaurantInDB(mockRestaurant)).thenReturn(mockRestaurant);

        //Call the controller method
        ResponseEntity<RestaurantDTO>response = restaurantController.saveRestaurant(mockRestaurant);

        //Verify the response
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(mockRestaurant,response.getBody());

        //Verify that the service method was called
        verify(restaurantService, times(1)).addRestaurantInDB(mockRestaurant);
    }

}
