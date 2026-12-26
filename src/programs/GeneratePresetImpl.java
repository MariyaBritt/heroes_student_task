package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.ArrayList;
import java.util.List;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        List<Unit> armyUnits = new ArrayList<>();
        int remainingPoints = maxPoints;

        List<Unit> sortedTypes = new ArrayList<>(unitList);
        sortedTypes.sort((a, b) -> {
            double attackRatioA = (double) a.getBaseAttack() / a.getCost();
            double attackRatioB = (double) b.getBaseAttack() / b.getCost();
            if (Double.compare(attackRatioB, attackRatioA) != 0) {
                return Double.compare(attackRatioB, attackRatioA);
            }
            double healthRatioA = (double) a.getHealth() / a.getCost();
            double healthRatioB = (double) b.getHealth() / b.getCost();
            return Double.compare(healthRatioB, healthRatioA);
        });

        for (Unit type : sortedTypes) {
            int count = 0;
            while (count < 11 && remainingPoints >= type.getCost()) {
                int index = armyUnits.size();
                int x = 24 + (index % 3); // колонки 24, 25, 26
                int y = index / 3;        // 0..14, влезает в высоту 21

                Unit newUnit = new Unit(
                        type.getName() + "_" + index,
                        type.getUnitType(),
                        type.getHealth(),
                        type.getBaseAttack(),
                        type.getCost(),
                        type.getAttackType(),
                        type.getAttackBonuses(),
                        type.getDefenceBonuses(),
                        x,
                        y
                );

                armyUnits.add(newUnit);
                remainingPoints -= type.getCost();
                count++;
            }
        }

        Army army = new Army();
        army.setUnits(armyUnits);
        army.setPoints(maxPoints - remainingPoints);
        return army;
    }
}