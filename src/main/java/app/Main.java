
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import controller.MahasiswaController;
import view.MahasiswaView;

/**
 *
 * @author ibnuf
 */
public class Main {

    public static void main(String[] args) {

        // 1. Instansiasi jendela GUI View
        MahasiswaView view = new MahasiswaView();

        // 2. Hubungkan View dengan Controller
        new MahasiswaController(view);

        // 3. Tampilkan jendela GUI ke layar komputer
        view.tampilkan();
    }
}
