/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jeuball;

import java.awt.Graphics;

/**
 *
 * @author Asus
 */
public interface BalloonState {
    void move();  // Le mouvement du ballon dans cet état
    void display(Graphics g);  // Affichage du ballon dans cet état
}
