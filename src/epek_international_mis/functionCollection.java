
package epek_international_mis;

import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JFrame;

/**
 *
 * @author DE LL
 */
public interface functionCollection {

    public abstract void populateJTable(javax.swing.JTable jt, JComboBox getSortCombo);

    public abstract void populateJTable(javax.swing.JTable jt);
    
    public abstract void checkDataBaseConnection(JFrame f);

}
