package com.crio.qeats.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
@Data
@AllArgsConstructor
public class MenuEntity {
 private String restaurantId;
 private List<ItemEntity> items;
}
