package model;

import java.util.ArrayList;

/**
 * SearchService helper for filtering furniture items.
 */
public class SearchService {
    private ArrayList<Furniture> furnitureList;
    private ArrayList<Furniture> sourceList;

    public SearchService(ArrayList<Furniture> sourceList) {
        this.sourceList = sourceList != null ? sourceList : new ArrayList<>();
        this.furnitureList = new ArrayList<>(this.sourceList);
    }

    public void filterByCategory(String category) {
        ArrayList<Furniture> filtered = new ArrayList<>();
        for (Furniture item : this.sourceList) {
            if (item.getCategory() != null && item.getCategory().getCategoryName() != null
                    && item.getCategory().getCategoryName().equalsIgnoreCase(category)) {
                filtered.add(item);
            }
        }
        this.furnitureList = filtered;
    }

    public void filterByPriceRange(int priceMin, int priceMax) {
        ArrayList<Furniture> filtered = new ArrayList<>();
        for (Furniture item : this.sourceList) {
            if (item.getPrice() >= priceMin && item.getPrice() <= priceMax) {
                filtered.add(item);
            }
        }
        this.furnitureList = filtered;
    }

    public ArrayList<Furniture> getResult() {
        return this.furnitureList;
    }
}
