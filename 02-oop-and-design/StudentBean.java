import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;

public class StudentBean implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name = "";
    private int marks = 0;
    private final PropertyChangeSupport bound = new PropertyChangeSupport(this);
    private final VetoableChangeSupport constrained = new VetoableChangeSupport(this);

    public StudentBean() { }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        String old = name;
        name = newName;
        bound.firePropertyChange("name", old, newName);
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int newMarks) throws PropertyVetoException {
        int old = marks;
        constrained.fireVetoableChange("marks", old, newMarks);
        marks = newMarks;
        bound.firePropertyChange("marks", old, newMarks);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) {
        bound.addPropertyChangeListener(l);
    }

    public void addVetoableChangeListener(VetoableChangeListener l) {
        constrained.addVetoableChangeListener(l);
    }
}
