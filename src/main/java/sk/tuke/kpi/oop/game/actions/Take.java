package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

import java.util.List;
import java.util.Objects;

public class Take <T extends Keeper> extends AbstractAction<T> {

    public Take(){

    }

    @Override
    public void execute(float deltaTime) {
        Scene scene;
        if (getActor() == null || getActor().getBackpack() == null || isDone()) {
            setDone(true);
            return;
        }
        scene=getActor().getScene();
        if(!isDone()) {
            List<Actor> itemsList;
            itemsList = Objects.requireNonNull(getActor().getScene()).getActors();

            for (Actor items : itemsList) {
                if (items instanceof Collectible && items.intersects(getActor())) {
                    try {
                        getActor().getBackpack().add(((Collectible) items));
                        scene.removeActor(items);
                        break;

                    } catch (IllegalStateException exception) {
                        scene.getOverlay().drawText(exception.getMessage(), 0, 0).showFor(2);
                    }
                }
            }
            setDone(true);
        }




    }
}
