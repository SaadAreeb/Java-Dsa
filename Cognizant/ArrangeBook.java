package Cognizant;

//You need to arrange books in a library with the help of students. Each student has a
//collection of books. Bookshelves can hold a maximum of K books and must be fully
//filled. If a student has more books than shelf capacity, the excess books carry over to
//the next student's shelf. If they have fewer books, those books also carry over to the
//next student's shelf. Your task is to calculate and return the total number of fully
//decked bookshelves.
//If the last student has any extra books, those books are discarded.
//If the last student has fewer books than that of shelf capacity, then those books are
//to be discarded.
//Input Specification:
// input1: An integer representing the number of students
// input2: An integer K, representing the maximum number of books a shelf can
//hold.
// input3: An integer array representing the number of books each student has.
//Output Specification:
//Return an integer value representing the total number of bookshelves that are
//completely decked by the books.
//Example:
//input1: 4 input2: 4 input3: [5, 7, 8, 10] Output: 7
//
//genrate test case for this

public class ArrangeBook {
    public static void main(String[] args) {


        int student = 4;
        int ShelfCap = 4;
        int[] books = {5, 7, 8, 10};
        System.out.println(count(student,ShelfCap,books));

        }
        static int count(int student,int ShelfCap,int[]books){

                int count = 0;
                int sum=0;

                for(int i=0;i<books.length;i++){
                    sum+=books[i];
                }
                while(sum>=ShelfCap){
                    sum=sum-ShelfCap;
                    count++;
                }
              return count;
            }

}
