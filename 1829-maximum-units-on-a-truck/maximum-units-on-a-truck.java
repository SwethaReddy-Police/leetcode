class Solution {
    public int maximumUnits(int[][] box, int truck) {

        Arrays.sort(box, (a,b) -> (b[1] - a[1]));

        int sum = 0;
        int i = 0;

        while(truck > 0 && i < box.length)
        {
            if(box[i][0] <= truck)
            {
                sum = sum + box[i][0] * box[i][1];
                truck = truck - box[i][0];
            }
            else
            {
                sum = sum + truck * box[i][1];
                truck = 0;
            }

            i++;
        }

        return sum;
    }
}