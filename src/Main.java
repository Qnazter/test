import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // [รหัสนักเรียน, ชื่อ, ห้อง]
        String[][] students = {
                {"S001", "เมย์", "ม.1/1"},
                {"S002", "มายด์", "ม.1/1"},
                {"S003", "ฟ้า", "ม.1/1"},
                {"S004", "ต้น", "ม.1/2"},
                {"S005", "นนท์", "ม.1/2"}
        };
        // [รหัสครู, ชื่อ]
        String[][] teachers = {
                {"T001", "ครูสมชาย"},
                {"T002", "ครูสมหญิง"}
        };
        // [รหัสวิชา, ชื่อวิชา, รหัสครูผู้สอน]
        String[][] subjects = {
                {"MATH", "คณิตศาสตร์", "T001"},
                {"ENG", "ภาษาอังกฤษ", "T002"},
                {"COM", "คอมพิวเตอร์", "T001"}
        };
        double[][] scores = new double[students.length][subjects.length];
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                scores[i][j] = -1;
            }
        }
        int[][] attendanceCounts = new int[students.length][3];

        // [วัน, คาบ, วิชา, รหัสครู, ชื่อครู, ห้อง]
        String[][] schedule = {
                {"จันทร์", "1", "คณิตศาสตร์", "T001", "ครูสมชาย", "ม.1/1"},
                {"จันทร์", "2", "คณิตศาสตร์", "T001", "ครูสมชาย", "ม.1/2"},
                {"อังคาร", "1", "ภาษาอังกฤษ", "T002", "ครูสมหญิง", "ม.1/1"},
                {"อังคาร", "2", "ภาษาอังกฤษ", "T002", "ครูสมหญิง", "ม.1/2"},
                {"พุธ", "1", "คอมพิวเตอร์", "T001", "ครูสมชาย", "ม.1/1"},
                {"พุธ", "2", "คอมพิวเตอร์", "T001", "ครูสมชาย", "ม.1/2"},
                {"พฤหัสบดี", "1", "ภาษาอังกฤษ", "T002", "ครูสมหญิง", "ม.1/1"},
                {"พฤหัสบดี", "2", "ภาษาอังกฤษ", "T002", "ครูสมหญิง", "ม.1/2"},
                {"ศุกร์", "1", "คณิตศาสตร์", "T001", "ครูสมชาย", "ม.1/1"},
                {"ศุกร์", "2", "คณิตศาสตร์", "T001", "ครูสมชาย", "ม.1/2"}
        };

        while (true) {
            System.out.println("\n========== SCHOOL SYSTEM ==========");
            System.out.println("1. เข้าสู่ระบบครู");
            System.out.println("2. เข้าสู่ระบบนักเรียน");
            System.out.println("0. ออกจากโปรแกรม");
            System.out.print("เลือก: ");
            String role = input.nextLine();

            if (role.equals("0")) break;
            if (!role.equals("1") && !role.equals("2")) {
                System.out.println("กรุณาเลือก 0, 1 หรือ 2");
                continue;
            }

            String[][] loginUsers;
            if (role.equals("1")) {
                loginUsers = teachers;
            } else {
                loginUsers = students;
            }

            int userIndex = -1;
            while (userIndex == -1) {
                System.out.print("กรอกรหัสผู้ใช้ (0 = กลับ): ");
                String id = input.nextLine();

                if (id.equals("0")) break;

                for (int i = 0; i < loginUsers.length; i++) {
                    if (loginUsers[i][0].equals(id)) {
                        userIndex = i;
                        break;
                    }
                }

                if (userIndex == -1) {
                    System.out.println("ไม่พบรหัส กรุณาลองใหม่");
                }
            }

            if (userIndex == -1) {
                continue;
            }

            boolean loggedIn = true;
            while (loggedIn) {
                if (role.equals("1")) {
                    System.out.println("\n========== TEACHER MENU ==========");
                    System.out.println("ผู้ใช้งาน: " + teachers[userIndex][1]);
                    System.out.println("1. รายชื่อนักเรียน");
                    System.out.println("2. ค้นหา/ดูข้อมูลนักเรียน");
                    System.out.println("3. กรอก/แก้คะแนน");
                    System.out.println("4. ดูคะแนนและเกรด");
                    System.out.println("5. บันทึกการเข้าเรียน");
                    System.out.println("6. ดูสรุปการเข้าเรียน");
                    System.out.println("7. ตารางสอนของฉัน");
                    System.out.println("8. รายชื่อครู");
                    System.out.println("0. ออกจากระบบ");
                    System.out.print("เลือก: ");
                    String choice = input.nextLine();

                    switch (choice) {
                        case "1":
                            showStudents(students);
                            break;
                        case "2":
                            searchStudent(input, students);
                            break;
                        case "3":
                            int stuIndex3 = searchStudent(input, students, -1);
                            if (stuIndex3 != -1) {
                                inputScores(input, scores, stuIndex3, subjects, teachers[userIndex][0]);
                            }
                            break;
                        case "4":
                            int stuIndex4 = searchStudent(input, students, -1);
                            if (stuIndex4 != -1) {
                                showResults(scores, stuIndex4, subjects, teachers[userIndex][0]);
                            }
                            break;
                        case "5":
                            int stuIndex1 = searchStudent(input, students, -1);
                            if (stuIndex1 != -1) {
                                recordAttendance(input, attendanceCounts, stuIndex1);
                            }
                            break;
                        case "6":
                            int stuIndex2 = searchStudent(input, students, -1);
                            if (stuIndex2 != -1) {
                                showAttendanceSummary(attendanceCounts, students, stuIndex2);
                            }
                            break;
                        case "7":
                            showTeacherSchedule(schedule, teachers[userIndex][0]);
                            break;
                        case "8":
                            showTeachers(teachers);
                            break;
                        case "0":
                            loggedIn = false;
                            break;
                        default:
                            System.out.println("กรุณาเลือกเมนู 0–8");
                    }
                } else {
                    System.out.println("\n========== STUDENT MENU ==========");
                    System.out.println("ผู้ใช้งาน: " + students[userIndex][1]);
                    System.out.println("1. ข้อมูลส่วนตัว");
                    System.out.println("2. คะแนนและเกรดของฉัน");
                    System.out.println("3. สถิติการเข้าเรียนของฉัน");
                    System.out.println("4. ตารางเรียนของฉัน");
                    System.out.println("0. ออกจากระบบ");
                    System.out.print("เลือก: ");
                    String choice = input.nextLine();
                    switch (choice) {
                        case "1":
                            searchStudent(input, students, userIndex);
                            break;
                        case "2":
                            showResults(scores, userIndex, subjects, "");
                            break;
                        case "3":
                            showAttendanceSummary(attendanceCounts, students, userIndex);
                            break;
                        case "4":
                            showClassSchedule(schedule, students[userIndex][2]);
                            break;
                        case "0":
                            loggedIn = false;
                            break;
                        default:
                            System.out.println("กรุณาเลือกเมนู 0–4");
                    }
                }
            }
        }
        System.out.println("จบโปรแกรม");
    }

    // Much
    // ค้นหานักเรียนจากรหัส
    public static void showStudents(String[][] students) {
        System.out.println("--- รายชื่อนักเรียน ---");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i][0] + " | " + students[i][1] + " | " + students[i][2]);
        }
    }

    // ค้นหานักเรียนจากรหัส
    public static void searchStudent(Scanner input, String[][] students) {
        System.out.print("กรอกรหัสนักเรียน: ");
        String id = input.nextLine();

        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i][0].equals(id)) {
                System.out.println("รหัส: " + students[i][0]);
                System.out.println("ชื่อ: " + students[i][1]);
                System.out.println("ห้อง: " + students[i][2]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("ไม่พบรหัสนักเรียนนี้");
        }
    }

    public static int searchStudent(Scanner input, String[][] students, int index) {
        if (index == -1) {
            while (true) {
                System.out.print("กรอกรหัสนักเรียน (0 = กลับ): ");
                String id = input.nextLine();
                if (id.equals("0")) return -1;

                for (int i = 0; i < students.length; i++) {
                    if (students[i][0].equals(id)) {
                        index = i;
                        break;
                    }
                }

                if (index == -1) {
                    System.out.println("ไม่พบรหัสนักเรียนนี้");
                } else {
                    break;
                }
            }
        }

        System.out.println("รหัส: " + students[index][0]);
        System.out.println("ชื่อ: " + students[index][1]);
        System.out.println("ห้อง: " + students[index][2]);
        return index;
    }

    // แสดงครูทุกคน
    public static void showTeachers(String[][] teachers) {
        System.out.println("--- รายชื่อครู ---");
        for (int i = 0; i < teachers.length; i++) {
            System.out.println(teachers[i][0] + " | " + teachers[i][1]);
        }
    }


    // Pun
    // Method 2: เลือกวิชาและกรอกคะแนน
    public static void inputScores(Scanner input, double[][] scores, int student,
                                   String[][] subjects, String teacherId) {
        // แสดงวิชาที่ครูคนนี้สอน
        System.out.println("\nวิชาที่สอน:");
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i][2].equals(teacherId)) {
                System.out.println((i + 1) + ". " + subjects[i][1]);
            }
        }

        // เลือกวิชา
        System.out.print("เลือกวิชา: ");
        int subject = input.nextInt() - 1;
        input.nextLine();

        if (subject < 0 || subject >= subjects.length || !subjects[subject][2].equals(teacherId)) {
            System.out.println("เลือกวิชาไม่ถูกต้อง");
            return;
        }

        // กรอกคะแนนแล้วเก็บลง array
        System.out.print("กรอกคะแนน: ");
        double score = input.nextDouble();
        input.nextLine();

        if (score < 0 || score > 100) {
            System.out.println("คะแนนต้องอยู่ระหว่าง 0 ถึง 100");
            return;
        }

        scores[student][subject] = score;
        System.out.println("บันทึกสำเร็จ คะแนน: " + score);
    }

    // Method 2: คำนวณเกรดและแสดงผล
    public static void showResults(double[][] scores, int student, String[][] subjects, String teacherId) {
        System.out.println("\nวิชา | คะแนน | เกรด");
        for (int i = 0; i < subjects.length; i++) {
            if (teacherId.equals("") || subjects[i][2].equals(teacherId)) {
                double score = scores[student][i];
                if (score == -1) { // -1 แปลว่ายังไม่กรอกคะแนน
                    System.out.println(subjects[i][1] + " | ยังไม่กรอก | -");
                } else {
                    double grade;
                    if (score >= 80) {
                        grade = 4.0;
                    } else if (score >= 75) {
                        grade = 3.5;
                    } else if (score >= 70) {
                        grade = 3.0;
                    } else if (score >= 65) {
                        grade = 2.5;
                    } else if (score >= 60) {
                        grade = 2.0;
                    } else if (score >= 55) {
                        grade = 1.5;
                    } else if (score >= 50) {
                        grade = 1.0;
                    } else {
                        grade = 0.0;
                    }
                    System.out.println(subjects[i][1] + " | " + score + " | " + grade);
                }
            }
        }
    }

    // Jino
    // Method 3: บันทึกยอดรวม
    public static void recordAttendance(Scanner input, int[][] counts, int student) {
        while (true) {
            System.out.println("--- บันทึกการเข้าเรียน ---");
            System.out.println("1 = มา, 2 = ขาด, 3 = ลา, 0 = กลับ");
            System.out.print("เลือกสถานะ: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {
                counts[student][0]++;
                System.out.println("บันทึก 'มาเรียน' เรียบร้อย");
                break;
            } else if (choice.equals("2")) {
                counts[student][1]++;
                System.out.println("บันทึก 'ขาดเรียน' เรียบร้อย");
                break;
            } else if (choice.equals("3")) {
                counts[student][2]++;
                System.out.println("บันทึก 'ลา' เรียบร้อย");
                break;
            } else if (choice.equals("0")) {
                break;
            } else {
                System.out.println("กรุณาเลือก 0, 1, 2 หรือ 3 เท่านั้น");
            }
        }
    }

    // Method 3: แสดงสรุปการเข้าเรียน
    public static void showAttendanceSummary(int[][] counts, String[][] students, int student) {
        String name = students[student][1];
        int present = counts[student][0];
        int absent = counts[student][1];
        int leave = counts[student][2];
        System.out.println(name + " | มา " + present + " ครั้ง | ขาด " + absent + " ครั้ง | ลา " + leave + " ครั้ง");
    }


    // Tee
    // Method 4: ตารางสอนครู
    public static void showTeacherSchedule(String[][] schedule, String
            teacherId) {
        System.out.println("\n--- ตารางสอนของฉัน ---");
        for (int i = 0; i < schedule.length; i++) {
            if (!schedule[i][3].equals(teacherId)) continue; // ข้ามครูคนอื่น
            System.out.println("วัน" + schedule[i][0]
                    + " | คาบ " + schedule[i][1]
                    + " | " + schedule[i][2]
                    + " | " + schedule[i][4]
                    + " | ห้อง " + schedule[i][5]);

        }
    }

    // Method 4: ตารางสอนนักเรียน
    public static void showClassSchedule(String[][] schedule, String room)
    {
        System.out.println("\n--- ตารางเรียน " + room + " ---");
        for (int i = 0; i < schedule.length; i++) {
            if (!schedule[i][5].equals(room)) continue; // ข้ามห้องอื่น
            System.out.println("วัน" + schedule[i][0]
                    + " | คาบ " + schedule[i][1]
                    + " | " + schedule[i][2]
                    + " | " + schedule[i][4]);

        }
    }
}