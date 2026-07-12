package model;

import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Position> positions;

    public Portfolio() {
        positions = new ArrayList<>();
    }

    public ArrayList<Position> getPositions() {
        return positions;
    }

    public void setPositions(ArrayList<Position> positions) {
        this.positions = positions;
    }

    public void addPosition(Position position) {
        positions.add(position);
    }

    public void removePosition(Position position) {
        positions.remove(position);
    }

    public double getTotalValue() {
        double totalValue = 0;

        for (Position position : positions) {
            totalValue += position.getCurrentValue();
        }

        return totalValue;
    }

    @Override
    public String toString() {

        String result = "";

        for (Position position : positions) {
            result += position + "\n\n";
        }

        result += "Total Portfolio Value : " + getTotalValue();

        return result;
    }

}