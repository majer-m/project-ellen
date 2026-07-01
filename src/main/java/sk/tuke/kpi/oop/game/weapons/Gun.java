package sk.tuke.kpi.oop.game.weapons;

public class Gun extends Firearm{

    public Gun(int initialValue, int maxValue){
        super(initialValue, maxValue);
    }

    @Override
    protected Fireable createBullet() {
        return new Bullet();
    }
}
