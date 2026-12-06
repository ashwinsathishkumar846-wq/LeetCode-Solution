class Solution {
    public int passThePillow(int n, int time) {
        int person = 1;
        int direction = 1;
        for (int i = 1; i <= time; i++) {
            person = person + direction;
            if (person == n || person == 1) {
                direction = direction * -1;
            }
        }
        return person;
    }
}