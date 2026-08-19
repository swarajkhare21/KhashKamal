class LinearSearch{
   public static int findMin(int[] input){
        int n = input.length;
        int min = Integer.MAX_VALUE;
        for(int res : input){
            min = Math.min(min, res);
        }
        return min;
    }


    public static boolean searchRange(int[] input , int s , int e, int target){
        while(s < e ){
            if(input[s] == target){
                return true;
            }
            s++;
        }
        return false;
    }
    public static boolean searchString(String input , char target){
        for(char ch : input.toCharArray()){
            if(ch == target){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(searchString("Swaraj", 'c'));
        int[] input = {2,1,5,3,6,7,0,6,-5};
        System.out.println(searchRange( input , 2, 5, 3));
        System.out.println(findMin( input));
    }
}