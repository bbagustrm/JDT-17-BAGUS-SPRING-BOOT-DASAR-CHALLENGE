package org.indivaragroup.jdt17.task10.ballbox.service;

import org.indivaragroup.jdt17.task10.ballbox.model.BallBox;
import org.springframework.stereotype.Service;

@Service
public class BallBoxService {

    public int calculateBlueBallsToRemove(BallBox box, double targetPercentage) {

        int nonBlueBalls = box.nonBlueBalls();

        int remainingTotal =
                (int) (nonBlueBalls / (1 - targetPercentage));

        return box.totalBalls() - remainingTotal;
    }
}