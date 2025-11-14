/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pair;

import java.util.function.Function;

/**
 *
 * @author jmas
 */
public class Pair<A, B> {

    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "Pair{" + first + ", " + second + '}';
    }

    // Funcions per a isomorfisme i associativitat.
    public Pair<B, A> swap() {
        return new Pair<>(this.getSecond(), this.getFirst());
    }

    public static <A, B, C> Pair<A, Pair<B, C>> alpha(Pair<Pair<A, B>, C> p) {
        return new Pair<>(p.getFirst().getFirst(), new Pair<>(p.getFirst().getSecond(), p.getSecond()));
    }

    public static <A, B, C> Pair<Pair<A, B>, C> alphaInverse(Pair<A, Pair<B, C>> p) {
        return new Pair<>(new Pair<>(p.getFirst(), p.getSecond().getFirst()), p.getSecond().getSecond());
    }
    
    // Funcions per a ser BiFunctor.
    
    public <C,D> Pair<C,D> bimap(Function<A,C> mapperFirst, Function<B,D> mapperSecond){
        return new Pair<>(mapperFirst.apply(first), mapperSecond.apply(second));
    }

}
