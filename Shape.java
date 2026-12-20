package models;

import java.util.ArrayList;

public class Shape {
    // container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter() - sum of all sides, the last point is connected to the first one
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            perimeter += getSide(i);
        }
        return perimeter;
    }

    // getAverageSide() - perimeter divided by the number of sides
    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide() - the biggest distance between two neighbour points
    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            double side = getSide(i);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }

    // length of the side that starts at the point number i
    private double getSide(int i) {
        Point from = points.get(i);
        Point to = points.get((i + 1) % points.size());
        return from.distance(to);
    }
}
