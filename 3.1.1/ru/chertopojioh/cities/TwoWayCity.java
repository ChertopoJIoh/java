package ru.chertopojioh.cities;

public class TwoWayCity extends City {

  public TwoWayCity(String name, Road... roads) {
    super(name);
    for (Road road : roads) {
      addRoad(road.city(), road.cost());
    }
  }

  @Override
  public void addRoad(City city, int cost) {
    super.addRoad(city, cost);
    Integer back = city.getCost(this);
    if (back == null || back != cost) {
      city.addRoad(this, cost);
    }
  }

  @Override
  public void removeRoad(City city) {
    super.removeRoad(city);
    if (city.hasRoad(this)) {
      city.removeRoad(this);
    }
  }
}
