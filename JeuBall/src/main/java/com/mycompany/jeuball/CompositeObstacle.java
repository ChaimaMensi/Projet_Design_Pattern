/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jeuball;

/**
 *
 * @author Asus
 */
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class CompositeObstacle extends GameObject {
    private List<GameObject> obstacles = new ArrayList<>();

    public List<GameObject> getObstacles() {
        return obstacles;
    }
  
    
    public void add(GameObject obstacle) {
        obstacles.add(obstacle);
    }

    @Override
    public void draw(Graphics g) {
        for (GameObject obstacle : obstacles) {
            obstacle.draw(g);  // Dessine chaque obstacle ou groupe d'obstacles
        }
    }
}
