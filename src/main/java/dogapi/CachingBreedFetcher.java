package dogapi;

import java.util.*;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
//public class CachingBreedFetcher implements BreedFetcher {
//    // TODO Task 2: Complete this class
//    private int callsMade = 0;
//    public CachingBreedFetcher(BreedFetcher fetcher) {
//
//    }
//
//    @Override
//    public List<String> getSubBreeds(String breed) {
//        // return statement included so that the starter code can compile and run.
//        return new ArrayList<>();
//    }
//
//    public int getCallsMade() {
//        return callsMade;
//    }
//}
public class CachingBreedFetcher implements BreedFetcher {
    private final BreedFetcher delegate;
    private final Map<String, List<String>> cache = new HashMap<>();
    private int callsMade = 0;

    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.delegate = Objects.requireNonNull(fetcher, "fetcher (delegate) must not be null");
    }

    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException{
        // Normalize so "HOUND" and "hound" share one cache entry
        String key = normalize(breed);

        // Cache hit → return a defensive copy so callers can’t mutate our cache
        List<String> hit = cache.get(key);
        if (hit != null) {
            return new ArrayList<>(hit);
        }

        // Cache miss → call the delegate (count it), cache only on success
        callsMade++;
        List<String> result = delegate.getSubBreeds(key);   // may throw BreedNotFoundException (unchecked before Task 4)
        cache.put(key, new ArrayList<>(result));            // store a copy
        return new ArrayList<>(result);                     // return a copy
    }

    public int getCallsMade() {
        return callsMade;
    }

    // --- helpers ---
    private static String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
    }
}