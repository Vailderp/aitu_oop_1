public class Pizza {
    private String name;
    private int size;
    private int cookingTime;

    public Pizza() {}
    public Pizza(String name, int size, int cookingTime) {
        this.name = name;
        this.size = size;
        this.cookingTime = cookingTime;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setSize(int size) {
        this.size = size;
    }
    public int getSize() {
        return size;
    }

    public void setCookingTime(int cookingTime) {
        this.cookingTime = cookingTime;
    }
    public int getCookingTime() {
        return cookingTime;
    }

    @Override
    public String toString() {
        return "name: " + name + ", size: " + size + ", cookingTime: " + cookingTime + ";";
    }
}
