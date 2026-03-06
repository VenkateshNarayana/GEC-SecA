package interfacepack;

public interface Developer {
    default void play() {
        System.out.printf("\nDeveloper is playing..");
    }

    default void code() {
        System.out.printf("\nDeveloper is coding..");
    }
}
