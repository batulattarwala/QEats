package com.crio.qeats.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
@Data
public class Menu {
    private String restaurantId;
    private List<Item> items;  
}
