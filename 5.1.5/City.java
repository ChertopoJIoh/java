import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class City {

  private final String name;
  private final Map<City, Integer> roads = new IdentityHashMap<>();

  public City(String name, Road... roads) {
    this.name = name;
    for (Road road : roads) {
      this.roads.put(road.city(), road.cost());
    }
  }

  public String getName() {
    return name;
  }

  public void addRoad(City city, int cost) {
    roads.put(Objects.requireNonNull(city), cost);
  }

  public void removeRoad(City city) {
    roads.remove(city);
  }

  public boolean hasRoad(City city) {
    return roads.containsKey(city);
  }

  public Integer getCost(City city) {
    return roads.get(city);
  }

  public Map<City, Integer> getRoads() {
    return Collections.unmodifiableMap(roads);
  }

  @Override
  public String toString() {
    return name + " " + roads.entrySet().stream()
        .map(road -> road.getKey().name + ": " + road.getValue())
        .collect(Collectors.joining(", ", "[", "]"));
  }

  @Override
  public boolean equals(Object obj) {
    return obj instanceof City other && roads.keySet().equals(other.roads.keySet());
  }

  @Override
  public int hashCode() {
    int hash = 0;
    for (City destination : roads.keySet()) hash += System.identityHashCode(destination);
    return hash;
  }
}
