
/*
 *
 *  * Copyright (c) Crio.Do 2019. All rights reserved
 *
 */

package com.crio.qeats.services;

import com.crio.qeats.dto.Item;
import com.crio.qeats.dto.Menu;
import com.crio.qeats.dto.Restaurant;
import com.crio.qeats.exchanges.GetRestaurantsRequest;
import com.crio.qeats.exchanges.GetRestaurantsResponse;
import com.crio.qeats.models.MenuEntity;
// import com.crio.qeats.repositoryservices.MenuRepositoryService;
import com.crio.qeats.repositoryservices.RestaurantRepositoryService;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class RestaurantServiceImpl implements RestaurantService {

  private final Double peakHoursServingRadiusInKms = 3.0;
  private final Double normalHoursServingRadiusInKms = 5.0;
  @Autowired
  private RestaurantRepositoryService restaurantRepositoryService;
  // @Autowired
  // private MenuRepositoryService menuRepositoryService;

  // TODO: CRIO_TASK_MODULE_RESTAURANTSAPI - Implement findAllRestaurantsCloseby.
  // Check RestaurantService.java file for the interface contract.
  @Override
  public GetRestaurantsResponse findAllRestaurantsCloseBy(
      GetRestaurantsRequest getRestaurantsRequest, LocalTime currentTime) {
double servingRadiusInKm;
double Latitude=getRestaurantsRequest.getLatitude();
double Longitude=getRestaurantsRequest.getLongitude();
boolean isPeakHour = 
    (!currentTime.isBefore(LocalTime.of(8, 0)) && currentTime.isBefore(LocalTime.of(10, 0))) ||
    (!currentTime.isBefore(LocalTime.of(13, 0)) && currentTime.isBefore(LocalTime.of(14, 0))) ||
    (!currentTime.isBefore(LocalTime.of(19, 0)) && currentTime.isBefore(LocalTime.of(21, 0)));
if(isPeakHour)
{
servingRadiusInKm=peakHoursServingRadiusInKms;
}
else
{
  servingRadiusInKm=normalHoursServingRadiusInKms;
}
List<Restaurant>restaurants=restaurantRepositoryService.findAllRestaurantsCloseBy(Latitude, Longitude, currentTime, servingRadiusInKm);
GetRestaurantsResponse getRestaurantsResponse=new GetRestaurantsResponse(restaurants);
     return getRestaurantsResponse;
  }
  // @Override
  // public Menu getMenuForRestaurant(String restaurantId) {
  //   if (restaurantId == null || restaurantId.trim().isEmpty()) {
  //     return null;
  //   }
  
  //   // Dummy data (you can later replace this with a repository lookup)
  //   //List<Item> items = new ArrayList<>();
    
  //   Menu menu = menuRepositoryService.getMenuForRestaurant(restaurantId);
  //   return menu;
  // }
  

}

