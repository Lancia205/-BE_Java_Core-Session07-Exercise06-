package Test;

public class Session07_B6 {
    public static void main(String[] args) {
        // Khởi tạo 2 điểm
        Point2D pointA = new Point2D(1.5, 2.0);
        Point2D pointB = new Point2D(4.5, 6.0);
        // Tính khoảng cách từ A đến B
        double distance = pointA.distanceTo(pointB);
        // In báo cáo
        System.out.println("+-------------------------------------------------------+");
        System.out.println("|       BÁO CÁO KHOẢNG CÁCH EUCLID TỌA ĐỘ GIS         |");
        System.out.println("+-------------------------------------------------------+");
        System.out.print("| Tọa độ Điểm nguồn A:      ");
        pointA.displayPoint();
        System.out.println("                  |");
        System.out.print("| Tọa độ Điểm đích B:       ");
        pointB.displayPoint();
        System.out.println("                  |");
        System.out.println("|-------------------------------------------------------|");
        System.out.printf("| KHOẢNG CÁCH ĐƯỜNG CHIM BAY (A -> B): %.2f đơn vị    |%n", distance);
        System.out.println("+-------------------------------------------------------+");
    }
}

