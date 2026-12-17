import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class FlightRegister {
    public static void main(String[] args) {
        JFrame window = new JFrame("Регистър на полети");
        window.setSize(600, 400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTable table = new JTable(loadFlights());
        table.setAutoCreateColumnsFromModel(false);
        table.removeColumn(table.getColumnModel().getColumn(5));    
        window.add(new JScrollPane(table));
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Меню");

        JMenuItem showItem = new JMenuItem("Покажи полетите");
        showItem.addActionListener(event -> table.setModel(loadFlights()));

        JMenuItem aboutItem = new JMenuItem("За проекта");
        aboutItem.addActionListener(event -> {
            JOptionPane.showMessageDialog(window,
                    "Тема: Регистър на полети\n"
                    + "Имена: Кристиана Димитрова Петрова\n"
                    + "Факултетен номер: 24180015\n"
                    + "Група: 1970");
        });

        JMenuItem addItem = new JMenuItem("Добави полет");
        addItem.addActionListener(event -> {
            JTextField numberField = new JTextField();
            JTextField destinationField = new JTextField();
            JTextField departureField = new JTextField("06.12.2026 10:00");
            JComboBox<String> gateBox = new JComboBox<>(
                    new String[]{"B1", "B2", "B3", "B4", "B5", "B6", "B7", "B8"});
            JComboBox<String> statusBox = new JComboBox<>(
                    new String[]{"По разписание", "Закъснява", "Отменен", "Излетял"});

            JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
            form.add(new JLabel("Номер на полет"));
            form.add(numberField);
            form.add(new JLabel("Дестинация"));
            form.add(destinationField);
            form.add(new JLabel("Излитане (дд.мм.гггг чч:мм)"));
            form.add(departureField);
            form.add(new JLabel("Гейт"));
            form.add(gateBox);
            form.add(new JLabel("Статус"));
            form.add(statusBox);

            int answer = JOptionPane.showConfirmDialog(window, form, "Добави полет",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (answer != JOptionPane.OK_OPTION) {
                return;
            }

            String number = numberField.getText().trim();
            String destination = destinationField.getText().trim();

            if (number.isEmpty() || destination.isEmpty()) {
                JOptionPane.showMessageDialog(window, "Попълни номера и дестинацията.");
                return;
            }

            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);

            try {
                LocalDateTime departure = LocalDateTime.parse(departureField.getText().trim(), format);
                String gate = (String) gateBox.getSelectedItem();
                String status = (String) statusBox.getSelectedItem();

                FlightRepository.addFlight(number, destination, departure, gate, status);
                table.setModel(loadFlights());
            } catch (DateTimeParseException error) {
                JOptionPane.showMessageDialog(window, "Въведи дата и час като 06.12.2026 10:00.");
            } catch (SQLException error) {
                JOptionPane.showMessageDialog(window, "Грешка при запис: " + error.getMessage());
            }
        });
        JMenuItem deleteItem = new JMenuItem("Изтрий избрания полет");

        deleteItem.addActionListener(event -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(window, "Първо избери полет от таблицата.");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);
            int id = (Integer) table.getModel().getValueAt(modelRow, 5);
            String number = (String) table.getModel().getValueAt(modelRow, 0);

            int answer = JOptionPane.showConfirmDialog(window,
                    "Да изтрия ли полет " + number + "?",
                    "Изтриване на полет", JOptionPane.YES_NO_OPTION);

            if (answer != JOptionPane.YES_OPTION) {
                return;
            }

            try {
                if (!FlightRepository.deleteFlight(id)) {
                    JOptionPane.showMessageDialog(window, "Полетът вече липсва от базата.");
                }
                table.setModel(loadFlights());
            } catch (SQLException error) {
                JOptionPane.showMessageDialog(window, "Грешка при изтриване: " + error.getMessage());
            }
        });
        menu.add(showItem);
        menu.add(aboutItem);
        menu.add(addItem);
        menu.add(deleteItem);
        menuBar.add(menu);
        window.setJMenuBar(menuBar);
        window.setVisible(true);
    }
    private static DefaultTableModel loadFlights() {
    String[] columns = {"Полет", "Дестинация", "Излитане", "Гейт", "Статус", "ID"};
    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    String sql = "SELECT flight_number, destination, departure_at, gate, status, id "
        + "FROM dbo.flights ORDER BY departure_at";

    try (Connection connection = Database.connect();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet rows = statement.executeQuery()) {

        while (rows.next()) {
            model.addRow(new Object[]{
                rows.getString("flight_number"),
                rows.getString("destination"),
                rows.getString("departure_at"),
                rows.getString("gate"),
                rows.getString("status"),
                rows.getInt("id")
            });
        }
    } catch (SQLException error) {
        JOptionPane.showMessageDialog(null, error.getMessage());
    }

    return model;
    }
}