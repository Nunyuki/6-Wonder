package game;

public class Conflict {
    private final Player winner;
    private final Player loser;
    private final boolean isDraw;
    private final int reward;

    public Conflict(Player winner, Player loser, boolean draw) {
        this.isDraw = draw;
        this.winner = winner;
        this.loser = loser;
        this.reward = 0;
    }

    public Conflict(Player winner, Player loser, boolean draw, int reward) {
        this.isDraw = draw;
        this.winner = winner;
        this.loser = loser;
        this.reward = reward;
    }
    public int getReward() {
        return reward;
    }

    public Player getWinner() {
        return winner;
    }

    public Player getLoser() {
        return loser;
    }

    public boolean isDraw() {
        return isDraw;
    }

}
