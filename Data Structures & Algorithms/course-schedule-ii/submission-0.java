class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Collection<Course> courses = buildCourseGraph(numCourses, prerequisites);
        Set<Integer> path = new HashSet<>();
        List<Integer> resultOrder = new ArrayList(numCourses);

        for (Course course : courses) {
            boolean canBeVisited = dfs(course, path, resultOrder);

            if (!canBeVisited) {
                return new int[0];
            }
        }

        return resultOrder.stream().mapToInt(Integer::intValue).toArray();
    }

    private boolean dfs(Course course, Set<Integer> path, List<Integer> resultOrder) {
        if (course.taken) {
            return true;
        }

        if (path.contains(course.id)) {
            return false; // cycle
        }

        path.add(course.id);

        for (Course dependency : course.dependencies) {
            if (!dfs(dependency, path, resultOrder)) {
                return false;
            }
        }

        if (!resultOrder.contains(course.id)) {
            resultOrder.add(course.id);
        }
        course.taken = true;
        path.remove(course.id);

        return true;
    }

    private Collection<Course> buildCourseGraph(int numCourses, int[][] prerequisites) {
        Map<Integer, Course> index = new HashMap<>();

        for (int course = 0; course < numCourses; course++) {
            index.put(course, new Course(course));
        }

        for (int[] course : prerequisites) {
            int target = course[0];
            int dependency = course[1];

            Course targetCourse = index.computeIfAbsent(target, k -> new Course(k));
            Course dependencyCourse = index.computeIfAbsent(dependency, k -> new Course(k));

            targetCourse.addDependency(dependencyCourse);
        }

        return index.values();
    }

    private static class Course {

        private int id;
        private List<Course> dependencies;
        private boolean taken = false;

        private Course(int id) {
            this.id = id;
            this.dependencies = new ArrayList<>();
        }

        private void addDependency(Course dep) {
            this.dependencies.add(dep);
        }
    }
}
