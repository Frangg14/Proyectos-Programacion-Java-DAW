package llista;

import java.util.ArrayList;
import java.util.Collection;
import java.util.OptionalInt;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Llista<T> extends ArrayList<T> {
    // Constructors i mètodes factoria.
    public Llista() {
    }

    public Llista(Collection<? extends T> c) {
        super(c);
    }

    public static <T> Llista<T> empty() {
        return new Llista<>();
    }

    public static Llista<Integer> range(int min, int max) {
        return new Llista<>(IntStream.range(min, max).boxed().toList());
    }

    // Altres mètodes útils.
    public Llista<T> distinct() {
        return new Llista<>(this.stream().distinct().toList());
    }

    public Llista<T> drop(int n) {
        return new Llista<>(this.stream().skip(n).toList());
    }

    public Llista<T> dropRight(int n) {
        return new Llista<>(this.stream().limit(size() - n).toList());
    }

    public Llista<T> filter(Predicate<? super T> predicat) {
        return new Llista<>(this.stream().filter(predicat).toList());
    }

    public Llista<T> filterNot(Predicate<? super T> predicat) {
        return new Llista<>(this.stream().filter(Predicate.not(predicat)).toList());
    }

    public <R> Llista<R> flatMap(Function<? super T, ? extends R> funcio) {
        return new Llista<>(this.stream().map(funcio).flatMap(l -> ((Llista<R>) l).stream()).toList());
    }
    
    public <R> Llista<R> map(Function<? super T, ? extends R> funcio) {
        return new Llista<>(this.stream().map(funcio).toList());
    }
    
    public T reduce(T identity, BinaryOperator<T> accumulator){
        return this.stream().reduce(identity,accumulator);
    }
    
    public Llista<T> sorted(){
        return new Llista<>(this.stream().sorted().toList());
    }
    
    public static int sum(Llista<Integer> llista){
        return llista.stream().mapToInt(x -> x).sum();
    }
    public static OptionalInt min(Llista<Integer> llista){
        return llista.stream().mapToInt(x -> x).min();
    }
    public static OptionalInt max(Llista<Integer> llista){
        return llista.stream().mapToInt(x -> x).max();
    }
    
}
