package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;

public class FirstSteps implements SceneListener {

    private Ripley ripley;
    private Energy energy;
    private Ammo ammo;
    private Hammer hammer;
    private FireExtinguisher fireExtinguisher;
    private Wrench wrench;


    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        ripley = new Ripley();
        scene.addActor(ripley, 0, 0);
        MovableController movableController = new MovableController(ripley);
        scene.getInput().registerListener(movableController);

        energy = new Energy();
        scene.addActor(energy,-100, 50);

        new When<>(
            () -> ripley.intersects(energy),
            new Invoke<>(() -> energy.useWith(ripley))
        ).scheduleFor(ripley);


        ripley.setAmmo(440);
        ammo = new Ammo();
        scene.addActor(ammo,-200, 50);

        new When<>(
            () -> ripley.intersects(ammo),
            new Invoke<>(() -> ammo.useWith(ripley))
        ).scheduleFor(ripley);

        hammer = new Hammer();
        scene.addActor(hammer, 100, -50);
        fireExtinguisher = new FireExtinguisher();
        scene.addActor(fireExtinguisher, 150, -50);
        wrench = new Wrench();
        scene.addActor(wrench, 200, -50);


        ripley.getBackpack().add(hammer);
        ripley.getBackpack().add(fireExtinguisher);
        ripley.getBackpack().add(wrench);
        ripley.getBackpack().shift();

        KeeperController keeperController = new KeeperController(ripley);
        scene.getInput().registerListener(keeperController);

        scene.getGame().pushActorContainer(ripley.getBackpack());


    }


    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        int windowHeight = scene.getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        scene.getGame().getOverlay().drawText("Energy: " +ripley.getHealth().getValue(), 120, yTextPos);
        scene.getGame().getOverlay().drawText("Ammo: " +ripley.getAmmo(), 320, yTextPos);

    }
}
