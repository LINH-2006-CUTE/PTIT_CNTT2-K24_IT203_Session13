package bai4;

import java.util.Scanner;
import java.util.LinkedList;

public class EmergencyRoom {
    private LinkedList<String> patientQueue = new LinkedList<>();

    // Bệnh nhân bình thường đến xếp cuối hàng đợi
    public void patientCheckIn(String name) {
        patientQueue.addLast(name);
    }

    // bệnh nhân đg cấp cứu cho vào đầu hàng
    public void emergencyCheckIn(String name) {
        patientQueue.addFirst(name);
    }

    // Bác sĩ gọi bệnh nhân thì  in tên và loại khỏi danh sách
    public void treatPatient() {
        if (!patientQueue.isEmpty()) {
            String currentPatient = patientQueue.removeFirst();
            System.out.println("Đang cấp cứu: " + currentPatient);
        } else {
            System.out.println("Không còn bệnh nhân nào trong hàng đợi");
        }
    }

    public static void main(String[] args) {
        EmergencyRoom er = new EmergencyRoom();
        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");
        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}
