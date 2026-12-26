package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> result = new ArrayList<>();

        for (List<Unit> row : unitsByRow) {
            if (row == null || row.isEmpty()) continue;

            Unit candidate = null;
            for (Unit unit : row) {
                if (unit == null || !unit.isAlive()) continue;

                if (candidate == null) {
                    candidate = unit;
                } else if (isLeftArmyTarget) {
                    // атакуем левую армию (компьютер) — нужен самый правый (max x)
                    if (unit.getxCoordinate() > candidate.getxCoordinate()) {
                        candidate = unit;
                    }
                } else {
                    // атакуем правую армию (игрок) — нужен самый левый (min x)
                    if (unit.getxCoordinate() < candidate.getxCoordinate()) {
                        candidate = unit;
                    }
                }
            }

            if (candidate != null) {
                result.add(candidate);
            }
        }

        return result;
    }
}