

class TimeMap {

    class Pair {
            String value;
                    int timestamp;

                            Pair(String value, int timestamp) {
                                        this.value = value;
                                                    this.timestamp = timestamp;
                                                            }
                                                                }

                                                                    Map<String, List<Pair>> map;

                                                                        public TimeMap() {
                                                                                map = new HashMap<>();
                                                                                    }

                                                                                        public void set(String key, String value, int timestamp) {

                                                                                                map.putIfAbsent(key, new ArrayList<>());

                                                                                                        map.get(key).add(new Pair(value, timestamp));
                                                                                                            }

                                                                                                                public int pred(List<Pair> list, int M, int timestamp) {

                                                                                                                        if (list.get(M).timestamp <= timestamp)
                                                                                                                                    return 0;
                                                                                                                                            else
                                                                                                                                                        return 1;
                                                                                                                                                            }

                                                                                                                                                                public String get(String key, int timestamp) {

                                                                                                                                                                        if (!map.containsKey(key))
                                                                                                                                                                                    return "";

                                                                                                                                                                                            List<Pair> list = map.get(key);

                                                                                                                                                                                                    int L = -1, R = list.size();

                                                                                                                                                                                                            while (R - L > 1) {

                                                                                                                                                                                                                        int M = L + (R - L) / 2;

                                                                                                                                                                                                                                    if (pred(list, M, timestamp) == 0)
                                                                                                                                                                                                                                                    L = M;
                                                                                                                                                                                                                                                                else
                                                                                                                                                                                                                                                                                R = M;
                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                if (L >= 0)
                                                                                                                                                                                                                                                                                                            return list.get(L).value;

                                                                                                                                                                                                                                                                                                                    return "";
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                        }
