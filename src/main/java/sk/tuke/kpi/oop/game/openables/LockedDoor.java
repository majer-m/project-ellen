package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.Actor;

public class LockedDoor extends Door {

    private boolean lock;

    public LockedDoor() {
        lock = true;
    }

    public void lock() {
        lock = true;
        this.close();
    }

    public void unlock() {
        lock = false;
        this.open();
    }

    public boolean isLocked() {
        return lock;
    }

    @Override
    public void useWith(Actor actor) {
        if (!isLocked()) {
            super.useWith(actor);
        }
    }
}
