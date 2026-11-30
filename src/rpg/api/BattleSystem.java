package rpg.api;

import rpg.model.GameCharacter;

public interface BattleSystem {
    BattleResult fight(GameCharacter player, GameCharacter monster);
}
