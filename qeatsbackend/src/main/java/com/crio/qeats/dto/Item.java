package com.crio.qeats.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
import javax.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
public class Item {
    @Id
    private String id;
  
    @NotNull
    private String itemId;
  
    @NotNull
    private String name;
  
    @NotNull
    private String imageUrl;
  
    @NotNull
    private Double price;
  
    @NotNull
    private List<String> attributes = new ArrayList<>();  
    
}
