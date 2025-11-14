/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import dao.DepartamentsDAO;
import dao.EmpleatsDAO;
import dto.Departament;
import dto.Empleat;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 *
 * @author jmas
 */
public class Main {
   

    public static void main(String[] args) {
        // 1.- Imprimeix el primer empleat trobat amb més de 50 anys
        System.out.println("1- Imprimeix el primer empleat trobat amb més de 50 anys: ");
        EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() > 50)
                .findFirst()
                .ifPresent(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 2. Imprimeix true si tots els empleats son majors d'edat i false en cas contrari
        System.out.println("(2- Imprimeix true si tots els empleats son majors d'edat i false en cas contrari)");
        boolean todosMayoresDeEdad = EmpleatsDAO.getEmpleats()
                .stream()
                .allMatch(e -> e.getEdat() >= 18);
        System.out.println("¿Son todos los empleados mayores de edad? " + todosMayoresDeEdad);
        //Es lo que he entendido como el caso contrario
        boolean menores = EmpleatsDAO.getEmpleats()
                .stream()
                .noneMatch(e -> e.getEdat() >= 18);
        System.out.println("¿Son todos los empleados menores de edad? " + menores);
        System.out.println("----------------------------------------------------------");
        // 3. Imprimeix true si hi ha algun empleat major de 65 anys i false en cas contrari
        System.out.println("(3- Imprimeix true si hi ha algun empleat major de 65 anys i false en cas contrari)");
        boolean mayorDe65 = EmpleatsDAO.getEmpleats()
                .stream()
                .anyMatch(e -> e.getEdat() > 65);
        System.out.println("¿Hay empleados mayores de 65? " + mayorDe65);
        //En el caso contrario ya indicaría que es false
        System.out.println("----------------------------------------------------------");
        // 4. Imprimeix el número d'empleats que tenen més de 50 anys
        System.out.println("(4- Imprimeix el número d'empleats que tenen més de 50 anys)");
        long numMayoresDe50 = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() > 50)
                .mapToInt(Empleat::getEdat)
                .count();
        System.out.println("Número de empleados mayores de 50: " + numMayoresDe50);
        System.out.println("----------------------------------------------------------");
        // 5. Imprimeix el nom dels empleats del departament d'informàtica, en majúscules.
        System.out.println("(5- Imprimeix el nom dels empleats del departament d'informàtica, en majúscules.)");
        EmpleatsDAO.getEmpleats()
                .stream()
                .filter(em -> em.getDepartament().getNom().contains("Informàtica"))
                .map(Empleat::getNom)
                .map(no -> no.toUpperCase())
                .forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 6. Imprimeix la quantitat de lletres de l'empleat d'informàtica amb el nom més llarg.
        System.out.println("(6- Imprimeix la quantitat de lletres de l'empleat d'informàtica amb el nom més llarg.)");
        OptionalInt valor = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(em -> em.getDepartament().getNom().contains("Informàtica"))
                .mapToInt(n -> n.getNom().length())
                .max();
        int letrasNombreLargoInf = valor.orElse(0);
        System.out.println("Número de letras del nombre del empleado de Inf. con el nombre más largo: " + letrasNombreLargoInf);
        System.out.println("----------------------------------------------------------");
        // 7. Imprimeix el nom dels departaments que comencen per C
        System.out.println("(7- Imprimeix el nom dels departaments que comencen per C)");
        DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().startsWith("C"))
                .map(Departament::getNom)
                .forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 8. Imprimeix la suma de totes les edats dels empleats
        System.out.println("(8- Imprimeix la suma de totes les edats dels empleats)");
        int edadesTotales = EmpleatsDAO.getEmpleats()
                .stream()
                .mapToInt(Empleat::getEdat)
                .sum();
        System.out.println("La suma de todas las edades de los empleados es: " + edadesTotales);
        System.out.println("----------------------------------------------------------");
        // 9 UTILITZA EL MÈTODE GETEMPLEATS DE LA CLASSE DEPARTAMENT (NOMÉS PER A L'EXERCICI 9 I 10)
        // Imprimeix la quantitat d'empleats de cada departament
        System.out.println("(9- Imprimeix la quantitat d'empleats de cada departament)");
        long empleadosRRHH = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("RRHH"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .count();
        System.out.println("Número de empleados de RRHH: " + empleadosRRHH);
        long empleadosComercial = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("Comercial"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .count();
        System.out.println("Número de empleados comerciales: " + empleadosComercial);
        long empleadosContabilidad = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("Comptabilitat"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .count();
        System.out.println("Número de empleados contables: " + empleadosContabilidad);
        long empleadosInformatica = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("Informàtica"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .count();
        System.out.println("Número de empleados informáticos: " + empleadosInformatica);
        long empleadosProduccion = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("Producció"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .count();
        System.out.println("Número de empleados de producción: " + empleadosProduccion);
        System.out.println("----------------------------------------------------------");
        // 10. UTILITZANT EL MÈTODE GETEMPLEATS DE LA CLASSE DEPARTAMENT (NOMÉS PER A L'EXERCICI 9 I 10)
        // Imprimeix la llista de noms dels empleats del departament comercial i de comptatilitat (una única llista d'String)
        System.out.println("(10- Imprimeix la llista de noms dels empleats del departament comercial i de comptatilitat (una única llista d'String))");
        List<String> empleadosComerConta = DepartamentsDAO.getDepartaments()
                .stream()
                .filter((d -> d.getNom().contains("Comercial") || d.getNom().contains("Comptabilitat")))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .toList();
        System.out.println("Empleados del departamento comercial y de contabilidad: " + empleadosComerConta);
        System.out.println("----------------------------------------------------------");
        // 11. El mateix d'abans però mostra els noms ordenats alfabèticament.
        System.out.println("(11- El mateix d'abans però mostra els noms ordenats alfabèticament.)");
        List<String> empleadosComerContaOrd = DepartamentsDAO.getDepartaments()
                .stream()
                .filter((d -> d.getNom().contains("Comercial") || d.getNom().contains("Comptabilitat")))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .map(Empleat::getNom)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Empleados del departamento comercial y de contabilidad: " + empleadosComerContaOrd);
        System.out.println("----------------------------------------------------------");
        // 12. Mostra la mitjana d'edat dels empleats del departament d'informàtica.
        System.out.println("(12- Mostra la mitjana d'edat dels empleats del departament d'informàtica.)");
        OptionalDouble mediaEdadInfoOp = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(d -> d.getNom().contains("Informàtica"))
                .map(Departament::getEmpleats)
                .flatMap(lv -> lv.stream())
                .mapToInt(Empleat::getEdat)
                .average();
        int mediaEdadInfo = (int) mediaEdadInfoOp.orElse(0);
        System.out.println("La edad media de los empleados de informática es: " + mediaEdadInfo);
        System.out.println("----------------------------------------------------------");
        // 13. Mostra un String que serà el resultat de concatenar la primera lletra de cada departament.
        System.out.println("(13- Mostra un String que serà el resultat de concatenar la primera lletra de cada departament.)");
        String letrasEncadenadasDepartamentos = DepartamentsDAO.getDepartaments()
                .stream()
                .map(Departament::getNom)
                .map(s -> s.substring(0,1))
                .collect(Collectors.joining());
        System.out.println(letrasEncadenadasDepartamentos);
        System.out.println("----------------------------------------------------------");
        // 14. Mostra el número de telèfon més alt dels departaments.
        System.out.println("(14- Mostra el número de telèfon més alt dels departaments.)");
        OptionalInt numeroAlto = DepartamentsDAO.getDepartaments()
                .stream()
                .mapToInt(Departament::getTelefon)
                .max();
        int numeroMasAlto = numeroAlto.orElse(0);
        System.out.println("El número de teléfono más alto de los departamentos es: " + numeroMasAlto);
        System.out.println("----------------------------------------------------------");
        // 15. Mostra el departament complet amb el número de telèfon més alt.
        System.out.println("(15- Mostra el departament complet amb el número de telèfon més alt.)");         
        OptionalInt telAlto = DepartamentsDAO.getDepartaments()
                .stream()
                .mapToInt(Departament::getTelefon)
                .max();
        int telMaxAlto = telAlto.orElse(0);
        List<Departament> depTelAlto = DepartamentsDAO.getDepartaments()
                .stream()
                .filter(t -> t.getTelefon() == telMaxAlto)
                .toList();
        System.out.println("Departamento con el número de teléfono más alto: " + depTelAlto);
        System.out.println("----------------------------------------------------------");
        // 16. Sense fer ús del mètode "getEmpleats". Dels departament que tenen treballadors, mostrar el nom del departament i el nombre de treballadors que hi treballen.
        System.out.println("(16- Sense fer ús del mètode \"getEmpleats\". Dels departament que tenen treballadors, mostrar el nom del departament i el nombre de treballadors que hi treballen.)");
        Map<String, Long> departamentoTrabajador = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.groupingBy(p -> p.getDepartament().getNom(), Collectors.mapping(Empleat::getNom, Collectors.counting())));
        departamentoTrabajador.forEach((departamento, nomEmps) -> System.out.println(departamento + ": " + nomEmps));
        System.out.println("----------------------------------------------------------");
        // 17A. Guarda en un Map un registre per a cada Departament (que tinga treballadors) que tinga associat com a valor la llista d'empleats d'eixe departament
        System.out.println("(17A- Guarda en un Map un registre per a cada Departament (que tinga treballadors) que tinga associat com a valor la llista d'empleats d'eixe departament)");
        Map<String,List<Empleat>> departamentoEmpleados = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.groupingBy(e -> e.getDepartament().getNom()));
        departamentoEmpleados.forEach((departamento, empleado) -> System.out.println(departamento + ": " + empleado));
        System.out.println("----------------------------------------------------------");
        // 17B. Igual que l'anterior pero la llista no serà d'empleats sino del nom dels empleats
        System.out.println("17B. Igual que l'anterior pero la llista no serà d'empleats sino del nom dels empleats");
        Map<String,List<String>> departamentoNomEmp = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.groupingBy(e -> e.getDepartament().getNom(),
                    Collectors.mapping(Empleat::getNom, Collectors.toList())));
        departamentoNomEmp.forEach((departamento, nomEmp) -> System.out.println(departamento + ": " + nomEmp));
        System.out.println("----------------------------------------------------------");
        // 17C. Igual que l'anterior pero amb els empleats ordenats alfabèticament
        System.out.println("17C. Igual que l'anterior pero amb els empleats ordenats alfabèticament");
        Map<String,List<String>> departamentNomEmOrd = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(groupingBy(e -> e.getDepartament().getNom(),
                        Collectors.mapping(e -> e.getNom(), 
                                Collectors.collectingAndThen(Collectors.toList(), 
                                        l -> l.stream().sorted().collect(Collectors.toList())))));
        departamentNomEmOrd.forEach((departamento, nomEmp) -> System.out.println(departamento + ": " + nomEmp));
        System.out.println("----------------------------------------------------------");        
        // 18A. Obtín un Map que continga per a cada departament una llista d'enters grans (BigInteger) que es corresponguen amb les edats dels empleats d'eixe departament
        System.out.println("18A. Obtín un Map que continga per a cada departament una llista d'enters grans (BigInteger) que es corresponguen amb les edats dels empleats d'eixe departament");
        Map<String, List<BigInteger>> departamentoEdades = EmpleatsDAO.getEmpleats()
               .stream()
               .collect(Collectors.groupingBy(e -> e.getDepartament().getNom(),
                       Collectors.mapping(e -> BigInteger.valueOf(e.getEdat()),
                               Collectors.toList())));
       departamentoEdades.forEach((departamento, edades) -> System.out.println(departamento + ": " + edades));
       System.out.println("----------------------------------------------------------");
        // 18B. El mateix que abans però en comptes de l'edat, el probable següent número primer
        System.out.println("18B. El mateix que abans però en comptes de l'edat, el probable següent número primer");
        Map<String, List<BigInteger>> departamentoEdadesPrimos = EmpleatsDAO.getEmpleats()
               .stream()
               .collect(Collectors.groupingBy(e -> e.getDepartament().getNom(),
                       Collectors.mapping(e -> BigInteger.valueOf(e.getEdat()).nextProbablePrime(),
                               Collectors.toList())));
        departamentoEdadesPrimos.forEach((departamento, edades) -> System.out.println(departamento + ": " + edades));
        System.out.println("----------------------------------------------------------");
        // 19. Obtín un Map que continga per a cada departament l'empleat més jove.
        System.out.println("19. Obtín un Map que continga per a cada departament l'empleat més jove.");
        Map<String, Optional<Empleat>> empleadoMasJovenDep = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.groupingBy(e -> e.getDepartament().getNom(),
                        Collectors.minBy(Comparator.comparingInt(Empleat::getEdat))));
        empleadoMasJovenDep.forEach((departamento, edad) -> System.out.println(departamento + ": " + edad.get().getNom()));
        System.out.println("----------------------------------------------------------");
        // 20. Obtín un String que continga el mateix que abans, amb el format "Departament1:Empleat1, Departament2:Empleat2 ..."
        System.out.println("20. Obtín un String que continga el mateix que abans, amb el format \"Departament1:Empleat1, Departament2:Empleat2 ...\"");
        Map<String, Optional<Empleat>> empleadoMasJovenDepS = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.groupingBy(e -> e.getDepartament().getNom(),
                        Collectors.minBy(Comparator.comparingInt(e -> e.getEdat()))));
        StringBuilder resultado = new StringBuilder();
        empleadoMasJovenDepS.forEach((departamento, empleado) -> {
            StringBuilder append = resultado.append(departamento).append(":").append(empleado.get().getNom()).append(", ");
        }
        );
        System.out.println(resultado);
        System.out.println("----------------------------------------------------------");
        // 21. Obtín un Map que conté com a clau el DNI dels empleats i com a valor el nom d'eixe empleat
        System.out.println("21. Obtín un Map que conté com a clau el DNI dels empleats i com a valor el nom d'eixe empleat");
        Map<String, String> dniNom = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(toMap(Empleat::getDni, Empleat::getNom));
        dniNom.forEach((dni, nom) -> System.out.println(dni + ": " + nom));
        System.out.println("----------------------------------------------------------");
        // 21. Obtín una llista d'Strings que continga DNI dels empleats i el nom d'eixe empleat amb el format DNI - Nom. Llista ordenada per DNI
        System.out.println("22. Obtín una llista d'Strings que continga DNI dels empleats i el nom d'eixe empleat amb el format DNI - Nom. Llista ordenada per DNI");
        List<String> listaEmpleados = EmpleatsDAO.getEmpleats()
                .stream()
                .map(e -> e.getDni() + " - " + e.getNom())
                .sorted()
                .collect(toList());
        System.out.println(listaEmpleados);
        System.out.println("----------------------------------------------------------");
        // 22A. Donat un array bidimensional d'Integer transformar-lo en un array unidimensional amb els mateixos valors:
        System.out.println("22A. Donat un array bidimensional d'Integer transformar-lo en un array unidimensional amb els mateixos valors:");
        Integer[][] matriuInteger = {{3, 2, 5}, {0, -8, 7}, {9, 9, 6}};
        
        Integer[] matriuUni = Arrays.stream(matriuInteger)
                .flatMap(Arrays::stream)
                .toArray(Integer[]::new);
        System.out.println(Arrays.toString(matriuUni));
        System.out.println("----------------------------------------------------------");
        // 22B. Versió amb int[] en comptes d'Integer[]
        System.out.println("22B. Versió amb int[] en comptes d'Integer[]");
        int[][] matriuIntegerInt = {{3, 2, 5}, {0, -8, 7}, {9, 9, 6}};
        int[] matriuUniInt = Arrays.stream(matriuIntegerInt)
                .flatMapToInt(Arrays::stream)
                .toArray();
        System.out.println(Arrays.toString(matriuUniInt));
        System.out.println("----------------------------------------------------------");
        // 23. Guarda una llista amb els noms dels estudis de tots els empleats (de forma única), ordenats alfabèticament.
        System.out.println("23. Guarda una llista amb els noms dels estudis de tots els empleats (de forma única), ordenats alfabèticament.");
        List<String> nomEstudios = EmpleatsDAO.getEmpleats()
                .stream()
                .flatMap(e -> e.getTitols().stream())
                .distinct()
                .sorted()
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        nomEstudios.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 24. Imprimeix per pantalla aquells empleats que tinguen un CFGS
        System.out.println("24. Imprimeix per pantalla aquells empleats que tinguen un CFGS");
        List<String> empGS = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getTitols().contains("CFGS"))
                .map(Empleat::getNom)
                .toList();
        empGS.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 25. Mostra un empleat qualsevol que tinga una llicenciatura
        System.out.println("25. Mostra un empleat qualsevol que tinga una llicenciatura");
        Optional<String> empLicenciatura = EmpleatsDAO.getEmpleats()
                //.parallelStream()
                .stream()
                .filter(e -> e.getTitols().contains("Llicenciatura"))
                .map(Empleat::getNom)
                .findAny();
        System.out.println(empLicenciatura.get());
        //Con parallelStream o stream me saca siempre el mismo y estoy usando el findAny
        System.out.println("----------------------------------------------------------");
        // 26. Mostra per a cada nom d'empleat la suma de les lletres dels seus titols
        System.out.println("26. Mostra per a cada nom d'empleat la suma de les lletres dels seus titols");
        Map<String,Integer> empleatSuma = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(toMap(Empleat::getNom, e -> e.getNom().length()));
        empleatSuma.forEach((emp, suma) -> System.out.println(emp + ": " + suma));
        System.out.println("----------------------------------------------------------");
        // 27. Mostra el total de lletres dels titols (incloent duplicats) dels empleats
        System.out.println("27. Mostra el total de lletres dels titols (incloent duplicats) dels empleats");
        int totalLetras = EmpleatsDAO.getEmpleats()
                .stream()
                .flatMap(e -> e.getTitols().stream())
                .mapToInt(String::length)
                .sum();
        System.out.println("El total de las letras de los títulos de los empleados es: " + totalLetras);
        System.out.println("----------------------------------------------------------");
        // 28. Mostra l'empleat amb major quantitat de títols
        System.out.println("28. Mostra l'empleat amb major quantitat de títols");
        Optional<Empleat> mayorTitulos = EmpleatsDAO.getEmpleats()
                .stream()
                .max((emp1, emp2) -> Integer.compare(emp1.getTitols().size(), emp2.getTitols().size()));
        System.out.println(mayorTitulos.get());
        System.out.println("----------------------------------------------------------");
        // 29A. Obtín una llista que continga 5 aleatoris entre 0 i 9 en format String
        System.out.println("29A. Obtín una llista que continga 5 aleatoris entre 0 i 9 en format String");
        Random random = new Random();
        List<String> numerosAleatorios =
                IntStream.range(0, 5)
                .mapToObj(i -> String.valueOf(random.nextInt(10)))
                .collect(toList());
        numerosAleatorios.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 29B. El mateix d'abans, però ara sense valors repetits.
        System.out.println("29B. El mateix d'abans, però ara sense valors repetits.");
        List<String> numAleatorios = 
                IntStream.range(0, 5)
                .mapToObj(i -> String.valueOf(random.nextInt(10)))
                .distinct()
                .collect(toList());
        numAleatorios.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 30. Crea un stream amb tots els números positius divisibles entre 3. Després filtra aquells que siguen quadrats perfectes. 
        // Després descarta els 5 primers valors obtinguts. Finalment mostra els 10 següents valors obtinguts
        System.out.println("30. Crea un stream amb tots els números positius divisibles entre 3. Després filtra aquells que siguen quadrats perfectes. Després descarta els 5 primers valors obtinguts. Finalment mostra els 10 següents valors obtinguts");
        Stream<Integer> divisiblesEntre3 = Stream.iterate(3,n -> n+3)
                .filter(n -> {
                int raiz = (int) Math.sqrt(n);
                return raiz * raiz == n;
                })
                .skip(5)
                .limit(10);
        divisiblesEntre3.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 31. A partir dels cognoms dels empleats imprimeix amb una operació intermèdia els cognoms sense transformar i després transformats en majúscules.
        // Finalment retorna el nombre d'empleats.
        System.out.println("31. A partir dels cognoms dels empleats imprimeix amb una operació intermèdia els cognoms sense transformar i després transformats en majúscules.\n" +
"        Finalment retorna el nombre d'empleats.");
        long numEmpleats = EmpleatsDAO.getEmpleats()
                .stream()
                .map(Empleat::getCognoms)
                .peek(c -> System.out.println("Apellido: " + c))
                .map(String::toUpperCase)
                .peek(cc -> System.out.println("Apellido en mayúsculas: " + cc))
                .count();
        System.out.println("Número de empleados: " + numEmpleats);
        System.out.println("----------------------------------------------------------");
        // 32. Imprimeix el cognom dels empleats ordenats en ordre alfabètic invers.
        System.out.println("32. Imprimeix el cognom dels empleats ordenats en ordre alfabètic invers.");
        List<String> apellidoEmp = EmpleatsDAO.getEmpleats()
                .stream()
                .map(Empleat::getCognoms)
                .sorted(Comparator.reverseOrder())
                .toList();
        apellidoEmp.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 33. Obtín la suma dels títols de tots els empleats
        System.out.println("33. Obtín la suma dels títols de tots els empleats");
        long sumaTitulos = EmpleatsDAO.getEmpleats()
                .stream()
                .flatMap(e -> e.getTitols().stream())
                .count();
        System.out.println("La suma de los titulos de todos los empleados es: " + sumaTitulos);
        System.out.println("----------------------------------------------------------");
        // 34. Obtín un String amb la concatenació dels títols d'aquells empleats que tinguen menys de 30 anys, separats per espais (sense duplicats)
        System.out.println("34. Obtín un String amb la concatenació dels títols d'aquells empleats que tinguen menys de 30 anys, separats per espais (sense duplicats)");
        String titulosMas30 = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() > 30)
                .flatMap(t -> t.getTitols().stream())
                .distinct()
                .collect(Collectors.joining(", "));
        System.out.println(titulosMas30);
        System.out.println("----------------------------------------------------------");
        // 35A. Mostra el cognom del primer dels empleats trobat que tinga menys de 30 anys i que tinga una llicenciatura. En cas de no trobar-lo mostra "No trobat"
        // ¿I si proves per a menors de 40?
        System.out.println("35A. Mostra el cognom del primer dels empleats trobat que tinga menys de 30 anys i que tinga una llicenciatura. En cas de no trobar-lo mostra \"No trobat\"");
        Optional<String> primerApellido30 = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() < 30 && e.getTitols().contains("Llicenciatura"))
                .map(Empleat::getCognoms)
                .findFirst(); 
            primerApellido30.ifPresentOrElse(System.out::println, () -> System.out.println("No encontrado"));
        System.out.println("¿I si proves per a menors de 40?");
        Optional<String> primerApellido40 = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() < 40 && e.getTitols().contains("Llicenciatura"))
                .map(Empleat::getCognoms)
                .findFirst();
        primerApellido40.ifPresentOrElse(System.out::println, () -> System.out.println("No encontrado"));
        System.out.println("----------------------------------------------------------");
        // 35B. Mostra el primer dels empleats (complet) trobat que tinga menys de 30 anys i que tinga una llicenciatura. En cas de no trobar-lo mostra "No trobat"
        // ¿I si proves per a menors de 40?
       System.out.println("35B. Mostra el primer dels empleats (complet) trobat que tinga menys de 30 anys i que tinga una llicenciatura. En cas de no trobar-lo mostra \"No trobat\"");
       Optional<Empleat> primerEmp30 = EmpleatsDAO.getEmpleats()
               .stream()
               .filter(e -> e.getEdat() < 30 && e.getTitols().contains("Llicenciatura"))
               .findFirst();
       primerEmp30.ifPresentOrElse(System.out::println, () -> System.out.println("No encontrado"));
        System.out.println("¿I si proves per a menors de 40?");
        Optional<Empleat> primerEmp40 = EmpleatsDAO.getEmpleats()
                .stream()
                .filter(e -> e.getEdat() < 40 && e.getTitols().contains("Llicenciatura"))
                .findFirst();
        primerEmp40.ifPresentOrElse(System.out::println, () -> System.out.println("No encontrado"));
        System.out.println("----------------------------------------------------------");
        // 36. Obtín un LinkedHashSet dels títols que tenen tots els empleats.
        System.out.println("36. Obtín un LinkedHashSet dels títols que tenen tots els empleats.");
        LinkedHashSet<ArrayList<String>> titolsEmps = EmpleatsDAO.getEmpleats()
                .stream()
                .map(Empleat::getTitols)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        titolsEmps.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 37. Obtín un Map amb dos claus, la primera tindrá com a valors una llista dels empleats amb el títol de CFGS i l'altra clau tindrá una llista amb els que no el tenen.
        System.out.println("Obtín un Map amb dos claus, la primera tindrá com a valors una llista dels empleats amb el títol de CFGS i l'altra clau tindrá una llista amb els que no el tenen.");
        Map<Boolean,List<Empleat>> cfgs = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(Collectors.partitioningBy(e -> e.getTitols().contains("CFGS")));
        System.out.println("Empleados con CFGS: " + cfgs.get(true));
        System.out.println("Empleados sin CFGS: " + cfgs.get(false));
        // 38. A partir d'una llista d'String retorna la mateixa llista pero sense cadenes buides
        List<String> elementsOriginals = List.of("aigua", "", "llet", "oli", "", "  ", "lletuga");
        System.out.println("38. A partir d'una llista d'String retorna la mateixa llista pero sense cadenes buides");
        List<String> elementosFiltrados = elementsOriginals.stream()
                .filter(s -> s != null && !s.trim().isEmpty())
                .collect(toList());
        elementosFiltrados.forEach(System.out::println);
        System.out.println("----------------------------------------------------------");
        // 39. Obtín una cadena separada per comes basada en una llista determinada d'enters. 
        // Cada element ha d'anar precedit de la lletra 'p' si el nombre és parell i precedit de la lletra 'i' si el nombre és imparell. 
        // Per exemple, si la llista d'entrada és (3,44), la eixida hauria de ser 'i3, p44'.
        System.out.println("Obtín una cadena separada per comes basada en una llista determinada d'enters. ");
        System.out.println("Cada element ha d'anar precedit de la lletra 'p' si el nombre és parell i precedit de la lletra 'i' si el nombre és imparell.");
        System.out.println("Per exemple, si la llista d'entrada és (3,44), la eixida hauria de ser 'i3, p44'.");
        List<Integer> llistaEnters = List.of(9,23,4,15);
        String cadenaEnteros = llistaEnters.stream()
                .map(n -> (n % 2==0 ? "p" : "i") + n)
                .collect(Collectors.joining(", "));
        System.out.println(cadenaEnteros);
        System.out.println("----------------------------------------------------------");
        // 40.A partir dels empleats. Obtín un mapa que tinga com a clau el nom del departament i com a valor un altre mapa
        // Este segon mapa tindrà com a clau el cognom de l'empleat y com a valor la llista de títols que té.
        System.out.println("40.A partir dels empleats. Obtín un mapa que tinga com a clau el nom del departament i com a valor un altre mapa");
        System.out.println("Este segon mapa tindrà com a clau el cognom de l'empleat y com a valor la llista de títols que té.");
        Map<String,Map<String,List<String>>> mapaEmpleados = EmpleatsDAO.getEmpleats()
                .stream()
                .collect(groupingBy(
                        e -> e.getDepartament().getNom(),
                        groupingBy(
                                Empleat::getCognoms,
                                Collectors.flatMapping(e -> e.getTitols().stream(), Collectors.toList())
                        )
                ));
        mapaEmpleados.forEach((departament, cognomsMap) -> {
            System.out.println("Departamento: " + departament);
            cognomsMap.forEach((ape, titols) -> {
                System.out.println("    Apellido: " + ape + " - Titulos: " + titols); 
            });
        });
        System.out.println("----------------------------------------------------------");
        // EXTRA A: A partir d'un String retorna les lletres distintes que conté, separades per comes (només lletres, no espais ni números ni altres caracters)
        System.out.println("EXTRA A: A partir d'un String retorna les lletres distintes que conté, separades per comes (només lletres, no espais ni números ni altres caracters)");
        String frase1 = "Tinc un 8 en PROG";
        String resultadoFrase = frase1.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .distinct()
                .map(String::valueOf)
                .collect(joining(", "));
        System.out.println(resultadoFrase);
        // EXTRA B: A partir d'un String retorna la quantitat de lletres distintes que conté (només lletres, no espais ni números ni altres caracters)
        System.out.println("EXTRA B: A partir d'un String retorna la quantitat de lletres distintes que conté (només lletres, no espais ni números ni altres caracters)");
        long resultadoFrase2 = frase1.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .distinct()
                .count();
        System.out.println("La cantidad de letras distintas que tiene es: " + resultadoFrase2);
        // EXTRA C: Obtín un mapa que mostre com a clau cada lletra distinta del String, i com a valor la quantitat de vegades que apareix.
        System.out.println("EXTRA C: Obtín un mapa que mostre com a clau cada lletra distinta del String, i com a valor la quantitat de vegades que apareix.");
        Map<Character, Long> mapaLetras = frase1.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .collect(groupingBy(
                        Function.identity(), counting()
                ));
        mapaLetras.forEach((letra, cantidad) -> {
            System.out.println(letra + "= " + cantidad);
        });
        // EXTRA D: Mostra la lletra amb major freqüencia d'aparicions, i el nombre d'aparicions d'eixa lletra.
        System.out.println("EXTRA D: Mostra la lletra amb major freqüencia d'aparicions, i el nombre d'aparicions d'eixa lletra.");
        char letraMaxFreq = mapaLetras.keySet()
                .stream()
                .max((c1, c2) -> mapaLetras.get(c1).compareTo(mapaLetras.get(c2)))
                .orElseThrow();
        long numApariciones = mapaLetras.get(letraMaxFreq);
        System.out.println("Letra con mayor frecuencia: " + letraMaxFreq);
        System.out.println("Número de apariciones: " + numApariciones);
    }

}
