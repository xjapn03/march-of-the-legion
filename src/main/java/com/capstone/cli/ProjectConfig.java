package com.capstone.cli;

import java.util.List;

public record ProjectConfig(
    String algorithm,      
    String type,           
    String orientation,    
    List<Integer> units,   
    int fieldSize          
) {
}