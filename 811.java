
import java.util.*;

class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {

        Map<String, Integer> map = new HashMap<>();

        for (String domain : cpdomains) {

            String[] parts = domain.split(" ");
            int count = Integer.parseInt(parts[0]);
            String website = parts[1];

            map.put(website, map.getOrDefault(website, 0) + count);

            while (website.contains(".")) {
                website = website.substring(website.indexOf('.') + 1);

                map.put(website,
                        map.getOrDefault(website, 0) + count);
            }
        }

        List<String> result = new ArrayList<>();

        for (String key : map.keySet()) {
            result.add(map.get(key) + " " + key);
        }

        return result;
    }
}
