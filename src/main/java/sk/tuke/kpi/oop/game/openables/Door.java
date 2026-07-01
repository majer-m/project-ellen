package sk.tuke.kpi.oop.game.openables;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;


public class Door extends AbstractActor implements Usable<Actor>, Openable {

    private Animation closeDoorAnimV;
    private Animation openDoorAnimV;

    private Animation closeDoorAnimH;
    private Animation openDoorAnimH;
    private boolean isOpen;
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);

    private enum Orientation {HORIZONTAL, VERTICAL}


    public Door(){
        closeDoorAnimV = new Animation("sprites/vdoor.png", 16, 32);
        openDoorAnimV = new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED);
        setAnimation(closeDoorAnimV);
        getAnimation().stop();
        isOpen = false;
    }

    public Door(String name, Orientation orientation){
        if(orientation == Orientation.HORIZONTAL){
            closeDoorAnimH = new Animation("sprites/hdoor.png", 16, 32);
            openDoorAnimH = new Animation("sprites/hdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED);
            setAnimation(closeDoorAnimH);
            getAnimation().stop();
            isOpen = false;

        }
        if(orientation == Orientation.VERTICAL){
            closeDoorAnimV = new Animation("sprites/vdoor.png", 16, 32);
            openDoorAnimV = new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED);
            setAnimation(closeDoorAnimV);
            getAnimation().stop();
            isOpen = false;
        }
    }

    @Override
    public void useWith(Actor actor) {
        if(isOpen()){
            close();
        }
        else{
            open();
        }
    }

    @Override
    public void open() {
        isOpen = true;
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16 ).setType(MapTile.Type.CLEAR);
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16 +1).setType(MapTile.Type.CLEAR);
        setAnimation(openDoorAnimV);
        getAnimation().play();
        getAnimation().stop();
        getScene().getMessageBus().publish(DOOR_OPENED, this);


    }

    @Override
    public void close() {
        isOpen = false;
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16).setType(MapTile.Type.WALL);
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16 + 1).setType(MapTile.Type.WALL);
        setAnimation(closeDoorAnimV);
        getAnimation().setPlayMode(Animation.PlayMode.ONCE);
        getAnimation().play();
        getAnimation().stop();
        getScene().getMessageBus().publish(DOOR_CLOSED, this);
    }

    @Override
    public boolean isOpen() {
        return isOpen;
    }


    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16).setType(MapTile.Type.WALL);
        getScene().getMap().getTile(getPosX() / 16, getPosY() / 16 + 1).setType(MapTile.Type.WALL);
    }
}
