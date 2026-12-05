package designPattern;

import java.util.Iterator;
import java.util.NoSuchElementException;

/*
 * 16. Iterator Pattern
 *
 * Go through the elements of a collection without knowing how it is stored inside.
 *  1. Create NameRepository class.
 *  2. Store names in array or list.
 *  3. Create custom Iterator.
 *  4. Traverse collection using iterator.
 */
public class IteratorPattern {

    // Collection of names that hides how they are stored
    static class NameRepository implements Iterable<String> {
        private final String[] storedNames;

        NameRepository(String... storedNames) {
            this.storedNames = storedNames.clone();
        }

        // Returns a fresh iterator each time
        @Override
        public Iterator<String> iterator() {
            return new NameIterator();
        }

        // Custom iterator that walks the array one name at a time
        private class NameIterator implements Iterator<String> {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < storedNames.length;
            }

            @Override
            public String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more names");
                }
                return storedNames[currentIndex++];
            }
        }
    }

    public static void main(String[] args) {
        NameRepository nameRepository = new NameRepository("Arun", "Bala", "Charan", "Divya");

        // Using the iterator explicitly
        System.out.println("Using hasNext()/next():");
        Iterator<String> nameIterator = nameRepository.iterator();
        while (nameIterator.hasNext()) {
            System.out.println("  " + nameIterator.next());
        }

        // Because NameRepository is Iterable, for-each also works
        System.out.println("Using for-each:");
        for (String name : nameRepository) {
            System.out.println("  " + name);
        }
    }
}