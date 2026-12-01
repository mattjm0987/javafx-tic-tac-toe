------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------

PROJECT TITLE: Tic-Tac-Toe
PURPOSE OF PROJECT: Tic-Tac-Toe Game
VERSION or DATE: 1.0 
HOW TO START THIS PROJECT:
AUTHOR: Matthew Morava
USER INSTRUCTIONS: Play game and have fun!

Redo D1 use the interface more optimally, redo D2 as well and D10B
For D10B you want to account for a possible programmer error rather than a user error.
Keep your current exception class but then also add some thing like a NullPointerException
or some other error caused by the programmer rather than the user.
IE calling an object that has a null reference.

for D10B in short look for a exception caused by the programmer

Requirement D2:
Lines 19-23 from Player class (abstract class):
@Override
    public String toString()
    {
        return name + " " + symbol + " ";
    }
    
Lines 7-11 from NewPlayer class (Child class)
@Override
    public String toString()
    {
        return super.toString() + "Press button to roll dice whoever rolls higher goes first.";
    }

Explanation for D2:
Here I override the toString method initially in the abstract Player class so that it can return the name and symbol
for a given player with a space in between them. After I take this method and call it using super in my child class
called NewPlayer where I concatenate the String "Press button to roll dice whoever rolls higher goes first." I do this
so that I can combine the current players name and symbol with this statement that explains the concept of my dice roll
button so that the players can know who's turn it is and who gets to go first. Upon pressing the "Roll Dice" button the
players name and symbol will change.

Requirement D3:

Line 1 from Player(abstract class):

public abstract class Player

Explanation for D3:
Here I created an abstract class to represent what both individual players have (instance variables)
and what they can do (instance methods). This is done for organization making my code easier to read and follow as well as
so that in my NewPlayer class I can use a more specific toString method and add more onto it.
As well as easily add other more specific functionality to my NewPlayer class in the future.

Requirement D4:

Lines 7 -11 from NewPlayer class:
@Override
    public String toString()
    {
        return super.toString() + "Press button to roll dice whoever rolls higher goes first.";
    }

Explanation for D4:
Here I override the toString method in my non-abstract class called NewPlayer that was prevoiusly
overridden in the abstract class Player. In this method I also call the original overridden toString (using super)
that combines the players name and symbol and I concatenate it to a new String. This is done for my 
dice roll button logic and to switch back and forth between Players names so that they know who rolled higher
and who can go first.

Requirement D5A and D5B:

D5A Lines 180-238 from GameBoard class:

rect.setOnMouseClicked(new EventHandler<MouseEvent>(){
            @Override
            public void handle(MouseEvent event)
            {
                ImageView symbol = new ImageView();
                Image x = new Image("letterX.png");
                Image o = new Image("letterO.png");
                if(currentPlayer.getSymbol() == "X")
                {
                    try{
                        logic.recordMove(row,col);
                    }
                    catch(IllegalStateException e){
                        Label error = new Label(e.getMessage());
                        error.setLayoutX(155);
                        error.setLayoutY(60);
                        root.getChildren().add(error);
                        return;
                    }
                    symbol.setImage(x);
                    symbol.setFitWidth(80);
                    symbol.setPreserveRatio(true);
                    root.getChildren().add(symbol);
                }
                else
                {
                    try{
                        logic.recordMove(row,col);
                    }
                    catch(IllegalStateException e)
                    {
                        Label error = new Label(e.getMessage());
                        error.setLayoutX(155);
                        error.setLayoutY(60);
                        root.getChildren().add(error);
                        return;
                    }
                    symbol.setImage(o);
                    symbol.setFitWidth(80);
                    symbol.setPreserveRatio(true);
                    root.getChildren().add(symbol);
                }
                symbol.setX(rect.getX() + (rect.getWidth() - symbol.getBoundsInLocal().getWidth()) / 2);
                symbol.setY(rect.getY() + (rect.getHeight() - symbol.getBoundsInLocal().getHeight()) / 2);
                logic.checkWinner();
                logic.checkDraw();
                if(logic.checkWinner())
                {
                    winAmount++;
                    wins.setText("Wins:" + winAmount);
                }
                else if(logic.checkDraw())
                {
                    drawAmount++;
                    draws.setText("Draws:" + drawAmount);
                }
                nextTurn();
            }
        });
D5B Lines 111-113 from GameBoard class:

fieldOne.setOnAction(event -> {
            labelOne.setText(fieldOne.getText());
        });
        
Explanation for D5A and D5B:
D5A is a anonymous class that I created so that when a user clicks on a rectangle(rectangles are set as transparent
and not visible to user) that represents one square of the tic-tac-toe board it pastes the appropiate symbol being either
X or O depending on which players turn it is (playerOne or playerTwo). This anonymous class does this by using try-catch
logic to prevent a user from placing a symbol on the same spot twice as well as using the corresponding coordinates on the
2D array representation of the board to see if the spot is null and where the spot is so that the appropiate method call
is used. for D5B I have a lambda expression that allows the user to enter a name in the TextField, press enter, and then
visibly see their name change on the label on the screen so playerOne can enter "Matt" in their TextField and press enter
and the label on the screen will change to Matt.

Requirement D6:

Line 253 from GameBoard class:
public class Game

Explanation for D6:
Here I created an inner class called Game nested inside of the GameBoard class to seperate the game logic from the actual
GUI components that the users see and interact with. I did this for better organization and readability as well as to
more easily call the methods from this class and use the private instance variables from the GameBoard class wihtout
hvaing to make them public or protected.

Requirement D7:

Composition: GameBoard and Game (GameBoard owns Game)

Explanation:

GameBoard and Game have a composition relationship since it cannot live on its 
own outside it even if it was not an inner class the game logic depends entirely on the
game itself to exist. If the GameBoard class did not exist the Game class and its methods would not be provide
any necessary functionality

Aggregation: GameBoard and NewPlayer (GameBoard has a NewPlayer)

Explanation:



