package exercici2;


import java.util.Map;

/**
* De la parella donada, retorna en majúscules el seu "value" si el seu "key" és igual a "searchKey"
* - Quan la parella val null, retorna null.
* - Quan la "key" no siga igual a "searchKey", retorna null.
* - Quan la "key" siga igual a "searchKey" retorna el seu "value" en majúscules. (controlant que el value no siga null).
* 
* Es demana reimplementar el mètode utilitzant Optional i programació funcional en comptes d'imperativa.
*/

public class EvitaNPE {
    public static String upperCaseValue(Map.Entry<String, String> pair, String searchKey){
        if(pair==null){
            return null;
        }
        
        if(searchKey.equalsIgnoreCase(pair.getKey()) && pair.getValue()!= null){
            return pair.getValue().toUpperCase();
        }
        
        return null;
    }
}
