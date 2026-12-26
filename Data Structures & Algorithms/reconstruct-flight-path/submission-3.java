class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Airport jfk = buildGraph(tickets);
        List<String> result = new ArrayList<>(tickets.size() + 1);

        dfs(jfk, result, tickets.size() + 1);

        Collections.reverse(result);

        return result;
    }

    private boolean dfs(Airport curr, List<String> result, int targetSize) {
        if (result.size() >= targetSize) {
            return true;
        }

        for (Flight f : curr.flights) {
            if (f.taken) {
                continue;
            }
            f.taken = true;
            
            if (dfs(f.target, result, targetSize)) {
                return true;
            }
        }

        result.add(curr.name);

        return result.size() >= targetSize;
    }

    private Airport buildGraph(List<List<String>> tickets) {
        Map<String, Airport> graph = new HashMap<>();

        for (List<String> flight : tickets) {
            String source = flight.get(0);
            String target = flight.get(1);

            Airport sourceA = graph.computeIfAbsent(source, k -> new Airport(source));
            Airport targetA = graph.computeIfAbsent(target, k -> new Airport(target));

            sourceA.addFlightTo(targetA);
        }

        for (Airport airport : graph.values()) {
            airport.flights.sort(Comparator.comparing(f -> f.target.name));
        }

        return graph.get("JFK");
    }

    private static class Airport {
        private final String name;
        private final List<Flight> flights = new ArrayList<>();

        private Airport(String name) {
            this.name = name;
        }

        private void addFlightTo(Airport target) {
            flights.add(new Flight(target));
        }
    }

    private static class Flight {
        private final Airport target;
        private boolean taken = false;

        private Flight(Airport target) {
            this.target = target;
        }
    }
}
