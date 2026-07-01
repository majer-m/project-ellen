package sk.tuke.kpi.oop.game.weapons;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.characters.Alive;

public class Bullet extends AbstractActor implements Fireable {

    private int speed;
    private int damage;

    public Bullet(){
        setAnimation(new Animation("sprites/bullet.png", 16, 16));
        speed = 4;
        damage = 10;
    }
    @Override
    public void startedMoving(Direction direction) {
        if(direction != null){
            getAnimation().setRotation(direction.getAngle());
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    private void bulletHit(){
        for (Actor actor : getScene().getActors()) {
            if (intersects(actor) && (actor instanceof Alive)) {
                ((Alive) actor).getHealth().drain(damage);
                collidedWithWall();
            }

        }
    }

    @Override
    public void collidedWithWall() {
        getScene().removeActor(this);
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
            new Invoke<>(this::bulletHit)
        ).scheduleFor(this);
    }
}
