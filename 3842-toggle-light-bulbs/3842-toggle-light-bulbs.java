class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : bulbs)
            map.put(num, map.getOrDefault(num, 0) + 1);

        List<Integer> res = new ArrayList<>();
        for (int num : map.keySet()) {
            if (map.get(num) % 2 == 1)
                res.add(num);
        }
        Collections.sort(res);
        return res;
    }
}