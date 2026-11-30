package rpg.api;

import rpg.model.GameCharacter;

public interface MonsterFactory {
    GameCharacter createNormal(int stage);
    GameCharacter createBoss(int stage);
}
