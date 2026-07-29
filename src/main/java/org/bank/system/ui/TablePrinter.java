package org.bank.system.ui;

import java.util.List;

public final class TablePrinter<T> {

    private final String title;
    private final String[] headers;
    private final int[] columnWidths;
    private final RowMapper<T> rowMapper;

    /// Interface to map object `<T>` to a String array of column values.
    @FunctionalInterface
    public interface RowMapper<T> {
        String[] map(T item, int index);
    }

    public TablePrinter(String title, String[] headers, int[] columnWidths, RowMapper<T> rowMapper) {
        this.title = title;
        this.headers = headers;
        this.columnWidths = columnWidths;
        this.rowMapper = rowMapper;
    }

    public void print(List<T> data) {
        int totalWidth = calculateTotalWidth();
        String formatString = buildFormatString();
        String lineSeparator = "-".repeat(totalWidth);

        // 1. Header
        printCenteredTitle(title, totalWidth);
        System.out.println(lineSeparator);

        // 2. Column Headers
        System.out.printf(formatString, (Object[]) headers);
        System.out.println(lineSeparator);

        // 3. Rows Content
        int index = 1;
        for (T item : data) {
            String[] rowValues = rowMapper.map(item, index++);
            System.out.printf(formatString, (Object[]) rowValues);
        }

        System.out.println(lineSeparator);
    }

    private void printCenteredTitle(String text, int totalWidth) {
        int padding = (totalWidth / 2) + (text.length() / 2);
        System.out.printf("%" + padding + "s%n", text);
    }

    private int calculateTotalWidth() {
        int width = 1; // "|"

        for (int w : columnWidths) {
            width += w + 3; // Spacing and column delimiters
        }

        return width;
    }

    private String buildFormatString() {
        StringBuilder sb = new StringBuilder();

        for (int width : columnWidths) {
            sb.append("| %-")
                    .append(width)
                    .append("s ");
        }

        sb.append("|%n");

        return sb.toString();
    }
}
