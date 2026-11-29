
    private final CourseService courseService;

    public CourseController(
            CourseService courseService) {

        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getCourses() {
        return courseService.getCourses();
    }

    @PostMapping("/register")
    public String registerCourse(
            @RequestParam("student") String student,
            @RequestParam("course") String course) {

        return courseService.registerCourse(
            student,
            course
        );
    }
}