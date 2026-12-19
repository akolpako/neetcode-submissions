class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Collection<Course> courses = buildCourseGraph(prerequisites);

        for (Course course : courses) {
            boolean canBeVisited = dfs(course, new HashSet<>());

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

        for (Course dependency : course.dependencies) {
            path.add(course.id);
            if (!dfs(dependency, path)) {
                return false;
            }
            path.remove(course.id);
        }

        course.taken = true;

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
