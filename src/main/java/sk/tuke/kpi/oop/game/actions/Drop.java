package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

import java.util.Objects;

public class Drop <A extends Keeper> extends AbstractAction<A> {


    @Override
    public void execute(float deltaTime) {

        if(getActor() == null){
            setDone(true);
            return;
        }

        if(getActor().getBackpack() == null ||getActor().getBackpack().peek() == null){
            setDone(true);
            return;
        }

        if(!isDone()){
            Collectible lastItem = getActor().getBackpack().peek();
            if(lastItem != null) {

                Objects.requireNonNull(getActor().getScene()).addActor(lastItem, (getActor().getPosX() + (getActor().getWidth() - lastItem.getWidth())), (getActor().getPosY() + (getActor().getHeight() - lastItem.getHeight())));
                getActor().getBackpack().remove(lastItem);

            }
        }
        setDone(true);
    }
}
