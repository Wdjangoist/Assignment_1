public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be >= 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public Locker getLockerAt(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return lockers[index];
    }

    public String addLocker(int size) {
        if (size < 1 || size > 100) {
            return "Error: a locker size must be 1-100 liters";
        }
        if (count >= lockers.length) {
            return "Error: locker room is full";
        }
        int number = count + 1;
        lockers[count] = new Locker(number, size);
        count++;
        return "Locker " + number + " (" + size + "L): free";
    }

    public int findLockerNumberByStudent(String name) {
        if (name == null) {
            return -1;
        }
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i].getNumber();
            }
        }
        return -1;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: invalid student";
        }
        if (student.getBagSize() < 1 || student.getBagSize() > 100) {
            return "Error: a bag must have 1-100 liters";
        }
        if (findLockerNumberByStudent(student.getName()) != -1) {
            return "Error: " + student.getName() + " already has a locker";
        }

        int bestIndex = -1;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree() || current.getSize() < student.getBagSize()) {
                continue;
            }
            if (bestIndex == -1) {
                bestIndex = i;
            } else {
                Locker best = lockers[bestIndex];
                if (current.getSize() < best.getSize()
                        || (current.getSize() == best.getSize() && current.getNumber() < best.getNumber())) {
                    bestIndex = i;
                }
            }
        }

        if (bestIndex == -1) {
            return "Error: no free locker for " + student.getName();
        }
        return lockers[bestIndex].put(student);
    }

    public String take(String name) {
        int lockerNumber = findLockerNumberByStudent(name);
        if (lockerNumber == -1) {
            return "Error: " + name + " has no locker";
        }
        return lockers[lockerNumber - 1].take();
    }

    public String where(String name) {
        int lockerNumber = findLockerNumberByStudent(name);
        if (lockerNumber == -1) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + lockerNumber;
    }

    public String status() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].formatStatus());
            if (i < count - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int bagVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            sb.append(l.formatReportLine()).append(System.lineSeparator());
            if (l.isFree()) {
                freeVolume += l.getSize();
            } else {
                occupiedCount++;
                int bag = l.getOwner().getBagSize();
                bagVolume += bag;
                emptyInOccupied += l.getEmptySpace();
            }
        }

        int occupiedVolume = bagVolume + emptyInOccupied;
        sb.append("Occupied: ").append(occupiedCount).append(" of ").append(count).append(" lockers").append(System.lineSeparator());
        sb.append("Free volume: ").append(freeVolume).append(System.lineSeparator());
        sb.append("Occupied volume: ").append(occupiedVolume)
                .append(" (bags ").append(bagVolume)
                .append(", empty ").append(emptyInOccupied).append(")");
        return sb.toString();
    }
}