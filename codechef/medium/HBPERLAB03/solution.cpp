    public void setStatus(
            EmployeeStatus status) {

        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public int getTemporaryScore() {
        return temporaryScore;
    }

    public void setTemporaryScore(
            int temporaryScore) {

        this.temporaryScore =
            temporaryScore;
    }
}