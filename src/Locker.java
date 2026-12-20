public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be >= 1");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100 liters");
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

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: invalid student";
        }
        if (!isFree()) {
            return "Error: locker " + number + " is already occupied";
        }
        if (student.getBagSize() > size) {
            return "Error: bag does not fit locker " + number;
        }
        this.owner = student;
        return student.getName() + " -> locker " + number + " (" + size + "L)";
    }

    public String take() {
        if (isFree()) {
            return "Error: locker " + number + " is already free";
        }
        String ownerName = owner.getName();
        int freedNumber = number;
        this.owner = null;
        return ownerName + " took the bag from locker " + freedNumber;
    }

    public String formatStatus() {
        if (isFree()) {
            return "Locker " + number + " (" + size + "L): free";
        }
        return "Locker " + number + " (" + size + "L): " + owner.getName() + ", bag " + owner.getBagSize() + "L";
    }

    public String formatReportLine() {
        if (isFree()) {
            return "Locker " + number + " (" + size + "L): free";
        }
        return "Locker " + number + " (" + size + "L): " + owner.getName()
                + ", bag " + owner.getBagSize() + "L, " + getEmptySpace() + "L empty";
    }
}