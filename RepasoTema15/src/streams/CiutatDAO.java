/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streams;

import java.util.List;

public class CiutatDAO {
    public static List<Ciutat> getAll() {
        return List.of(
                new Ciutat("Barcelona", "Barcelona", List.of(10.0, 11.0, 9.0, 12.0, 11.5, 10.5, 10.0), List.of(20.0, 21.0, 19.0, 22.0, 21.5, 20.5, 19.5)),
                new Ciutat("Madrid", "Madrid", List.of(8.0, 9.5, 7.5, 10.0, 9.0, 8.5, 8.0), List.of(18.0, 19.5, 17.5, 20.0, 19.0, 18.5, 18.0)),
                new Ciutat("Valencia", "Valencia", List.of(12.5, 13.0, 11.5, 14.0, 13.5, 13.0, 12.5), List.of(22.5, 23.0, 21.5, 24.0, 23.5, 23.0, 22.5)),
                new Ciutat("Sevilla", "Sevilla", List.of(15.0, 16.0, 14.5, 17.0, 16.5, 16.0, 15.5), List.of(25.0, 26.0, 24.5, 27.0, 26.5, 26.0, 25.5)),
                new Ciutat("Petrer", "Alacant", List.of(17.5, 18.5, 17.0, 19.0, 18.5, 18.0, 17.5), List.of(27.5, 28.5, 27.0, 29.0, 28.5, 28.0, 27.5)),
                new Ciutat("Novelda", "Alacant", List.of(8.0, 9.0, 7.5, 10.0, 9.5, 9.0, 8.5), List.of(18.0, 19.0, 17.5, 20.0, 19.5, 19.0, 18.5)),
                new Ciutat("Elda", "Alacant", List.of(14.0, 15.0, 13.5, 16.0, 15.5, 15.0, 14.5), List.of(24.0, 25.0, 23.5, 26.0, 25.5, 25.0, 24.5)),
                new Ciutat("Getafe", "Madrid", List.of(16.0, 17.0, 15.5, 18.0, 17.5, 17.0, 16.5), List.of(26.0, 27.0, 25.5, 28.0, 27.5, 27.0, 26.5)),
                new Ciutat("Sabadell", "Barcelona", List.of(10.5, 11.5, 10.0, 12.0, 11.5, 11.0, 10.5), List.of(20.5, 21.5, 20.0, 22.0, 21.5, 21.0, 20.5)),
                new Ciutat("Badalona", "Barcelona", List.of(14.5, 15.5, 14.0, 16.0, 15.5, 15.0, 14.5), List.of(24.5, 25.5, 24.0, 26.0, 25.5, 25.0, 24.5))
        );
    }
}
