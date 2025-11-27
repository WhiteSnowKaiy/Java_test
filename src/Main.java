import java.util.ArrayList;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        // metodaProUkol1();
        // metodaProUkol2();
        // metodaProUkol3();
        // metodaProUkol4();
    }

    static void metodaProUkol1(){
        Ukol1 word = (word1, word2) -> { return word1 + word2; };
        String newWord = word.addWords("karel", "jan");
        System.out.println(newWord);
    }

    static void metodaProUkol2(){
        ArrayList<String> zviratka = new ArrayList<String>();
        zviratka.add("Pes");
        zviratka.add("Kocka");
        zviratka.add("Karel");
        zviratka.add("Kun");
        // 1
        for (String word : zviratka){
            System.out.println(word);
        }
        // 2
        zviratka.forEach(s ->  System.out.println(s));
        // 3
        zviratka.forEach(System.out::println);
        // Bonus example
        int i = 0;
        while (i < zviratka.size()){
            System.out.println(zviratka.get(i));
            i++;
        }
    }

    static void metodaProUkol3(){
        BiPredicate<Integer, Integer> jsouCislaStejna = Integer::equals;
        Predicate<Integer> jeCisloMensiNez0 = (i) -> { return i < 0; };

        BiPredicate<Boolean, Boolean> jsouObePodminkyPlatne = Objects::equals;

        System.out.println(
                jsouObePodminkyPlatne.test(
                        jsouCislaStejna.test(1, 2),
                        jeCisloMensiNez0.test(-1)
                )
        );
    }

    static void metodaProUkol4(){
        if (1 == 2 && -1 < 0) {
            System.out.println("True");
        } else  {
            System.out.println("False");
        }
    }
}