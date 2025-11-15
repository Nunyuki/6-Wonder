package game;

import game.card.Hand;
import game.wonder.Wonder;
import interfaceGraphique.SevenWondersGUI;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

/**
 * The game.SevenWonders class represents the game Seven Wonders.
 * <p>It contains methods that simulate different aspects of the game, such as distributing cards to players, switching hands between players, and executing battles.</p>
 */

public class SevenWonders {

	private final List<Player> players;
	private Age age;
	private Player currentPlayer;
	private final List<Wonder> wonderList;

	/**
	 * Constructs a new game.SevenWonders object by creating a list of wonders, initializing the age to 1, and creating an empty list of players.
	 */
	public SevenWonders(){
		this.wonderList=Initialization.createWonder();
		//this.age= new Game.Age(1, game.Initialization.createCardAge1(),1);
		this.players = new ArrayList<>();
		this.currentPlayer = null;
	}

	/**
	 * Returns the current age.
	 @return the current age
	 */
	public Age getAge() {
		return this.age;
	}

	public void setAge(Age age) {
		this.age = age;
	}

	/**
	 * Returns the list of wonders.
	 @return the list of wonders
	 */
	public List<Wonder> getWonderList(){
		return this.wonderList;
	}

	/**
	 * Returns the list of players.
	 @return the list of players
	 */
	public List<Player> getPlayers() {
		return players;
	}

	/**
	 * Distributes seven cards to each player by shuffling the age's list of cards and then adding them to each player's hand.
	 */
	public void distributeCards() {
		Collections.shuffle(age.getCards());
		for (int i = 0; i < 7; i++) {
	    	for (Player player : players) {
				player.getHand().add(age.getCards().remove(0));
	        }
	    }
	}

	/**
	 * Returns the number of victory points gained from the player's coins.
	 * <p>For example, if a given player has 6 coins, they will win 2 victory points.</p>
	 *
	 * @param player player the player to count the victory points for
	 * @return the number of victory points gained
	 */
	public int countCoinsPoint(Player player) {
		int result = player.getCoins() / 3;
		player.addVictoryPoints(result);
		return result;
	}

	/**
	 * Switches the hands of the players in an anti-clockwise direction.
	 */
	private void switchHandsAntiClockwise() {
		Hand temp = players.get(0).getHand();

		for (int i = 0; i < players.size() - 1; i++) {
			Hand currentHand = players.get(i + 1).getHand();
			players.get(i).setHand(currentHand);
		}
		players.get(players.size() - 1).setHand(temp);
	}

	/**
	 * Switches the hands of the players in a clockwise direction.
	 */
	private void switchHandsClockwise() {
		Hand temp = players.get(players.size() - 1).getHand();

		for (int i = players.size() - 1; i > 0; i--) {
			Hand currentHand = players.get(i - 1).getHand();
			players.get(i).setHand(currentHand);
		}

		players.get(0).setHand(temp);
	}

	public Player getCurrentPlayer() {
		return currentPlayer;
	}

	public void setCurrentPlayer(Player currentPlayer) {
		this.currentPlayer = currentPlayer;
	}

	/**
	 * Switches hands between players at the end of a turn. The direction depends on the current age.
	 */
	public void switchHands() {
		if (this.age.getNum() % 2 == 1)
			switchHandsClockwise();
		else
			switchHandsAntiClockwise();
	}

	/**
	 * Reset all player's hand to an empty one
	 */
	public void resetAllHands(){
		for (Player player : players) {
			Hand h = new Hand();
			player.setHand(h);
		}
	}

