package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Movable;

import java.util.List;

public class Alien extends AbstractActor implements Movable, Alive, Enemy {

    private Health health;
    public Alien(){
        setAnimation(new Animation("sprites/alien.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG));
    }

    @Override
    public int getSpeed() {
        return 2;
    }

    @Override
    public Health getHealth() {
        return health;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
        new ActionSequence<>(
            new Invoke<>(this::drainAlive),
            new Wait<>(0.5f)
        )
        ).scheduleFor(this);
    }

    public void drainAlive(){
        if(getScene() == null){
            return;
        }
        List<Actor> actorList;
        actorList = getScene().getActors();

        for (Actor actor : actorList){
            if(actorList instanceof Alive && !(actorList instanceof Enemy) && intersects(actor)){
                ((Alive) actor).getHealth().drain(3);
                new ActionSequence<>(
                    new Invoke<>(this::drainAlive),
                    new Wait<>(1)
                ).scheduleFor(this);

            }
        }
    }

}
