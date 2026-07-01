package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.List;


public class ChainBomb extends TimeBomb{

    public ChainBomb(float time) {
        super(time);
    }

    @Override
    public void explodedBomb() {
        super.explodedBomb();

        Ellipse2D.Float Ellipse = new Ellipse2D.Float(this.getPosX()-50, this.getPosY()-50, 102, 102);
        List<Actor> actorList = getScene().getActors();
        for(Actor actor: actorList){
            if(actor instanceof ChainBomb && !((ChainBomb) actor).isActivated()){
                Rectangle2D.Float Rectangle = new Rectangle2D.Float(actor.getPosX() - actor.getHeight()/2, actor.getPosY() - actor.getHeight()/2, actor.getWidth(), actor.getHeight() );

                if(Ellipse.intersects(Rectangle)){
                    ((ChainBomb) actor).activate();
                }
            }
        }
    }
}
