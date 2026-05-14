import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Task4 {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                int month, int year)
            throws SQLException {

        // FIX: Wrap Connection, PreparedStatement, and ResultSet in a single
        //      try-with-resources block.  Java auto-calls .close() on each
        //      resource in *reverse declaration order* (rs → ps → conn) when
        //      the block exits — whether normally or via exception.
        //
        //      The original code returned before closing any of the three
        //      resources.  Under moderate load this caused the connection pool
        //      to run out of available connections after ~6 hours, hanging the
        //      application.  No query logic or mapRow() is changed.
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM report_entries " +
                             "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                             "AND YEAR(entry_date) = ?"
             )) {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            // FIX: ResultSet is declared inside the same try-with-resources
            //      so it is closed automatically after the while-loop, before
            //      ps and conn are closed (reverse declaration order).
            try (ResultSet rs = ps.executeQuery()) {
                List<ReportEntry> entries = new ArrayList<>();
                while (rs.next()) {
                    entries.add(mapRow(rs));
                }
                return entries;
            }
        }
    }

    // ---------------------------------------------------------------------------
    // Stubs so the file compiles stand-alone
    // ---------------------------------------------------------------------------
    static class ReportEntry {}

    private ReportEntry mapRow(ResultSet rs) throws SQLException {
        // existing logic — not modified
        return new ReportEntry();
    }
}
