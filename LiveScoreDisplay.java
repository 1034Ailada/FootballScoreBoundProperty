import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class LiveScoreDisplay implements PropertyChangeListener {
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if ("scoreLine".equals(evt.getPropertyName())) {
            System.out.println("live result: " + evt.getNewValue() + " <- display");
        }
    }
}