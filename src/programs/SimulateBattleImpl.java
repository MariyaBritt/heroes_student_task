package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {

    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        while (hasAlive(playerArmy) && hasAlive(computerArmy)) {
            List<Unit> turnOrder = new ArrayList<>();

            for (Unit u : playerArmy.getUnits()) {
                if (u.isAlive()) turnOrder.add(u);
            }
            for (Unit u : computerArmy.getUnits()) {
                if (u.isAlive()) turnOrder.add(u);
            }

            // Сильные ходят первыми
            turnOrder.sort((a, b) -> Integer.compare(b.getBaseAttack(), a.getBaseAttack()));

            for (Unit unit : turnOrder) {
                if (!unit.isAlive()) continue;

                Unit target = unit.getProgram().attack();
                if (target != null && printBattleLog != null) {
                    printBattleLog.printBattleLog(unit, target);
                }
            }

            Thread.sleep(100);
        }
    }

    private boolean hasAlive(Army army) {
        for (Unit u : army.getUnits()) {
            if (u.isAlive()) return true;
        }
        return false;
    }
}