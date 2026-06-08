package org.indivaragroup.jdt17.task10.ballbox.model;

public record BallBox(int totalBalls, int blueBalls) {

    public int nonBlueBalls() {
        return totalBalls - blueBalls;
    }
}
