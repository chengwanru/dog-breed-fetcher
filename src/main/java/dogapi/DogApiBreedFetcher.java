package dogapi;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.*;

/**
 * BreedFetcher implementation that relies on the dog.ceo API.
 * Note that all failures get reported as BreedNotFoundException
 * exceptions to align with the requirements of the BreedFetcher interface.
 */
//public class DogApiBreedFetcher implements BreedFetcher {
//    private final OkHttpClient client = new OkHttpClient();

    /**
     * Fetch the list of sub breeds for the given breed from the dog.ceo API.
     *
     * @param breed the breed to fetch sub breeds for
     * @return list of sub breeds for the given breed
     * @throws BreedNotFoundException if the breed does not exist (or if the API call fails for any reason)
     */
//    @Override
//    public List<String> getSubBreeds(String breed) {
//        // TODO Task 1: Complete this method based on its provided documentation
//        //      and the documentation for the dog.ceo API. You may find it helpful
//        //      to refer to the examples of using OkHttpClient from the last lab,
//        //      as well as the code for parsing JSON responses.
//        // return statement included so that the starter code can compile and run.
//        return new ArrayList<>();
//    }
//}
//    @Override
//    public List<String> getSubBreeds(String breed) {
//        String url = "https://dog.ceo/api/breed/" + breed.trim().toLowerCase(Locale.ROOT) + "/list";
//        Request req = new Request.Builder().url(url).build();
//
//        try (Response res = client.newCall(req).execute()) {
//            String body = Objects.requireNonNull(res.body()).string();
//            JSONObject json = new JSONObject(body);
//
//            if (!res.isSuccessful() || !"success".equalsIgnoreCase(json.optString("status"))) {
//                throw new BreedNotFoundException(json.optString("message", "Breed not found"));
//            }
//
//            JSONArray arr = json.getJSONArray("message");
//            List<String> out = new ArrayList<>(arr.length());
//            for (int i = 0; i < arr.length(); i++) out.add(arr.getString(i));
//            return out;
//
//        } catch (Exception e) {
//            // Network errors, JSON parse errors, etc. all map to the assignment's exception.
//            throw new BreedNotFoundException(e.getMessage());
//        }
//    }
//}
    public class DogApiBreedFetcher implements BreedFetcher {
        private static final String BASE = "https://dog.ceo/api/breed/";
        private final OkHttpClient client = new OkHttpClient();

        @Override
        public List<String> getSubBreeds(String breed) throws BreedNotFoundException{
            String b = breed.trim().toLowerCase(Locale.ROOT);
            String url = BASE + b + "/list";

            Request req = new Request.Builder().url(url).get().build();

            try (Response res = client.newCall(req).execute()) {
                String body = Objects.requireNonNull(res.body(), "null body").string();
                JSONObject json = new JSONObject(body);

                // Dog CEO may return HTTP 200 but JSON {"status":"error", ...}
                if (!res.isSuccessful() || !"success".equalsIgnoreCase(json.optString("status"))) {
                    throw new BreedNotFoundException(json.optString("message", "Breed not found"));
                }

                JSONArray arr = json.getJSONArray("message");
                List<String> out = new ArrayList<>(arr.length());
                for (int i = 0; i < arr.length(); i++) out.add(arr.getString(i));
                return out;

            } catch (Exception e) {
                // Network/JSON/anything else → assignment-specific exception
                throw new BreedNotFoundException(e.getMessage());
            }
        }
    }
