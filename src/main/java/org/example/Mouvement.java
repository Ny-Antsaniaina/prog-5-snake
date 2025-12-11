package org.example;

import org.example.Direction;

public class Mouvement {

    public Mouvement(Direction direction) {
    }

    public static int[] mouvement(int[] heigth , Direction direction) {
        int[] position = new int[]{heigth[0], heigth[1]};
        if(direction.equals(Direction.L)) {
            position[1]--;
        }else if(direction.equals(Direction.R)) {
            position[1]++;
        }else if(direction.equals(Direction.D)) {
            position[0]++;
        }
        else if(direction.equals(Direction.U)) {
            position[0]--;
        }
        return position;
    }
}
