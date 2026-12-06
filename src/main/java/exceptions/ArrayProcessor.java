package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 * 
 * Provides array manipulation methods using defensive, idiomatic Java.
 * 
 * @author mdixon
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     * 
     * @param a the array for which the length is required.
     * @return the length of the array, or 0 if array is null.
     */
    public int getArrayLength(Object[] a) {
        return a == null ? 0 : a.length;
    }
}
