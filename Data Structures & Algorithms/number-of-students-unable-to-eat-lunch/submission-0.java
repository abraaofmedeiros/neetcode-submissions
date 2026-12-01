class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();
        
        for (int student : students) {
            queue.offer(student);
        }

        int servings_left = students.length;
        
        int i = 0;
        while(i < sandwiches.length) {
            for(int j = 0; j < servings_left && queue.peek() != sandwiches[i]; j++) {
                queue.offer(queue.poll());
            }

            if(sandwiches[i] == queue.peek()) {
                queue.poll();
                i++;
                servings_left--;
            } else {
                break;
            }
        }
        
        return servings_left;
    }
}