class GetSet {
    private static class Student {
        private String name;
        private int mark;
        Student(String name, int mark) {
            this.name = name;
            setMark(mark);
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        public int getMark() {
            return mark;
        }
        public void setMark(int mark) {
            if (mark >= 0 && mark <= 100) {
                this.mark = mark;
            } else {
                throw new IllegalArgumentException("Mark must be between 0 and 100");
            }
        }
    }
    public static void main(String[] args) {
        Student student = new Student("ABC", 85);
        System.out.println("Name: " + student.getName());
        System.out.println("Mark: " + student.getMark());
        student.setName("XYZ");
        student.setMark(92);
        System.out.println("Name: " + student.getName());
        System.out.println("Mark: " + student.getMark());
    }
}
