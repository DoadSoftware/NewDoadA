package com.cricket.containers;

import io.github.spannm.jackcess.Database;
import io.github.spannm.jackcess.DatabaseBuilder;
import io.github.spannm.jackcess.Row;
import io.github.spannm.jackcess.Table;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.util.*;
import java.util.regex.Pattern;

/**
 * Java version of FindAndPopulateMissingLandmarksInMultiLanguageDatabase.
 * Reads EnglishText2..EnglishText13 from an .xls file, skips texts found in
 * the lookup data (Teams, Players, Dictionary, Venues ...), skips texts already in
 * the missing-text table, and inserts the rest (no duplicates).
 */
public class MissingTextFinder {

    /** Table / column names. Your VB code used MissingTexts / EnglishText; the CricketTeams.mdb I was given has MissingText / EnglishSentence. */
    static final String MISSING_TABLE  = "MissingText";
    static final String MISSING_COLUMN = "EnglishSentence";

    private static final Pattern HAS_LETTER = Pattern.compile("[A-Za-z]");

    /** Trim, collapse spaces, ignore case (VB: UCase$ compare). */
    public static String norm(String s) {
        return s.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
    }

    /** Non-empty cell texts from EnglishText{first}..EnglishText{last}. */
    public static List<String> readExcelValues(File xls, int first, int last) throws Exception {
        List<String> values = new ArrayList<>();
        DataFormatter fmt = new DataFormatter();
        try (Workbook wb = WorkbookFactory.create(xls, null, true)) {
            Sheet sheet = wb.getSheetAt(0);
            Map<String, Integer> colIndex = new HashMap<>();
            for (Cell c : sheet.getRow(0)) colIndex.put(fmt.formatCellValue(c).trim(), c.getColumnIndex());

            List<Integer> cols = new ArrayList<>();
            for (int n = first; n <= last; n++) {
                Integer idx = colIndex.get("EnglishText" + n);
                if (idx == null) throw new IllegalStateException("Column EnglishText" + n + " not found");
                cols.add(idx);
            }
            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                org.apache.poi.ss.usermodel.Row row = sheet.getRow(r);
                if (row == null) continue;
                for (int c : cols) {
                    Cell cell = row.getCell(c);
                    if (cell == null) continue;
                    String v = fmt.formatCellValue(cell).trim();   // Trim$
                    if (!v.isEmpty()) values.add(v);
                }
            }
        }
        return values;
    }

    /**
     * @param xls     Excel file (any name)
     * @param known   normalised (see norm) texts that already exist in Teams/Players/Dictionary/Venues...
     * @param mdb     database containing the missing-text table
     * @param maxData like KMaxData: stop after this many new records (0 or less = no limit)
     * @return the texts that were added
     */
    public static List<String> findAndPopulateMissingText(File xls, Set<String> known, File mdb) throws Exception {
        List<String> toAdd = new ArrayList<>();
        try (Database db = DatabaseBuilder.open(mdb)) {
            db.setAllowAutoNumberInsert(true);          // lets us write the ID ourselves, even if the column is AutoNumber

            Table missing = db.getTable(MISSING_TABLE);
            if (missing == null) throw new IllegalStateException("Table not found: " + MISSING_TABLE);

            // existing texts + highest existing ID
            Set<String> seen = new HashSet<>();
            int maxId = 0;
            for (Row row : missing) {
                Object v = row.get(MISSING_COLUMN);
                if (v != null) seen.add(norm(v.toString()));

                Object id = row.get("MissingTextId");
                if (id instanceof Number) maxId = Math.max(maxId, ((Number) id).intValue());
            }

            for (String text : readExcelValues(xls, 2, 13)) {
                if (!HAS_LETTER.matcher(text).find()) continue;     // add only if alphabets exist
                String key = norm(text);
                if (known.contains(key)) continue;                  // exists in Teams/Players/Dictionary/Venues
                if (!seen.add(key)) continue;                       // already in MissingText or already collected
                toAdd.add(text);
            }

            int nextId = maxId + 1;
            for (String t : toAdd) {
                Map<String, Object> rec = new LinkedHashMap<>();
                rec.put("MissingTextId", nextId++);                 // 1, 2, 3 ... continues after the last ID
                rec.put(MISSING_COLUMN, t);
                missing.addRowFromMap(rec);
            }
        }
        return toAdd;
    }
}
