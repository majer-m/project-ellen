package sk.tuke.kpi.oop.game.weapons;

public abstract class Firearm {
    private int currentValue;
    private int maxValue;

    public Firearm(int initialAmmo, int maxAmmo){
        currentValue = initialAmmo;
        maxValue = maxAmmo;
    }

    public Firearm(int initialAmmo){
        currentValue = initialAmmo;
        maxValue = initialAmmo;
    }

    public int getAmmo(){
        return currentValue;
    }

    public int getMaxValue(){
        return maxValue;
    }

    public void reload(int newAmmo){
        if(currentValue != maxValue) {
            if (currentValue + newAmmo < maxValue) {
                currentValue = currentValue + newAmmo;
            } else {
                currentValue = maxValue;
            }
        }
    }

    protected abstract Fireable createBullet();

    public Fireable fire(){
        if(currentValue > 0){
            currentValue--;
            return createBullet();
        }
        else {
            return null;
        }
    }

    public void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public void setCurrentValue(int currentValue) {
        this.currentValue = currentValue;
    }

}
