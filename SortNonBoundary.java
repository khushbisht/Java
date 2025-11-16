import java.util.*; 

class SortNonBoundary{ 
    int mat[][], n, temp[]; 

    void input(){ 

        Scanner s = new Scanner(System.in); 

        System.out.print("Enter size of the square matrix : "); 

        n = s.nextInt(); 

        int c =0; //counter to count number of non-boundary elements 

        mat = new int[n][n];  //allocating space to 2D matrix 

        System.out.print("Enter elements : ");  
        for(int i=0; i<n; i++)  //for rows 
            for(int j=0; j<n; j++){ //for columns in that row 
                mat[i][j] = s.nextInt();          //taking input in 2D array 
                if(i!=0 && j!=0 && i!= n-1 && j!=n-1)  //checking for non-boundary elements 
                    c++;  //incrementing counter when it is non-boundary 
            } 
        temp = new int[c];   //allocating space to 1D array for exact number of non-boundary elements 
    } 

    void display(){ 

        System.out.print("Original Matrix is------------------\n ");  

        for(int i=0; i<n; i++){ //for rows 

            for(int j=0; j<n; j++) //for columns in that row 

                System.out.print(mat[i][j]+"\t");  //displaying elements with tab space 

            System.out.println();  //moving to new line after displaying each row 

        } 

        sort(); //calling sort method to sort 1D array 'temp' 

        shiftFrom1D(); //calling method to shift/ put 1D array elements in non-boundary positions of 2D matrix 

        System.out.print("Sorted Matrix is------------------\n ");  
        for(int i=0; i<n; i++){ 
            for(int j=0; j<n; j++) 
                System.out.print(mat[i][j]+"\t"); 
            System.out.println(); 
        } 
    } 

    void sort(){  //sorting 1D array in ascending order using bubble sort 

        int m = temp.length; 

        for(int i=0; i<m-1; i++){ 

            for(int j=0; j<m-i-1; j++){ 

                if(temp[j] > temp[j+1]){ 

                    int t = temp[j]; 

                    temp[j] = temp[j+1]; 

                    temp[j+1] = t; 

                } 

            } 

        } 

    } 

    void shiftTo1D(){  // method to shift put non-boundary elements of 2D matrix in 1D array 
        int x=0;  //index for 1D array 
        for(int i=0; i<n; i++) 
            for(int j=0; j<n; j++) 
                if (i!=0 && j!=0 && i!= n-1 && j!=n-1) //checking for non-boundary elements 
                    temp[x++] = mat[i][j];  // putting non-boundary elements in 1D array 'temp' 

    } 

    void shiftFrom1D(){  // method to shift/ put 1D array elements in non-boundary positions of 2D matrix 
        int x=0;  //index for 1D array 
        for(int i=0; i<n; i++) 
            for(int j=0; j<n; j++) 
                if(i!=0 && j!=0 && i!= n-1 && j!=n-1) //checking for non-boundary elements 
                    mat[i][j] = temp[x++];  //putting sorted 1D array elements in non-boundary positions of 2D matrix 
    } 

    public static void main1(String a[]){ 

        SortNonBoundary o = new SortNonBoundary(); 

        o.input(); 

        o.shiftTo1D(); 

        o.display(); 

    } 

} 