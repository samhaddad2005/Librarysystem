package jjj;

import java.util.Scanner;

public class Searchforbook extends Librarysystem implements interfaceforlibrary {

    // Methods to search loop
    public int searchISBN(int ISBN) {
        for (int i = 0; i < getISBN().length; i++) {
            if (getISBN()[i] == ISBN) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int searchYears(int Years) {
        for (int i = 0; i < getYears().length; i++) {
            if (getYears()[i] == Years) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String searchbookname(String Title) {
        for (int i = 0; i < getBookname().length; i++) {
            if (getBookname()[i].equalsIgnoreCase(Title)) {
                return Title;
            }
        }
        return null;
    }

    @Override
    public String searchauthor(String Author) {
        for (int i = 0; i < getAuthor().length; i++) {
            if (getAuthor()[i].equalsIgnoreCase(Author)) {
                return Author;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Searchforbook obj = new Searchforbook();

        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println(
                " Pick a number"
                + " \n1. ISBN"
                + " \n2. Year"
                + " \n3. Bookname"
                + " \n4. Author"
                + " \n5. Exit"
            );

            int option = sc.nextInt();

            if (option == 5) {
                System.out.println("Goodbye");
                break;
            }

            switch (option) {
                case (1): {
                    System.out.print("Enter ISBN number ");
                    int userISBN = sc.nextInt();
                    int idx = obj.searchISBN(userISBN);
                    if (idx > -1) {
                        System.out.println("Found " + userISBN);
                    } else {
                        System.out.println("Not found ");
                    }
                    break;
                }

                case (2): {
                    System.out.println("Enter Year of publishing ");
                    int userYear = sc.nextInt();
                    int idx = obj.searchYears(userYear);
                    if (idx > -1) {
                        System.out.println("Found " + userYear);
                    } else {
                        System.out.println("Not found ");
                    }
                    break;
                }

                case (3): {
                    sc.nextLine();
                    System.out.println("Enter the name of the book ");
                    String userbookname = sc.nextLine();
                    String index = obj.searchbookname(userbookname);
                    if (index != null) {
                        System.out.println("Found " + userbookname);
                    } else {
                        System.out.println("Not found ");
                    }
                    break;
                }

                case (4): {
                    sc.nextLine();
                    System.out.println("Enter the name of the author ");
                    String userAuthor = sc.nextLine();
                    String index = obj.searchauthor(userAuthor);
                    if (index != null) {
                        System.out.println("Found " + userAuthor);
                    } else {
                        System.out.println("Not found ");
                    }
                    break;
                }

                default: {
                    System.out.println("Invalid choice. Please enter 1-5.");
                    break;
                }
            } // closes switch
        } // closes loop
    } // closes main
} // closes the class

	

