package sk.tuke.kpi.oop.game.actions;


import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;


public class Move<A extends Movable> implements Action<A> {


    private A actor;
    private Direction direction;
    private float duration;
    private boolean done;
    private int first;


    public Move(Direction direction, float duration) {
        this.direction = direction;
        this.duration = duration;
        done = false;
        this.first = 0;
    }

    @Nullable
    @Override
    public A getActor() {
        return actor;
    }

    @Override
    public void setActor(A actor) {
        this.actor = actor;
    }

    @Override
    public boolean isDone() {
        return done;
    }

    @Override
    public void reset() {
        actor.stoppedMoving();
        done = false;
        duration = 0;
        first = 0;
    }

    @Override
    public void execute(float deltaTime) {
        if (getActor() == null) {
            return;
        }
        duration = duration - deltaTime;
        if(!isDone()) {

            if (first == 0) {
                actor.startedMoving(direction);
                first = first + 1;
            }
            if (duration > 0) {
                actor.setPosition(actor.getPosX() + direction.getDx() * actor.getSpeed(), actor.getPosY() + direction.getDy() * actor.getSpeed());

                if(getActor().getScene().getMap().intersectsWithWall(actor)){
                    actor.setPosition(actor.getPosX() - direction.getDx() * actor.getSpeed(), actor.getPosY() - direction.getDy() * actor.getSpeed());
                    actor.collidedWithWall();
                }
            }
            else {
                stop();
            }
        }

    }


    public void stop(){
        if(actor != null) {
            done = true;
            actor.stoppedMoving();
        }
    }

}


