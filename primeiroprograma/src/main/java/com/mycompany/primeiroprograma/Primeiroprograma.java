/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.primeiroprograma;

import java.util.Date;
import java.util.Locale;
import java.awt.Toolkit;
/**
 *
 * @author lrodr
 */
public class Primeiroprograma {

    public static void main(String[] args) {
        Date data = new Date();
        Locale local = Locale.getDefault();
        Toolkit screen = Toolkit.getDefaultToolkit();
        int h = screen.getScreenSize().height;
        int w = screen.getScreenSize().width;
        
        System.out.println(data.toString());
        System.out.println("Seu sistema está em " + local.getDisplayLanguage());
        System.out.println("Seu sistema está em resolução " + h + " x " + w);
    }
}