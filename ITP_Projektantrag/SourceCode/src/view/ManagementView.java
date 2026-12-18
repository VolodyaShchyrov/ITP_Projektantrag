package view;

import model.Word;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

/**
 * Management view ("Verwaltung") for switching the active subject catalog,
 * inspecting loaded words, and adding temporary in-memory terms (no database required).
 */
public class ManagementView extends JPanel {
    private final JComboBox<String> categoryCombo;
    private final DefaultTableModel tableModel;
    private final JTextField termField;
    private final JTextField definitionField;
    private final UiTheme.RoundedButton addWordButton;
    private final UiTheme.RoundedButton backButton;
    private final JLabel statusLabel;

    public ManagementView() {
        setLayout(new BorderLayout(0, 12));
        setBackground(UiTheme.SURFACE_BG);
        setBorder(BorderFactory.createEmptyBorder(16, 28, 16, 28));

        JPanel topBar = new JPanel(new BorderLayout(12, 0));
        topBar.setOpaque(false);

        JLabel title = new JLabel("Katalog-Verwaltung");
        title.setFont(UiTheme.TITLE_FONT);
        title.setForeground(UiTheme.TEXT_DARK);

        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        selectorPanel.setOpaque(false);
        JLabel catLabel = new JLabel("Fachgebiet:");
        catLabel.setFont(UiTheme.BOLD_BODY_FONT);
        categoryCombo = new JComboBox<>();
        categoryCombo.setFont(UiTheme.BODY_FONT);
        selectorPanel.add(catLabel);
        selectorPanel.add(categoryCombo);

        topBar.add(title, BorderLayout.WEST);
        topBar.add(selectorPanel, BorderLayout.EAST);

        tableModel = new DefaultTableModel(new Object[]{"Begriff", "Definition / Übersetzung"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable wordTable = new JTable(tableModel);
        wordTable.setFont(UiTheme.BODY_FONT);
        wordTable.setRowHeight(24);
        wordTable.getTableHeader().setFont(UiTheme.BOLD_BODY_FONT);
        JScrollPane scrollPane = new JScrollPane(wordTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(UiTheme.CARD_BORDER));

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));
        bottomPanel.setOpaque(false);

        JPanel addForm = new JPanel(new GridLayout(1, 3, 10, 0));
        addForm.setOpaque(false);
        termField = new JTextField();
        termField.setToolTipText("Neuer Begriff");
        definitionField = new JTextField();
        definitionField.setToolTipText("Definition oder Übersetzung");
        addWordButton = new UiTheme.RoundedButton("Begriff hinzufügen", UiTheme.ACTION_BLUE, Color.WHITE);
        addWordButton.setArc(12);

        addForm.add(labeledField("Neuer Begriff:", termField));
        addForm.add(labeledField("Definition / Übersetzung:", definitionField));

        JPanel addBtnWrap = new JPanel(new BorderLayout());
        addBtnWrap.setOpaque(false);
        addBtnWrap.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));
        addBtnWrap.add(addWordButton, BorderLayout.CENTER);
        addForm.add(addBtnWrap);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        statusLabel = new JLabel("Bereit (In-Memory-Katalog aktiv).");
        statusLabel.setFont(UiTheme.BODY_FONT);
        statusLabel.setForeground(UiTheme.TEXT_MUTED);

        backButton = new UiTheme.RoundedButton("Zurück zum Hauptmenü", new Color(0xF1, 0xF5, 0xF9), UiTheme.TEXT_DARK);
        backButton.setArc(12);
        backButton.setBorderColor(UiTheme.CARD_BORDER);

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(backButton, BorderLayout.EAST);

        bottomPanel.add(addForm, BorderLayout.NORTH);
        bottomPanel.add(footer, BorderLayout.SOUTH);

        add(topBar, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel labeledField(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setOpaque(false);
        JLabel lbl = new JLabel(label);
        lbl.setFont(UiTheme.SMALL_FONT);
        lbl.setForeground(UiTheme.TEXT_MUTED);
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    public void setCategories(List<String> categories, String activeCategory) {
        categoryCombo.removeAllItems();
        for (String cat : categories) {
            categoryCombo.addItem(cat);
        }
        categoryCombo.setSelectedItem(activeCategory);
    }

    public void setWords(List<Word> words) {
        tableModel.setRowCount(0);
        for (Word w : words) {
            tableModel.addRow(new Object[]{w.getTerm(), w.getDefinition()});
        }
    }

    public void setStatus(String message, boolean error) {
        statusLabel.setForeground(error ? UiTheme.ERROR_RED : UiTheme.SUCCESS_GREEN);
        statusLabel.setText(message);
    }

    public void clearInputs() {
        termField.setText("");
        definitionField.setText("");
    }

    public JComboBox<String> getCategoryCombo() {
        return categoryCombo;
    }

    public String getTermInput() {
        return termField.getText();
    }

    public String getDefinitionInput() {
        return definitionField.getText();
    }

    public JButton getAddWordButton() {
        return addWordButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
