package game.wonder;

import game.resource.ResourceEnum;
import javafx.scene.image.Image;

import java.util.List;

public class Wonder {
    private final WonderEnum wonder;
    private final ResourceEnum resource;
    private final List<WonderStage> stages;
    private boolean assigned;


    /**
     * Creates a new wonder with the given parameters.
     * @param w the enum value representing the type of this wonder
     * @param resource the enum value representing the resource's type of this wonder
     * @param stages the stages to build for this wonder
     */
    public Wonder(WonderEnum w, ResourceEnum resource, List<WonderStage> stages){
        this.wonder = w;
        this.resource = resource;
        this.stages = stages;

    }


    /**
     * Returns the name to display for this wonder.
     *
     * @return the name to display for this wonder.
     */
    public String getName() {
        return wonder.getDisplayName();
    }

    /**
     * Returns the enum value representing the resource's type of the production.
     *
     * @return the enum value representing the resource's type of the production.
     */
    public ResourceEnum getRessource() {
        return resource;
    }

    /**
     * Returns the list of stages for this wonder.
     *
     * @return the list of stages for this wonder.
     */
    public List<WonderStage> getStages() {
        return stages;
    }

    /**
     * Sets the assignment of the wonder.
     *
     * @param assigned a boolean which tell us whether the wonder is assigned to a player or not
     */
    public void setAssigned(boolean assigned){this.assigned=assigned;}

    /**
     * Returns the assignment of this wonder.
     *
     * @return the assignment of this wonder.
     */
    public boolean isAssigned(){return assigned;}

    /**
     * Returns a string representation of the wonder.
     *
     * @return a string representation of the wonder
     */
    public String toString(){
        StringBuilder stages= new StringBuilder();
        for(WonderStage ws : this.stages){
            stages.append(ws.toString()).append("\n");
        }
        return "************* MERVEILLE *************\n"+wonder.getDisplayName() +"\nÉtapes : \n" + stages;
    }

    public Image getImg() {
        return this.wonder.getImg();
    }
}