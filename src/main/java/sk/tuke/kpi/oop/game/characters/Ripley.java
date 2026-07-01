package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

import java.util.Objects;

public class Ripley extends AbstractActor implements Movable, Alive, Keeper, Armed {
    private Animation ripleyAnimation;
    private Animation ripleyDeadAnimation;
    private Disposable disposable=null;
    private int speed;
    private int ammo;
    private Backpack backpack;
    private Health health;
    private Firearm firearm;
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("ripley died", Ripley.class);

    public Ripley(){
        super("Ellen");
        ripleyAnimation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(ripleyAnimation);
        ripleyDeadAnimation = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
        speed = 2;
        ripleyAnimation.stop();
        ammo = 100;
        //energy = 50;
        backpack = new Backpack("Ripley's backpack", 10);
        health = new Health(100, 100);
        firearm = new Gun(100, 150);

        health.onExhaustion(() -> {
            deadRipley();
        });
    }
    @Override
    public int getSpeed(){
        return this.speed;
    }

    @Override
    public void startedMoving(Direction direction) {
        Movable.super.startedMoving(direction);
        ripleyAnimation.play();
        ripleyAnimation.setRotation(direction.getAngle());
    }

    @Override
    public void stoppedMoving() {
        Movable.super.stoppedMoving();
        ripleyAnimation.stop();
    }

    /*
    public void setEnergy(int energy){
        this.energy = energy;
    }

    public int getEnergy(){
        return energy;
    }
    */

    public void setAmmo(int ammo){
        this.ammo = ammo;
    }
    public int getAmmo(){
        return ammo;
    }

    @Override
    public Backpack getBackpack() {
        return backpack;
    }

    public void decreaseHealth(){

        if(health.getValue() <= 0){
            deadRipley();
        }
        else {
            disposable = new Loop<>(
                new ActionSequence<>(
                    new Invoke<>(() -> {
                        if(health.getValue() <= 0) {
                            deadRipley();
                            return;
                        }
                        else {
                            getHealth().drain(5);
                        }
                    }),
                    new Wait<>(1)
                )
            ).scheduleFor(this);
        }

    }

    private void deadRipley(){
        setAnimation(ripleyDeadAnimation);
        Objects.requireNonNull(getScene()).getMessageBus().publish(RIPLEY_DIED, this);
    }

    public Disposable stopDecreaseHealth(){
        return disposable;
    }

    public void stats() {
        int windowHeight = Objects.requireNonNull(getScene()).getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        getScene().getGame().getOverlay().drawText("Health " +health.getValue(), 120, yTextPos);
        getScene().getGame().getOverlay().drawText("Ammo " +getAmmo(), 320, yTextPos);
    }


    @Override
    public Health getHealth() {
        return health;
    }
    @Override
    public void setFirearm(Firearm weapons) {
        firearm = weapons;
    }

    @Override
    public Firearm getFirearm() {
        return firearm;
    }
}
