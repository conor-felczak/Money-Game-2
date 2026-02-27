import processing.core.PApplet;

public class App extends PApplet {

    CardGame cardGame = new MoneyGame();
    private int timer;

    public static void main(String[] args) {
        PApplet.main("App");
    }
    @Override
    public void settings() {
        size(600, 600);
    }

    @Override
    public void draw() {
        
        background(255);
        // Draw player hands
        for (int i = 0; i < cardGame.playerOneHand.getSize(); i++) {
            Card card = cardGame.playerOneHand.getCard(i);
            if (card != null) {
                card.draw(this);
            }
        }
        // Draw computer hand
        for (int i = 0; i < cardGame.playerTwoHand.getSize(); i++) {
            Card card = cardGame.playerTwoHand.getCard(i);
            if (card != null) {
                card.draw(this);
            }
        }

        if (MoneyGame.crowdInterest == 0) {
            MoneyGame.gameEnd();
        }

        if (MoneyGame.gonTime) {
            System.out.println(MoneyGame.rockPaperScissors());
            MoneyGame.rock = false;
            MoneyGame.paper = false;
            MoneyGame.scissors = false;
        }
        
        // Draw draw button
        fill(200);
        cardGame.drawButton.draw(this);

        

        fill(0);
        textAlign(CENTER, CENTER);
        text("Draw", cardGame.drawButton.x + cardGame.drawButton.width / 2, cardGame.drawButton.y + cardGame.drawButton.height / 2);

        // Display current player
        fill(0);
        textSize(16);
        text("Current Player: " + cardGame.getCurrentPlayer(), width / 2, 20);

        // Display deck size
        text("Deck Size: " + cardGame.getDeckSize(), width / 2,
                height - 20);
        // Display last played card
        if (cardGame.getLastPlayedCard() != null) {
            cardGame.getLastPlayedCard().setPosition(width / 2 - 40, height / 2 - 60, 80, 120);
            cardGame.getLastPlayedCard().draw(this);
        }
        if (cardGame.getCurrentPlayer() == "Player Two") {
            fill(0);
            textSize(16);
            text("Computer is thinking...", width / 2, height / 2 + 80);
            timer++;
            if (timer == 100) {
                cardGame.handleComputerTurn();
                timer = 0;
            }
        }

        cardGame.drawChoices(this);
    }

    
    @Override
    public void mousePressed() {
        if (MoneyGame.trolleyTime == false) {
            cardGame.handleDrawButtonClick(mouseX, mouseY);
            MoneyGame.gonMouseClicked(mouseX, mouseY);
            MoneyGame.paperMouseClicked(mouseX, mouseY);
            MoneyGame.rockMouseClicked(mouseX, mouseY);
            MoneyGame.scissorsMouseClicked(mouseX, mouseY);
            cardGame.handleCardClick(mouseX, mouseY);
            MoneyGame.devilClicked(mouseX, mouseY);
        }

        MoneyGame.trolleyBottomClicked(mouseX, mouseY);
        MoneyGame.trolleyTopClicked(mouseX, mouseY);
        if (MoneyGame.gameActive == false) {
            MoneyGame.restartClicked(mouseX, mouseY);
        }
    }

}
