class Solution {
    public int compareVersion(String vr1, String vr2) {

        String[] v1 = vr1.split("\\.");
        String[] v2 = vr2.split("\\.");

        int i = 0;
        int j = 0;

        while (i < v1.length || j < v2.length) {

            int a = 0;
            int b = 0;

            if (i < v1.length) {
                a = Integer.parseInt(v1[i]);
            }

            if (j < v2.length) {
                b = Integer.parseInt(v2[j]);
            }

            if (a > b) {
                return 1;
            }

            if (a < b) {
                return -1;
            }

            i++;
            j++;
        }

        return 0;
    }
}