class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Collection<Course> courses = buildCourseGraph(prerequisites);
        Set<Integer> path = new HashSet<>();

        for (Course course : courses) {
            boolean canBeVisited = dfs(course, path);

            if (!canBeVisited) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(Course course, Set<Integer> path) {
        if (course.taken) {
            return true;
        }

        if (path.contains(course.id)) {
            return false; // cycle
        }

        path.add(course.id);

        for (Course dependency : course.dependencies) {
            if (!dfs(dependency, path)) {
                return false;
            }
        }

        course.taken = true;
        path.remove(course.id);

        return true;
    }

    private Collection<Course> buildCourseGraph(int[][] prerequisites) {
        Map<Integer, Course> index = new HashMap<>();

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