	/**
	 * Simulates a conflict between two players and adds or subdues a given number of victory points depending on the result.
	 * <p>
	 * If it's a tie then nothing changes.
	 * The looser will lose one victory point, and the winner will see its number of victory points increase.
	 *
	 * @param playerOne one of the player in the conflict
	 * @param playerTwo the other player in the conflict
	 * @param reward    number of victory points won in case of victory (depengin on the age we are in)
	 * @return the conflict
	 */
	public Conflict conflict(Player playerOne, Player playerTwo, int reward) {

		if (playerOne.getShields() == playerTwo.getShields()){
			return new Conflict(playerOne,playerTwo,true);
		}
		else if (playerOne.getShields() > playerTwo.getShields()) {
			playerOne.setVictoryPoints(playerOne.getVictoryPoints() + reward);
			playerTwo.setVictoryPoints(playerTwo.getVictoryPoints() - 1);
			return new Conflict(playerOne, playerTwo, false,reward);
		}
		else {
			playerTwo.setVictoryPoints(playerTwo.getVictoryPoints() + reward);
			playerOne.setVictoryPoints(playerOne.getVictoryPoints() - 1);
			return new Conflict(playerTwo,playerOne,false,reward);
		}
	}

	/**
	 * Executes the battles between each player and their neighbors.
	 *  @return every conflict that occurred during this age
	 */
	public List<Conflict> battle() {
		List<Conflict> conflicts = new ArrayList<>();
		int reward = this.age.getPVReward();
		if(players.size() > 2) {
			for (int i = 0; i < players.size() - 1; i++) {
				conflicts.add(conflict(players.get(i), players.get(i + 1), reward));
			}
		}
		conflicts.add((conflict(players.get(0), players.get(players.size() - 1), reward)));
		return conflicts;
	}

	/**
	 * Adds a new player to the game with the given name and assigns them a random unattributed wonder from the wonder list.
	 * <p>
	 * The player is then given 3 coins, and their scientific rewards and production are set accordingly.
	 *
	 * @param name the name chosen by the player
	 */
	public void addPlayer(String name) {
		Collections.shuffle(wonderList);
		Wonder playerWonder = null;

		for (Wonder wonder : wonderList) {
			if (!wonder.isAssigned()) {
				playerWonder = wonder;
				playerWonder.setAssigned(true);
				break;
			}
		}

		Player newPlayer = new Player(name);
		newPlayer.addCoins(3);
		newPlayer.setScientificRewards();
		newPlayer.setProduction();
		newPlayer.setWonder(playerWonder);
		newPlayer.setGame(this);
		players.add(newPlayer);
	}

	/**
	 * Finds the winner among all the players.
	 * <p>
	 * For example, if game.Player 1 has 10 VP and game.Player 2 has 5VP, it should return game.Player 1.
	 *
	 * @return the player who won, the player with the most victory points
	 */
	public Player findWinner() {
		Player winner = players.get(0);
		for (Player player: players){
			winner = player.getVictoryPoints() > winner.getVictoryPoints() ? player:winner;
		}
		return winner;
	}

	/**
	 * Switches from one age to another.
	 * <p>
	 * For example, we are in the age I, after 6 turns we need to go to the age II, this function will also initialize the new age depending on the previous one.
	 */
	public void changeAge(){
		int age_num = age.getNum();
		switch (age_num) {
			case 1 -> age = new Age(age_num + 1, Initialization.createCardAge2(players.size()), 3);
			case 2 -> age = new Age(age_num + 1, Initialization.createCardAge3(players.size()), 5);
			default -> SevenWondersGUI.endGame();
		}
	}

	/**
	 * Returns the player to the right of the given player.
	 *
	 * @param player the player
	 * @return the player to the right
	 */
	public Player getRightNeighbor(Player player) {
		int currentIndex = players.indexOf(player);
		if (currentIndex == players.size()-1) return players.get(0);
		else return players.get(currentIndex+1);
	}

	/**
	 * Returns the player to the left of the given player.
	 *
	 * @param player the player
	 * @return the player to the left
	 */
	public Player getLeftNeighbor(Player player) {
		int currentIndex = players.indexOf(player);
		if (currentIndex == 0) return players.get(players.size()-1);
		else return players.get(currentIndex-1);
	}

}
