import javafx.scene.shape.Rectangle;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
@FunctionalInterface
public interface Playable
{
    void selectSpot(Rectangle rect, Pane root,int row, int col);
}