/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jeuball;

import java.awt.Color;
import java.awt.Graphics;

/**
 *
 * @author Asus
 */
public class RestingState implements BalloonState {
    private Balloon balloon;

    public RestingState(Balloon balloon) {
        this.balloon = balloon;
    }

    @Override
    public void move() {
        // Le ballon ne se déplace pas quand il est en repos
    }

    @Override
    public void display(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillOval(balloon.x, balloon.y, balloon.width, balloon.height);
    }
}
