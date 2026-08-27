package com.tromanager.model;

public class TaskItem {
    public enum Priority {
        EMERGENCY("Khẩn cấp", "badge-red"),
        HIGH("Cao", "badge-orange"),
        MEDIUM("Trung bình", "badge-blue");

        private final String label;
        private final String styleClass;

        Priority(String label, String styleClass) {
            this.label = label;
            this.styleClass = styleClass;
        }

        public String getLabel() { return label; }
        public String getStyleClass() { return styleClass; }
    }

    private String title;
    private String location;
    private String time;
    private Priority priority;

    public TaskItem(String title, String location, String time, Priority priority) {
        this.title = title;
        this.location = location;
        this.time = time;
        this.priority = priority;
    }

    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getTime() { return time; }
    public Priority getPriority() { return priority; }

    public String getSubtitle() {
        return location + " • " + time;
    }
}
