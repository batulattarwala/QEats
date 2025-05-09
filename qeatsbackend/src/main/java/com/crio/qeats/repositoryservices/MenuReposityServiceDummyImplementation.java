// import java.util.concurrent.atomic.AtomicInteger;
// import com.crio.qeats.dto.Item;
// import com.crio.qeats.dto.Menu;

// class MenuRepositoryServiceImplemenation implements MenuRepositoryService
// {

//     @Override
//     public Menu getMenuForRestaurant(String restaurantId) {
//         AtomicInteger itemId=new AtomicInteger(0);
//         // TODO Auto-generated method stub
//         Menu menu=new Menu();
//         menu.setRestaurantId(restaurantId);
//         for(Item item:menu.getItems())
//         {
//           item.setId(restaurantId);
//           item.setItemId(String.valueOf(itemId.incrementAndGet()));
//         }
//         return menu;
//     }

// }