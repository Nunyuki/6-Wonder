package game;

public enum Side {
    LEFT("votre voisin de gauche"), RIGHT("votre voisin de droite"), NEIGHBOURS("vos voisins"), ALL("vos voisins et vous-même"), ME("vous");

    private final String displayName;

    Side(String name){
        this.displayName = name;
    }
    public String getDisplayName() {
        return displayName;
    }
}
