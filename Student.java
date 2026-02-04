public class Student {
    private String id;     // VD: SV001
    private String name;
    private double score;  // 0..10

    // Constructor không tham số
    public Student() {
        this.id = "SV000";
        this.name = "Unknown";
        this.score = 0.0;
    }

    // Constructor đầy đủ tham số
    public Student(String id, String name, double score) {
        setId(id);
        setName(name);
        setScore(score);
    }

    // Getter/Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && id.matches("^SV\\d{3}$")) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ID khong hop le! Dung dinh dang SVxxx (VD: SV001).");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            throw new IllegalArgumentException("Ten khong duoc rong!");
        }
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score >= 0.0 && score <= 10.0) {
            this.score = score;
        } else {
            throw new IllegalArgumentException("Diem khong hop le! Diem phai trong [0..10].");
        }
    }

    // Xếp loại
    public String getRank() {
        if (score >= 8.0) return "Gioi";
        if (score >= 6.5) return "Kha";
        if (score >= 5.0) return "Trung Binh";
        return "Yeu";
    }

    // Dùng cho sắp xếp: Gioi > Kha > Trung Binh > Yeu
    public int getRankWeight() {
        return switch (getRank()) {
            case "Gioi" -> 3;
            case "Kha" -> 2;
            case "Trung Binh" -> 1;
            default -> 0; // Yeu
        };
    }

    @Override
    public String toString() {
        return String.format("Ma: %s | Ten: %s | Diem: %.2f | Hoc luc: %s",
                id, name, score, getRank());
    }
}
