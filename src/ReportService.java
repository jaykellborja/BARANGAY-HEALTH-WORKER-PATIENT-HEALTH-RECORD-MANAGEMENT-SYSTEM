/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class ReportService {
     private static final Scanner sc = new Scanner(System.in);

    // Generic report menu: choose month/year and category (Adult / Child / All)
    public static void runReportMenu() {
        System.out.println("\n--- REPORT GENERATOR ---");
        String month = promptMonth();
        String year  = promptYear();

        System.out.println("Category: [1] Adult  [2] Child  [3] All");
        System.out.print("Choose category (1/2/3): ");
        String catChoice = sc.nextLine().trim();
        int cat = 3;
        try { cat = Integer.parseInt(catChoice); } catch (Exception e) { cat = 3; }

        boolean includeAdult = (cat == 1 || cat == 3);
        boolean includeChild = (cat == 2 || cat == 3);

        boolean printed = false;
        if (includeAdult) printed |= printAdultTableFor(month, year);
        if (includeChild) printed |= printChildTableFor(month, year);

        if (!printed) {
            System.out.println("\n No patient records matched the selected month/year/category.");
            return;
        }

        System.out.print("\nDo you want to export this report to CSV? [Y/N]: ");
        String ex = sc.nextLine().trim().toUpperCase();
        if (ex.equals("Y")) {
            String csvPath = exportCsv(month, year, includeAdult, includeChild);
            if (csvPath != null) System.out.println(" CSV exported to: " + csvPath);
            else System.out.println(" CSV export failed.");
        } else {
            System.out.println("Report finished (no CSV).");
        }
    }

    // Adult-only report (for worker option 7)
    public static void runAdultReport() {
        System.out.println("\n--- ADULT PATIENT REPORT ---");
        String month = promptMonth();
        String year  = promptYear();

        boolean printed = printAdultTableFor(month, year);
        if (!printed) {
            System.out.println("\n No adult records matched the selection.");
            return;
        }

        System.out.print("\nDo you want to export this adult report to CSV? [Y/N]: ");
        String ex = sc.nextLine().trim().toUpperCase();
        if (ex.equals("Y")) {
            String csv = exportCsv(month, year, true, false);
            if (csv != null) System.out.println(" CSV exported to: " + csv);
            else System.out.println(" CSV export failed.");
        } else {
            System.out.println("Adult report finished (no CSV).");
        }
    }

    // Child-only report (for worker option 8)
    public static void runChildReport() {
        System.out.println("\n--- CHILD PATIENT REPORT ---");
        String month = promptMonth();
        String year  = promptYear();

        boolean printed = printChildTableFor(month, year);
        if (!printed) {
            System.out.println("\n No child records matched the selection.");
            return;
        }

        System.out.print("\nDo you want to export this child report to CSV? [Y/N]: ");
        String ex = sc.nextLine().trim().toUpperCase();
        if (ex.equals("Y")) {
            String csv = exportCsv(month, year, false, true);
            if (csv != null) System.out.println("CSV exported to: " + csv);
            else System.out.println(" CSV export failed.");
        } else {
            System.out.println("Child report finished (no CSV).");
        }
    }

    // ---------------- Helpers: printing tables ----------------

    // Print adults filtered by month/year. Returns true if at least one printed.
    private static boolean printAdultTableFor(String month, String year) {
        boolean any = false;
        System.out.println("\n--- ADULT PATIENTS ---");
        System.out.printf("%-6s %-20s %-4s %-5s %-20s %-12s %-4s %-4s %-8s %-6s %-12s %-12s %-12s %-12s %-12s%n",
                "ID","Name","Age","Sex","Address","Contact","Ht","Wt","BP","Temp","Maintenance","Health","Diagnosis","Medicine","Date");
        System.out.println("----------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < DataStore.patientCount; i++) {
            Patient p = DataStore.patients[i];
            if (p instanceof AdultPatient) {
                AdultPatient a = (AdultPatient) p;
                String dv = safeTrim(a.getDateOfVisit());
                String[] my = extractMonthYear(dv);
                if (matchesMonthYear(month, year, my)) {
                    any = true;
                    System.out.printf("%-6d %-20s %-4d %-5s %-20s %-12s %-4s %-4s %-8s %-6s %-12s %-12s %-12s %-12s %-12s%n",
                            a.getId(),
                            truncate(a.getName(),20),
                            a.getAge(),
                            safe(a.getSex()),
                            truncate(a.getAddress(),20),
                            truncate(a.getContact(),12),
                            a.getHeightCm()==0? "-" : String.valueOf(a.getHeightCm()),
                            a.getWeightKg()==0? "-" : String.valueOf(a.getWeightKg()),
                            truncate(a.getBloodPressure(),8),
                            truncate(a.getTemperature(),6),
                            truncate(a.getMaintenanceMedicine(),12),
                            truncate(a.getHealthCondition(),12),
                            truncate(a.getDiagnosis(),12),
                            truncate(a.getPrescribedMedicine(),12),
                            truncate(dv,12)
                    );
                }
            }
        }
        if (!any) System.out.println("No adult records for selected period.");
        return any;
    }

    // Print children filtered by month/year. Returns true if at least one printed.
    private static boolean printChildTableFor(String month, String year) {
        boolean any = false;
        System.out.println("\n--- CHILD PATIENTS ---");
        System.out.printf("%-6s %-20s %-4s %-5s %-20s %-12s %-18s %-4s %-4s %-12s %-12s %-12s%n",
                "ID","Name","Age","Sex","Address","Contact","Guardian","Ht","Wt","Immunization","Health","Date");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < DataStore.patientCount; i++) {
            Patient p = DataStore.patients[i];
            if (p instanceof ChildPatient) {
                ChildPatient c = (ChildPatient) p;
                String dv = safeTrim(c.getDateOfVisit());
                String[] my = extractMonthYear(dv);
                if (matchesMonthYear(month, year, my)) {
                    any = true;
                    System.out.printf("%-6d %-20s %-4d %-5s %-20s %-12s %-18s %-4s %-4s %-12s %-12s %-12s%n",
                            c.getId(),
                            truncate(c.getName(),20),
                            c.getAge(),
                            safe(c.getSex()),
                            truncate(c.getAddress(),20),
                            truncate(c.getContact(),12),
                            truncate(c.getGuardianName(),18),
                            c.getHeightCm()==0? "-" : String.valueOf(c.getHeightCm()),
                            c.getWeightKg()==0? "-" : String.valueOf(c.getWeightKg()),
                            truncate(c.getImmunizationStatus(),12),
                            truncate(c.getHealthCondition(),12),
                            truncate(dv,12)
                    );
                }
            }
        }
        if (!any) System.out.println("No child records for selected period.");
        return any;
    }

    // ---------------- CSV export (combined adult/child rows) ----------------

    private static String exportCsv(String month, String year, boolean includeAdult, boolean includeChild) {
        try {
            File dir = new File("reports");
            if (!dir.exists()) dir.mkdirs();

            String filename = String.format("reports/report_%s_%s_%d.csv",
                    month.equals("00")?"allm":month,
                    year.equals("0000")?"ally":year,
                    System.currentTimeMillis());
            PrintWriter pw = new PrintWriter(new FileWriter(filename));

            // header
            pw.println("TYPE,ID,Name,Age,Sex,Address,Contact,Guardian,HeightCm,WeightKg,BP,Temp,Maintenance,Health,Diagnosis,Medicine,Immunization,Date,RecordedBy");

            // adults
            if (includeAdult) {
                for (int i = 0; i < DataStore.patientCount; i++) {
                    Patient p = DataStore.patients[i];
                    if (p instanceof AdultPatient) {
                        AdultPatient a = (AdultPatient) p;
                        String dv = safeTrim(a.getDateOfVisit());
                        String[] my = extractMonthYear(dv);
                        if (!matchesMonthYear(month, year, my)) continue;
                        pw.printf("Adult,%d,%s,%d,%s,%s,%s,,%s,%s,%s,%s,%s,%s,%s,,%s,%s%n",
                                a.getId(),
                                csvEsc(a.getName()),
                                a.getAge(),
                                csvEsc(a.getSex()),
                                csvEsc(a.getAddress()),
                                csvEsc(a.getContact()),
                                a.getHeightCm()==0?"":a.getHeightCm(),
                                a.getWeightKg()==0?"":a.getWeightKg(),
                                csvEsc(a.getBloodPressure()),
                                csvEsc(a.getTemperature()),
                                csvEsc(a.getMaintenanceMedicine()),
                                csvEsc(a.getHealthCondition()),
                                csvEsc(a.getDiagnosis()),
                                csvEsc(a.getPrescribedMedicine()),
                                csvEsc(dv),
                                csvEsc(a.getWorker())
                        );
                    }
                }
            }

            // children
            if (includeChild) {
                for (int i = 0; i < DataStore.patientCount; i++) {
                    Patient p = DataStore.patients[i];
                    if (p instanceof ChildPatient) {
                        ChildPatient c = (ChildPatient) p;
                        String dv = safeTrim(c.getDateOfVisit());
                        String[] my = extractMonthYear(dv);
                        if (!matchesMonthYear(month, year, my)) continue;
                        pw.printf("Child,%d,%s,%d,%s,%s,%s,%s,%s,%s,,,,%s,%s,%s,%s,%s%n",
                                c.getId(),
                                csvEsc(c.getName()),
                                c.getAge(),
                                csvEsc(c.getSex()),
                                csvEsc(c.getAddress()),
                                csvEsc(c.getContact()),
                                csvEsc(c.getGuardianName()),
                                c.getHeightCm()==0?"":c.getHeightCm(),
                                c.getWeightKg()==0?"":c.getWeightKg(),
                                csvEsc(c.getHealthCondition()),
                                csvEsc(c.getDiagnosis()),
                                csvEsc(c.getPrescribedMedicine()),
                                csvEsc(c.getImmunizationStatus()),
                                csvEsc(dv),
                                csvEsc(c.getWorker())
                        );
                    }
                }
            }

            pw.flush();
            pw.close();
            return filename;
        } catch (Exception ex) {
            System.out.println(" Error exporting CSV: " + ex.getMessage());
            return null;
        }
    }

    // ---------------- Utility helpers ----------------

    // Prompt for month (MM) - returns "00" for any
    private static String promptMonth() {
        System.out.print("Enter Month (MM) or 00 for any month: ");
        String month = sc.nextLine().trim();
        if (month.isEmpty()) month = "00";
        if (month.length() == 1) month = "0" + month;
        return month;
    }

    // Prompt for year (YYYY) - returns "0000" for any
    private static String promptYear() {
        System.out.print("Enter Year (YYYY) or 0000 for any year: ");
        String year = sc.nextLine().trim();
        if (year.isEmpty()) year = "0000";
        return year;
    }

    // Extract month/year from date string. Supports "YYYY-MM-DD" and "MM/DD/YYYY" and fallback to find first 4-digit year.
    // Returns array [month, year] where month is "MM" or "--" when unknown.
    private static String[] extractMonthYear(String date) {
        if (date == null || date.isBlank()) return null;
        date = date.trim();
        if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            String[] p = date.split("-");
            return new String[] { p[1], p[0] };
        }
        if (date.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
            String[] p = date.split("/");
            String mm = p[0].length()==1 ? "0"+p[0] : p[0];
            return new String[] { mm, p[2] };
        }
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d{4})").matcher(date);
        if (m.find()) return new String[] { "--", m.group(1) };
        return null;
    }

    // Matches requested month/year with extracted month/year. "00" month or "0000" year are wildcards.
    private static boolean matchesMonthYear(String reqMonth, String reqYear, String[] my) {
        if (my == null) return false;
        String m = my[0], y = my[1];
        boolean monthMatches = reqMonth.equals("00") || m.equals("--") || reqMonth.equals(m);
        boolean yearMatches  = reqYear.equals("0000") || reqYear.equals(y);
        return monthMatches && yearMatches;
    }

    private static String safe(String s) {
        return s == null || s.isBlank() ? "-" : s;
    }

    private static String truncate(String s, int max) {
        if (s == null) return "-";
        return s.length() <= max ? s : s.substring(0, max-1) + "…";
    }

    private static String safeTrim(String s) {
        if (s == null) return "";
        return s.trim();
    }

    private static String csvEsc(String s) {
        if (s == null) return "";
        String r = s.replace("\"", "\"\"");
        if (r.contains(",") || r.contains("\"") || r.contains("\n")) return "\"" + r + "\"";
        return r;
    }
}
