            );
        }

        return result;
    }

    public String getStatus(int studentId) {
        return getMarks(studentId) >= 40
                ? "PASS"
                : "FAIL";
    }
}