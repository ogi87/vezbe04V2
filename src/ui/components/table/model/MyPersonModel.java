/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.components.table.model;

import java.time.LocalDate;
import java.util.List;
import domain.City;
import domain.Gender;
import domain.Person;
import javax.swing.table.AbstractTableModel;

public class MyPersonModel extends AbstractTableModel {

    private final List<Person> persons;
    private String[] columnNames = {"firstname", "lastname", "birthday", "city", "gender", "married"};
    private Class[] columnClass = {String.class, String.class, LocalDate.class, City.class, Gender.class, Boolean.class};

    public MyPersonModel(List<Person> persons) {
        this.persons = persons;
    }

    @Override
    public int getRowCount() {
        if (persons == null) {
            return 0;
        } else {
            return persons.size();
        }
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Person person = persons.get(rowIndex);

        System.out.println("[" + rowIndex + "," + columnIndex + "]");
        switch (columnIndex) {
            case 0:
                person.setFirstname(aValue.toString());
                break;
            case 1:
                person.setLastname(aValue.toString());
                break;
            case 3:
                person.setCity((City) aValue);
                break;
            case 5:
                person.setMarried(Boolean.valueOf(aValue.toString()));
                break;
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Person person = persons.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return person.getFirstname();
            case 1:
                return person.getLastname();
            case 2:
                return person.getBirthday();
            case 3:
                return person.getCity();
            case 4:
                return person.getGender();
            case 5:
                return person.isMarried();

            default:
                return "n/a";
        }

    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnClass[columnIndex];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        if (columnIndex == 0 || columnIndex == 1 || columnIndex == 3 || columnIndex == 5) {
            return true;
        }
        return false;
    }

}
