package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.backends.lwjgl.LwjglBackend;
import sk.tuke.kpi.oop.game.scenarios.EscapeRoom;
import sk.tuke.kpi.oop.game.scenarios.FirstSteps;
import sk.tuke.kpi.oop.game.scenarios.MissionImpossible;
import sk.tuke.kpi.oop.game.scenarios.TrainingGameplay;

public class Main {
    public static void main(String[] args) {
        WindowSetup windowSetup = new WindowSetup("Project Ellen", 800, 600);
        Game game = new GameApplication(windowSetup, new LwjglBackend());
        Scene scene = new World("escape-room", "maps/escape-room.tmx",  new EscapeRoom.Factory());

        FirstSteps firstSteps = new FirstSteps();
        TrainingGameplay trainingGameplay = new TrainingGameplay();
        MissionImpossible missionImpossible = new MissionImpossible();
        EscapeRoom escapeRoom = new EscapeRoom();

        //game.addScene(scene);
        //scene.addListener(missionImpossible);
        //game.getInput().onKeyPressed(Input.Key.ESCAPE, game::stop);
        //game.start();

        game.addScene(scene);
        scene.addListener(escapeRoom);
        game.getInput().onKeyPressed(Input.Key.ESCAPE, game::stop);
        game.start();

    }
}
