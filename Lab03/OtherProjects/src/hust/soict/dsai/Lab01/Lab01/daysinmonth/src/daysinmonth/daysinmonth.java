package daysinmonth;

import java.util.Scanner;

public class daysinmonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Month: ");
                String monthinput = sc.next();

                System.out.print("Year: ");
                int year = sc.nextInt();

                if (year < 0) {
                    System.out.println("Enter year again");
                    continue;
                }

                int month = monthtonumber(monthinput);

                if (month == -1) {
                    System.out.println("Enter month again");
                    continue;
                }

                int days = getDaysInMonth(month, year);
                System.out.println("Number of days in " + monthinput + " " + year + " is: " + days);
                break;

            } catch (Exception e) {
                System.out.println("Enter again");
                sc.nextLine();
            }
        }

        sc.close();
    }

    private static int monthtonumber(String input) {
        input = input.toLowerCase();

        switch (input) {
            case "1": case "january": case "jan": case "jan.": return 1;
            case "2": case "february": case "feb": case "feb.": return 2;
            case "3": case "march": case "mar": case "mar.": return 3;
            case "4": case "april": case "apr": case "apr.": return 4;
            case "5": case "may": return 5;
            case "6": case "june": case "jun": return 6;
            case "7": case "july": case "jul": return 7;
            case "8": case "august": case "aug": case "aug.": return 8;
            case "9": case "september": case "sep": case "sep.": return 9;
            case "10": case "october": case "oct": case "oct.": return 10;
            case "11": case "november": case "nov": case "nov.": return 11;
            case "12": case "december": case "dec": case "dec.": return 12;
            default: return -1;
        }
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                if (checkleap(year)) return 29;
                else return 28;
            default:
                return -1;
        }
    }

    private static boolean checkleap(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }
}