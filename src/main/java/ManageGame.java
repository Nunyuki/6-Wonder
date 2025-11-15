import game.*;
import game.resource.Production;
import game.wonder.WonderStage;

import javax.swing.*;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class ManageGame {

    private static int numberOfPlayers;

    private static SevenWonders game;

    /**
     * Checks if a player with the given name exists in the current game.
     * @param name the name of the player to check
     * @return true if a player with the given name exists in the current game, false otherwise.
     */
    private static boolean playerExists(String name) {
        for (Player player : game.getPlayers()) {
            if (player.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }



    /**
     * Asks the name of each player, then creates player with the given name
     * @param scanner the scanner opened in the main
     */
    private static void createPlayers(Scanner scanner) {
        for(int i = 0; i<numberOfPlayers;i++) {
            System.out.print("Entrer votre nom: ");
            String name= scanner.nextLine();
            if(playerExists(name)){
                System.out.println("Ce nom est déja utilisé\n");
                i--;
                continue;
            }if(name.equals("")){
                System.out.println("Nom non conforme\n");
                i--;
                continue;
            }
            game.addPlayer(name);
            System.out.println("Joueur " + name + " enregistré\n");
        }
    }

    /**
     * Shows the final results at the end of the game
     * For each player, shows the number of scientific points, tresor points (gained with the player's coins)
     * and the final victory points
     * Finally, gives the winner of the game
     */
    private static void showResults(){
        for (int i=0; i<numberOfPlayers; i++) {
            Player player = game.getPlayers().get(i);
            int scientificPoints = player.countScientificPoints();
            player.addVictoryPoints(scientificPoints);
            System.out.println("Le joueur " + player.getName() + " a gagné " + scientificPoints + " points scientifiques");
            int tresorPoints = game.countCoinsPoint(player);
            System.out.println("Le joueur " + player.getName() + " a gagné " + tresorPoints + " points de trésor");
            int victoryPoints = player.getVictoryPoints();
            System.out.println("Le joueur " + player.getName() + " a gagné " + victoryPoints + " au total");
        }
        Player winner = game.findWinner();
        System.out.println("Le gagnant est le joueur " + winner.getName());
    }

    public static int buyOneResource(Player player, int numAction, int numCard, Scanner scanner){
      if(numAction == 2 || numAction == 3){
        if(player.getCoins()<2){
          return 1;
        }
        Production need = null;
        if(numAction == 2){
          need = player.needResource(player.getHand().get(numCard - 1).getCost());
        }

        else{
          for(WonderStage wonder: player.getWonder().getStages()){
            if(!wonder.isBuilt()){
              need = player.needResource(wonder.getCost());
              break;
            }
          }
        }

        if(need == null){
          System.out.println("Trop de ressources manquants sont nécessaires.");
          return 1;
        }
        System.out.println(need.getDisplayName());

        Player left = game.getLeftNeighbor(player);
        Player right = game.getRightNeighbor(player);

        boolean lefthave = left.checkResources(need.getResource(), 1);
        boolean righthave = right.checkResources(need.getResource(), 1);

        if(!lefthave && !righthave){
          System.out.println("Aucun voisin ne possède la ressource "+need.getResource().getDisplayName());
          return 1;
        }
        int response;
        Player index;

        if(lefthave){
          if(righthave){     
            System.out.println("Veux tu acheter une ressource chez ton voisin de \n1/ Gauche "+left.getName()+"\n2/ Droite "+right.getName());
            response = 0;
            do{
              try {
                response = scanner.nextInt();
                
              }catch (Exception e) {
                scanner.next();
              }
              if(response!=1 && response!=2){
                System.out.println("Veuillez répondre par \n1/ Gauche\n2/ Droite");
              }
            }while(response!=1 && response!=2);
            if(response == 1){
              index = left;
            }
          
            else{
              index = right;
            }
          }
          else{
            index = left;
          }
        }
        else{
          index = right;
        }
        System.out.println("Veux-tu acheter la ressource "+need.getResource().getDisplayName()+" à "+ index.getName() + "\n1/Oui\n2/Non");
        response = 0;

        do{
          try {
            response = scanner.nextInt();
            
          }catch (Exception e) {
            scanner.next();
          }
          if(response!=1 && response!=2){
            System.out.println("Veuillez répondre par \n1/ Oui\n2/ Non");
          }
        }while(response!=1 && response!=2);

        if(response == 1){
          index.addCoins(2);
          player.addCoins(-2);
          if(numAction == 2){
            player.buildCard(player.getHand().get(numCard - 1),true);
            System.out.println("La carte a été achetée");
          }
          else{
            player.buildStage(player.getHand().get(numCard - 1),true);
            System.out.println("L'étape de la merveille a été construite");
          }
          return 0;
        }
        else{
          System.out.println("Tu n'as pas les ressources nécessaires ! Choisis une autre carte.");
          return 1;
        }
      }
      return 1;
    }

    /**
     * Displays the ranking of players based on their victory points.
     */
    private static void showLeaderboard() {
        game.getPlayers().sort(Comparator.comparingInt(Player::getVictoryPoints).reversed());
        System.out.println("\n-----CLASSEMENT DES JOUEURS-----");
        for (int i=0; i<numberOfPlayers; i++) {
            Player p = game.getPlayers().get(i);
            System.out.println((i+1) + " - " + p.getName() + " avec " + p.getVictoryPoints() + " points de victoire.");
        }
    }

    /**
     * Remove a player from the game and decrease the number of players
     * @param players all players
     * @param player th player currently playing
     */
    private static void forfeit(List<Player> players, Player player){
      players.remove(player);
      numberOfPlayers--;
    }

    /**
     * A basic player turn :
     * Shows the hand of the player and the player information (his wonder and its stages, his productions, his rewards
     * (coins, victory points, shields and scientific emblem)
     * Then asks the player which card he wants to play
     * And which action he wants to do (build the card, build the stage or sell the card)
     * @param players all players
     * @param player the player currently playing
     * @param scanner the scanner opened in the main
     */
    private static void playerTurn(List<Player> players, Player player,Scanner scanner){
        int numCard = 0;
        boolean success = false;
        while(!success) {
            boolean successCard = false;
            do {
                System.out.println(player.toString());
                System.out.println(player.getHand().toString());
                System.out.println("Il vous est possible d'acheter une de vos ressources chez un voisin au prix de 2 pièces, pour construire une de vos cartes ou une étape de votre merveille.\nVous ne pouvez acheter qu'une seule ressource.\n");
                System.out.println("Quelle carte souhaitez-vous jouer ?");
                System.out.println("Veuillez entrer le numéro de la carte voulue");
                try {
                    numCard = scanner.nextInt();
                }
                catch (Exception e) {
                    System.out.println("Veuillez entrer un numéro de carte valide !\n");
                    scanner.next();
                    continue;
                }
                if(numCard > player.getHand().size() || numCard <= 0 ){
                    System.out.println("L'indice de la carte saisie n'est pas valide, veuillez choisir une nouvelle fois\n");
                    continue;
                }
                successCard =  true;
                // } while (numCard > player.getHand().size() || numCard <= 0);
            } while (!successCard);
            int numAction = 0;
            do {
              System.out.println("Souhaitez-vous : \n1/ La vendre \n2/ L'acheter \n3/ Construire une étape de votre Merveille \n4/ Revenir en arrière dans la séléction des cartes\n5/ Abandonner la partie");
              try {
                numAction = scanner.nextInt();
              }
              catch (Exception e) {
                  System.out.println("Veuillez entrer un numéro de carte valide !\n");
                  scanner.next();
              }
            } while (numAction < 1 || numAction > 5);
            if (numAction == 4) {
                continue;
            }
  
            if(numAction == 5) {
              forfeit(players,player);
              break;
            }

            success = switch (numAction) {
                case (1) -> player.sellCard(player.getHand().get(numCard - 1));
                case (2) -> player.buildCard(player.getHand().get(numCard - 1),false);
                case (3) -> player.buildStage(player.getHand().get(numCard - 1),false);
                default -> throw new IllegalStateException("Ce choix n'existe pas !");
            };
            if (!success) {
              int build = buyOneResource(player, numAction, numCard, scanner);
              if(build == 0){
                break;
              }
            }
            else{
                System.out.println("Tour du joueur "+player.getName() + " terminé !\n");
            }
        }
      }
      

    /**
     * Creates the game and manages it
     * @param args the arguments of main function
     */
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            SevenWondersFrame frame = new SevenWondersFrame("Seven Wonders Game");
            frame.setGameState(GameState.MAIN_MENU);
        });
        Scanner scanner = new Scanner(System.in);
        game = new SevenWonders();
        boolean successNumberOfPlayers = false;
        do {
            System.out.println("Combien de joueurs pour cette partie ?");
            try {
                numberOfPlayers = scanner.nextInt();
            }
            catch (Exception e) {
                System.out.println("Veuillez entrer un nombre de joueurs valide !");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();
            if (numberOfPlayers > 1 && numberOfPlayers <= 7) {
                successNumberOfPlayers = true;
            }else{
                System.out.println("Veuillez entrer un nombre de joueurs entre 2 et 7 !");
            }
        } while (!successNumberOfPlayers);
        createPlayers(scanner);
        game.setAge(new Age(1, Initialization.createCardAge1(numberOfPlayers),1));
        for(int a=0;a<3;a++) { //3 âges
            game.distributeCards();
            for(int n=1;n<=6;n++) { // 6 tours par âge
                System.out.println("Game.Age : " + game.getAge().getNum() + "   Tour: " + n + "\n");
                for(int p=numberOfPlayers-1; p>=0;p--) { //chaque joueur
                    Player player = game.getPlayers().get(p);
                    playerTurn(game.getPlayers(), player,scanner);
                  if(numberOfPlayers == 1){
                    System.out.println(game.getPlayers().get(0).getName()+" gagne par forfait!");
                    System.out.println("Jeu terminé !!");
                    System.exit(0);
                  }
              }
              game.switchHands();

            }
            System.out.println("************ BATAILLE ************");
            if (game.getPlayers().size() <= 1) {
                System.out.println("Pas assez de joueurs pour la bataille !");
            }
            for(Conflict c : game.battle()){
                if(c.isDraw()){
                    System.out.println("---- Égalité entre les joueurs "+ c.getWinner().getName() + " et "+ c.getLoser().getName()+" ----");
                }else{
                    System.out.println(c.getWinner().getName() +" a gagné la bataille ! Il remporte " + c.getReward() +
                            " point(s) de victoire\n"+c.getLoser().getName()+ " a perdu la bataille... Il perd 1 point de victoire");
                }
            }
            System.out.println("************ FIN BATAILLE ************");
            if(game.getAge().getNum() == 3){
                break;
            }
            game.changeAge();
            game.resetAllHands();
        }
        showResults();
        showLeaderboard();
        System.out.println("\nJeu Terminé");
        scanner.close();
        System.exit(0);
    }
}
