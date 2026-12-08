import java.beans.PropertyVetoException;

public class BeanDemo {
    public static void main(String[] args) {
        StudentBean s = new StudentBean();

        s.addPropertyChangeListener(e ->
            System.out.println("[Bound] " + e.getPropertyName() + " changed: "
                + e.getOldValue() + " -> " + e.getNewValue()));

        s.addVetoableChangeListener(e -> {
            int v = (Integer) e.getNewValue();
            if (v < 0 || v > 100) {
                throw new PropertyVetoException("Marks must be between 0 and 100 (got " + v + ")", e);
            }
        });

        s.setName("Student A");
        s.setName("Student B");

        int[] tries = {78, 120, -5, 91};
        for (int m : tries) {
            try {
                s.setMarks(m);
            } catch (PropertyVetoException ex) {
                System.out.println("[Vetoed] " + ex.getMessage());
            }
        }
        System.out.println("\nFinal bean state -> name: " + s.getName() + ", marks: " + s.getMarks());
    }
}
