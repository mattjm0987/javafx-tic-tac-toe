import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.shape.Line;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.input.MouseEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;

public class GameBoard extends Application implements Playable
{
    private Pane root = new Pane();
    private Player playerOne = new NewPlayer("Player One", "X");
    private Player playerTwo = new NewPlayer("Player Two", "O");
    private Player currentPlayer = playerOne;
    private Game logic = new Game();
    protected int winAmount;
    private int drawAmount;
    private String[][] board = new String[3][3];
    private Label wins = new Label("Wins:" + winAmount);
    private Label draws = new Label("Draws:" + drawAmount);
    public void start(Stage stage)
    {
        Scene scene = new Scene(root,400,400);
        stage.setTitle("Tic-Tac-Toe");
        stage.setResizable(false);
        Playable game = this;
        
        Line vLine = new Line();
        vLine.setStartX(0);
        vLine.setStartY(100);
        vLine.setEndX(0);
        vLine.setEndY(400);
        vLine.setLayoutX(125);
        vLine.setLayoutY(0);
        vLine.setStrokeWidth(10.0);
        
        
        Line vLineTwo = new Line();
        vLineTwo.setStartX(0);
        vLineTwo.setStartY(100);
        vLineTwo.setEndX(0);
        vLineTwo.setEndY(400);
        vLineTwo.setStrokeWidth(10.0);
        vLineTwo.setLayoutX(275);
        vLineTwo.setLayoutY(0);
        
        Line hLine = new Line();
        hLine.setStartX(0);
        hLine.setStartY(200);
        hLine.setEndX(400);
        hLine.setEndY(200);
        hLine.setStrokeWidth(10.0);
        
        Line hLineTwo = new Line();
        hLineTwo.setStartX(0);
        hLineTwo.setStartY(200);
        hLineTwo.setEndX(400);
        hLineTwo.setEndY(200);
        hLineTwo.setStrokeWidth(10.0);
        hLineTwo.setLayoutX(0);
        hLineTwo.setLayoutY(100);
        
        Rectangle topCenter = new Rectangle(125,100,150,100);
        topCenter.setFill(Color.TRANSPARENT);
        
        Rectangle topLeft = new Rectangle(0,100,125,100);
        topLeft.setFill(Color.TRANSPARENT);
        
        Rectangle topRight = new Rectangle(275,100,125,100);
        topRight.setFill(Color.TRANSPARENT);
        
        Rectangle center = new Rectangle(125,200,150,100);
        center.setFill(Color.TRANSPARENT);
        
        Rectangle leftCenter = new Rectangle(0,200,125,100);
        leftCenter.setFill(Color.TRANSPARENT);
        
        Rectangle rightCenter = new Rectangle(275,200,125,100);
        rightCenter.setFill(Color.TRANSPARENT);
        
        Rectangle bottomCenter = new Rectangle(125,300,150,100);
        bottomCenter.setFill(Color.TRANSPARENT);
        
        Rectangle bottomLeft = new Rectangle(0,300,125,100);
        bottomLeft.setFill(Color.TRANSPARENT);
        
        Rectangle bottomRight = new Rectangle(275,300,125,100);
        bottomRight.setFill(Color.TRANSPARENT);
        
        Label labelOne = new Label("Player One (X)");
        Label labelTwo = new Label("Player Two (O)");
        labelOne.setLayoutX(25);
        labelOne.setLayoutY(0);
        labelTwo.setLayoutX(300);
        labelTwo.setLayoutY(0);
        TextField fieldOne = new TextField();
        TextField fieldTwo = new TextField();
        fieldOne.setLayoutX(0);
        fieldOne.setLayoutY(50);
        fieldTwo.setLayoutX(250);
        fieldTwo.setLayoutY(50);
        
        fieldOne.setOnAction(event -> {
            labelOne.setText(fieldOne.getText());
        });
        
        fieldTwo.setOnAction(event -> {
            labelTwo.setText(fieldTwo.getText());
        });
        
        wins.setLayoutX(175);
        wins.setLayoutY(0);
        draws.setLayoutX(175);
        draws.setLayoutY(40);
        
        
        
        game.selectSpot(topCenter,root,0,1);
 
        game.selectSpot(topLeft,root,0,0);

        game.selectSpot(topRight,root,0,2);
 
        game.selectSpot(center,root,1,1);

        game.selectSpot(leftCenter,root,1,0);

        game.selectSpot(rightCenter,root,1,2);

        game.selectSpot(bottomCenter,root,2,1);

        game.selectSpot(bottomLeft,root,2,0);
 
        game.selectSpot(bottomRight,root,2,2);
        
        Button roll = new Button("Roll Dice");
        Label rollResult = new Label(currentPlayer.toString());
        roll.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                if(currentPlayer == playerOne)
                {
                    double one = Math.random()*100;
                    rollResult.setText(currentPlayer.toString() + " " + Math.round(one));
                    currentPlayer = playerTwo;
                }
                else
                {
                    double two = Math.random()*100;
                    rollResult.setText(currentPlayer.toString() + " " +  Math.round(two));
                    currentPlayer = playerOne;
                }
            }
        });
        
        rollResult.setLayoutX(0);
        rollResult.setLayoutY(75);
        roll.setLayoutX(25);
        roll.setLayoutY(20);
        
        
        root.getChildren().addAll(vLine,vLineTwo,hLine,hLineTwo,topCenter,topLeft,topRight,center,leftCenter,rightCenter,
        bottomCenter,bottomLeft,bottomRight,labelOne,labelTwo,fieldOne,fieldTwo,wins,draws,roll,rollResult);
        stage.setScene(scene);
        stage.show();
    }
    @Override
    public void selectSpot(Rectangle rect, Pane root,int row, int col)
    {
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
    }
    
    public void nextTurn()
    {
        if(currentPlayer == playerOne)
        {
            currentPlayer = playerTwo;
        }
        else
        {
            currentPlayer = playerOne;
        }
    }
    
    public class Game
    {
        public boolean checkDraw()
        {
            for(String[] symbols : board)
            {
                for(String position : symbols)
                {
                    if(position == null)
                    {
                        return false;
                    }
                }
            }
            return !checkWinner();
        }
        
        public void recordMove(int row, int col) throws IllegalStateException
        {
            if(board[row][col] != null)
            {
                throw new IllegalStateException("Square Occupied");
            }
            board[row][col] = currentPlayer.getSymbol();
        }
        
        public boolean checkWinner()
        {
            String symbol = currentPlayer.getSymbol();
            if(symbol.equals(board[0][0])&&
            symbol.equals(board[0][1])&&
            symbol.equals(board[0][2]))
            {
                return true;
            }
            else if(symbol.equals(board[0][0])&&
            symbol.equals(board[1][0])&&
            symbol.equals(board[2][0]))
            {
                return true;
            }
            else if(symbol.equals(board[0][1])&&
            symbol.equals(board[1][1])&&
            symbol.equals(board[2][1]))
            {
                return true;
            }
            else if(symbol.equals(board[0][0])&&
            symbol.equals(board[1][1])&&
            symbol.equals(board[2][2]))
            {
                return true;
            }
            else if(symbol.equals(board[0][2])&&
            symbol.equals(board[1][2])&&
            symbol.equals(board[2][2]))
            {
                return true;
            }
            else if(symbol.equals(board[0][2])&&
            symbol.equals(board[1][1])&&
            symbol.equals(board[2][0]))
            {
                return true;
            }
            else if(symbol.equals(board[1][0])&&
            symbol.equals(board[1][1])&&
            symbol.equals(board[1][2]))
            {
                return true;
            }
            else if(symbol.equals(board[2][0])&&
            symbol.equals(board[2][1])&&
            symbol.equals(board[2][2]))
            {
                return true;
            }
            return false;
        }
    }
}