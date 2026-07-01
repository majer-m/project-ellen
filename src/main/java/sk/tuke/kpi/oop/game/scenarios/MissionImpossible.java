package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.AccessCard;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

import java.util.Objects;

public class MissionImpossible implements SceneListener {

    private Ripley ripley;
    private AccessCard accessCard;

    public static class Factory implements ActorFactory{

        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {

            switch (Objects.requireNonNull(name))
            {
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "door":
                    return new LockedDoor();
                case "access card":
                    return new AccessCard();
                case "locker":
                    return new Locker();
                case "ventilator":
                    return new Ventilator();
                default:return null;
            }
        }
    }

    @Override
    public void sceneInitialized(@NotNull Scene scene) {

        Ripley ripley= scene.getFirstActorByType(Ripley.class);
        Disposable move = scene.getInput().registerListener(new MovableController(ripley));
        Disposable keeper =  scene.getInput().registerListener(new KeeperController(ripley));
        scene.follow(ripley);

        scene.getGame().pushActorContainer(ripley.getBackpack());

        Door door = scene.getFirstActorByType(Door.class);

        scene.getMessageBus().subscribe(Door.DOOR_OPENED, (Ripley) -> ripley.decreaseHealth());
        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, (Ripley) -> move.dispose());
        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, (Ripley) -> keeper.dispose());

        scene.getMessageBus().subscribe(Ventilator.VENTILATOR_REPAIRED, (Ripley) -> ripley.stopDecreaseHealth().dispose());
    }

    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        Ripley ripley= scene.getFirstActorByType(Ripley.class);
        ripley.stats();
    }


}
