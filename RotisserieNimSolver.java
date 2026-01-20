/*
* Rotisserie Nim Solver made by Joshua Veal
*/

import java.util.*;

public class RotisserieNimSolver {
    public static void main(String[] args) throws Exception {

    }
    // This is the method to call for personal testing.
    public static int[] getWinningMove(int[] board) {

        return isLosing(board);

    }
    // Returns whether or not the array is composed of exclusively ones
    public static boolean allOnes(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 1) {
                return false;
            }
        }
        return true;
    }
    // returns whether or not everything in the array EXCEPT the first indedx is a one
    public static boolean allOnesButi1(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != 1) {
                return false;
            }
        }
        return true;
    }
    // The main function doing the solving.
    public static int[] isLosing(int[] arr) {
    // initialize the array if there is no winning move from the given position.
        int[] jim = { -1 };
        if (arr.length == 0) {
            return jim;
        }
        if (arr.length == 1) {
            return new int[] {};
        }
    // Check for a specific case of all ones and if the length of the array is even or odd.
        if (arr.length > 1) {
            if (allOnes(arr) == true) {
                if (arr.length % 2 == 0) {
                    return jim;
                } else {
                    // if the array length was odd, remove the first one.
                    int[] jonathon = new int[arr.length - 1];
                    for (int i = 1; i < arr.length; i++) {
                        jonathon[i - 1] = arr[i];
                    }
                    return jonathon;
                }
            }
            // Create each of the 3 potential winning moves, dropping the first index entirely, 
            // subtracting one, or setting it to one.
            if (arr[0] > 1) {
                int[] dropi1 = new int[arr.length - 1];
                for (int i = 1; i < arr.length; i++) {
                    dropi1[i - 1] = arr[i];
                }
                int[] reduceTo1 = new int[arr.length];
                for (int i = 1; i < arr.length; i++) {
                    reduceTo1[i - 1] = arr[i];
                }
                reduceTo1[reduceTo1.length - 1] = 1;

                int[] remove1 = new int[arr.length];
                for (int i = 1; i < arr.length; i++) {
                    remove1[i - 1] = arr[i];
                }
                remove1[remove1.length - 1] = arr[0] - 1;

                // Add each move to an array list.
                ArrayList<int[]> children = new ArrayList<>();
                children.add(dropi1);
                children.add(reduceTo1);
                children.add(remove1);

                // Recursively check every one of the 3 potential winning moves to find a winning branch.
                // If there is a branch with the user having a winning move every turn, return the child this branch comes from.
                for (int[] child : children) {
                    int[] childArr = isLosing(child);
                    if (childArr.length == 1 && childArr[0] == -1) {
                        return child;
                    }
                }
            }
        }
        // If there is no winning branch, return the losing position array {-1}.
        return jim;
    }

    /**
     * Returns the authors' names.
     * 
     * @return The names of the authors of this file.
     */
    public static String getAuthors() {
        return "Joshua Veal";
    }
}
