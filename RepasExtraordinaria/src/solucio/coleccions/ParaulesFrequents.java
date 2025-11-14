/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package solucio.coleccions;

import coleccions.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author jmas
 */
public class ParaulesFrequents {

    public static Map<String, Integer> trobarParaulesFrequents(String text) {
        Map<String, Integer> freqParaules = new LinkedHashMap<>();
        text = text.toLowerCase();
        String[] paraules = text.split("\\s+");

        for (String paraula : paraules) {
            int freq = 0;
            if (freqParaules.containsKey(paraula)) {
                freq = freqParaules.get(paraula);
            }
            freqParaules.put(paraula, freq + 1); 
        }

        return freqParaules;
    }
}
