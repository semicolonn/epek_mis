/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package epek_international_mis;

import javax.swing.Icon;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author DE LL
 */
public class theModel extends AbstractTableModel{

    private String[] columns;
    private Object[][] rows;
    
    public theModel(Object[][] data, String[] columnName){
        this.columns=columnName;
        this.rows=data;
    }
    
    public Class getColumnClass(int column){
        if (column==4) {
            return Icon.class;
        }else{
            return getValueAt(0, column).getClass();
        }
    
    }
    
    @Override
    public int getRowCount() {
        return this.rows.length;
    }

    @Override
    public int getColumnCount() {
        return this.columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return this.rows[rowIndex][columnIndex];
    }
    
    public String getColumnName(int col)
    {
        return this.columns[col];
    }
}
