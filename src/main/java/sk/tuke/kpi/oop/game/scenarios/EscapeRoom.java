package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.AlienMother;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

import java.util.Objects;

public class EscapeRoom implements SceneListener {

    public static class Factory implements ActorFactory {

        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {

            switch (Objects.requireNonNull(name))
            {
                case "ellen":
                    return new Ripley();
                case "alien":
                    return new Alien();
                case "energy":
                    return new Energy();
                case "ammo":
                    return new Ammo();
                case "alien mother":
                    return new AlienMother();
                case "door":
                    return new LockedDoor();
                default:return null;

            }
        }
    }

    @Override
    public void sceneCreated(@NotNull Scene scene) {

    }

    @Override
    public void sceneInitialized(@NotNull Scene scene) {

        Ripley ripley= scene.getFirstActorByType(Ripley.class);
        scene.follow(ripley);
        Disposable move = scene.getInput().registerListener(new MovableController(ripley));
        Disposable keeper =  scene.getInput().registerListener(new KeeperController(ripley));
        scene.getGame().pushActorContainer(ripley.getBackpack());

    }

    public void sceneUpdating(@NotNull Scene scene) {
        Ripley ripley= scene.getFirstActorByType(Ripley.class);
        ripley.stats();
    }
}
