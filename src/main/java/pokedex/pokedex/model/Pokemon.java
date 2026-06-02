package pokedex.pokedex.model;

public class Pokemon {

    private String name;
    private int height;
    private int weight;
    private String type;
    private String image;

    public Pokemon(String name, int height, int weight, String type, String image) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.type = type;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public String getType() {
        return type;
    }

    public String getImage() {
        return image;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setImage(String image) {
        this.image = image;
    }
}