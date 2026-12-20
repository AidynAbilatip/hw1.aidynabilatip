public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean put(Student student) {
        if (!isFree() || student == null || student.getBagSize() > this.size) {
            return false;
        }
        this.owner = student;
        return true;
    }

    public Student take() {
        Student previous = this.owner;
        this.owner = null;
        return previous;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public String toStatusString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public String toReportString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l, empty " + getEmptySpace() + " l";
    }
}