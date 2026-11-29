        courseDAO.addCourse(course);
        return true;
    }

    public Course getCourseById(int id) {
        return courseDAO.getCourseById(id);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public boolean updateCourse(Course course) {
        if (!isValidCourse(course)) {
            return false;
        }

        courseDAO.updateCourse(course);
        return true;
    }

    public void deleteCourse(int id) {
        courseDAO.deleteCourse(id);
    }
}