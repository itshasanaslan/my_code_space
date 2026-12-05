import java.util.Scanner;

/**
 * ============================================================================
 * LAB: CAMPUS LAB ACCESS VALIDATOR
 * File: AccessValidator.java
 * Status: Student Starter Skeleton (No Solution)
 * ============================================================================
 *
 * 1. LAB OVERVIEW:
 * In this lab, you will build a security and academic-tier validation program
 * for a campus computer lab. You will implement two static helper methods
 * using boolean logic, short-circuit evaluation, and multiway selection, then
 * test them interactively in main using Scanner.
 *
 * 2. STRUCTURAL CONSTRAINTS:
 * - Do NOT use loops (no while, for, or do-while).
 * - Use short-circuit evaluation (&&) in isValidBadge to prevent runtime
 *   exceptions (NullPointerException and StringIndexOutOfBoundsException).
 * - Use .equals()—never ==—to compare String contents.
 *
 * 3. METHOD SPECIFICATIONS:
 * A. public static boolean isValidBadge(String badge)
 *    Returns true ONLY if all three conditions are met:
 *    1) badge is NOT null.
 *    2) badge has a length of at least 6 characters.
 *    3) badge begins with "CS-" (use substring and .equals()).
 *    Otherwise, returns false.
 *
 * B. public static String determineTier(int credits, boolean isHonors)
 *    Uses an if / else if / else chain to return:
 *    - "Senior"        if credits >= 90
 *    - "Junior Honors" if credits >= 60 and isHonors is true
 *    - "Junior"        if credits >= 60 (and not honors)
 *    - "Underclassman" for all other valid credit counts (credits >= 0)
 *    - "Invalid"       if credits < 0
 *
 * C. public static void main(String[] args)
 *    - Prompt for and read badge ID (String), completed credits (int), and
 *      honors status (boolean via nextBoolean()).
 *    - Call isValidBadge and determineTier.
 *    - If the badge is valid, print:
 *        Access Granted - Tier: <tier>
 *    - Otherwise, print:
 *        Access Denied: Invalid Badge
 *
 * 4. TARGET SAMPLE RUN:
 * ========================================
 * Enter badge ID: CS-4092
 * Enter completed credits: 72
 * Are you an honors student (true/false)? true
 * Access Granted - Tier: Junior Honors
 * ========================================
 *
 * Enter badge ID: AB-12
 * Enter completed credits: 95
 * Are you an honors student (true/false)? false
 * Access Denied: Invalid Badge
 * ============================================================================
 */
public class AccessValidator {

    /**
     * Validates whether a badge ID is non-null, at least 6 characters long,
     * and starts with the prefix "CS-".
     *
     * @param badge the badge ID string to check
     * @return true if the badge meets all requirements; false otherwise
     */
    public static boolean isValidBadge(String badge) {
        // TODO: Implement short-circuit validation check


        return false; // Replace with your implementation
    }

    /**
     * Determines a student's access tier based on completed credits and
     * honors status.
     *
     * @param credits  number of completed credits
     * @param isHonors true if the student is in the honors program
     * @return the tier name ("Senior", "Junior Honors", "Junior",
     *         "Underclassman", or "Invalid")
     */
    public static String determineTier(int credits, boolean isHonors) {
        // TODO: Implement multiway if / else if / else selection


        return ""; // Replace with your implementation
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ====================================================================
        // STEP 1: INPUT PHASE
        // Prompt for and read:
        // - Badge ID (String via nextLine())
        // - Completed credits (int via nextInt())
        // - Honors status (boolean via nextBoolean())
        // ====================================================================

        // TODO: Prompt and read user inputs


        // ====================================================================
        // STEP 2: VALIDATION & OUTPUT PHASE
        // Call isValidBadge and determineTier, then print the access result.
        // ====================================================================

        // TODO: Check badge validity and display the appropriate message

        

        input.close();
    }
}