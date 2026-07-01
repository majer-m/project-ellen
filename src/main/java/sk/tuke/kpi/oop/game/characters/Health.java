package sk.tuke.kpi.oop.game.characters;

import java.util.ArrayList;
import java.util.List;

public class Health{

    private int currentValue;
    private int maxValue;
    private List<ExhaustionEffect> efects;

    public Health(int initialHealth, int maxHealth){
        this.currentValue = initialHealth;
        this.maxValue = maxHealth;
        efects = new ArrayList<>();
    }

    public Health(int initialHealth){
        currentValue = initialHealth;
        maxValue = initialHealth;
        efects = new ArrayList<>();
    }


    public int getValue(){
        return this.currentValue;
    }

    public void refill(int amount){

        if (currentValue + amount < maxValue) {
            currentValue = currentValue + amount;
        } else {
            restore();
        }

    }

    public void restore(){
        currentValue = maxValue;
    }

    public void drain(int amount){
        if(getValue() > 0) {
            if (currentValue > amount) {
                currentValue = currentValue - amount;
            } else {
                exhaust();
            }
        }
    }

    public void exhaust(){
        if(currentValue > 0){
            currentValue = 0;
        if (efects != null) {
            efects.forEach(ExhaustionEffect::apply);
        }
        }
    }

    @FunctionalInterface
    public interface ExhaustionEffect {
        void apply();
    }

    public void onExhaustion(ExhaustionEffect effect){

        if(efects != null){
            efects.add(effect);
        }
    }

    public void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public void setCurrentValue(int currentValue) {
        this.currentValue = currentValue;
    }


    public int getMaxValue() {
        return maxValue;
    }
}
