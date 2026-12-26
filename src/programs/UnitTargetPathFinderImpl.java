package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        Set<String> occupied = new HashSet<>();
        for (Unit u : existingUnitList) {
            if (u.isAlive() && u != attackUnit && u != targetUnit) {
                occupied.add(u.getxCoordinate() + "," + u.getyCoordinate());
            }
        }

        int[][] dirs = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };

        Queue<int[]> queue = new LinkedList<>();
        Map<String, String> parent = new HashMap<>();

        String startKey = startX + "," + startY;
        queue.add(new int[]{startX, startY});
        parent.put(startKey, null);

        boolean found = false;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0], y = cur[1];

            if (x == targetX && y == targetY) {
                found = true;
                break;
            }

            for (int[] d : dirs) {
                int nx = x + d[0];
                int ny = y + d[1];

                if (nx < 0 || nx >= 27 || ny < 0 || ny >= 21) continue;

                String key = nx + "," + ny;
                if (parent.containsKey(key)) continue;
                if (occupied.contains(key)) continue;

                parent.put(key, x + "," + y);
                queue.add(new int[]{nx, ny});
            }
        }

        if (!found) {
            return Collections.emptyList();
        }

        LinkedList<Edge> path = new LinkedList<>();
        String curKey = targetX + "," + targetY;

        while (curKey != null) {
            String[] parts = curKey.split(",");
            path.addFirst(new Edge(
                    Integer.parseInt(parts[0]),
                    Integer.parseInt(parts[1])
            ));
            curKey = parent.get(curKey);
        }

        return path;
    }
}