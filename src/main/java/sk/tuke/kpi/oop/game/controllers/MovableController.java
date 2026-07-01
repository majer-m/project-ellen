package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.Map;

public class MovableController implements KeyboardListener {

    private Input.Key key1 =null;
    private Input.Key key2 =null;
    private Movable actor;
    private Disposable disposable;

    private Map<Input.Key, Direction> keyDirectionMap = Map.ofEntries(
        Map.entry(Input.Key.UP, Direction.NORTH),
        Map.entry(Input.Key.RIGHT, Direction.EAST),
        Map.entry(Input.Key.DOWN, Direction.SOUTH),
        Map.entry(Input.Key.LEFT, Direction.WEST)

    );

    private Move<Movable> move = null;

    @Override
    public void keyPressed(@NotNull Input.Key key) {
        if(keyDirectionMap.containsKey(key)) {

            if(key1==null)
            {
                key1 = key;
            }
            else if(key2==null)
            {
                key2=key;
            }

            nextStep();
        }

    }

    private void nextStep(){
        Direction nextDirection = null;
        if(key1 == null && key2 != null){
            key1 = key2;
            key2 = null;
        }
        if(key1 != null) {
            nextDirection = keyDirectionMap.get(key1);
        }
        if (key2 != null){
            nextDirection = nextDirection.combine(keyDirectionMap.get(key2));
        }

        stopMove();
        if(nextDirection != null) {
            move = new Move<>(nextDirection, Float.MAX_VALUE);
            disposable = move.scheduleFor(actor);
        }
        }



    @Override
    public void keyReleased(@NotNull Input.Key key) {
        if(keyDirectionMap.containsKey(key)) {

            if(key == key1){
                key1 = null;
            }
            if(key == key2){
                key2 = null;
            }
        }
        nextStep();
    }

    public MovableController(Movable actor) {
        this.actor = actor;
    }


    private  void stopMove(){
        if(move != null) {
            move.stop();
            disposable.dispose();
            move = null;
        }
    }
}
