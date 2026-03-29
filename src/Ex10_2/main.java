package Ex10_2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Map<String, Books> books = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.println("------MENU QUẢN LYS SÁCH-----");
                System.out.println("1.Thêm sách");
                System.out.println("2.Tìm kiếm sách");
                System.out.println("3.Hiển thị danh sách sách");
                System.out.println("4.Thoát");
                System.out.println("Lựa chọn của bạn : ");
                int Choice = Integer.parseInt(sc.nextLine());
                switch (Choice){
                    case 1 :
                        System.out.println("Nhập tên sách :");
                        String name = sc.nextLine();
                        System.out.println("Nhập tên tác giả : ");
                        String author = sc.nextLine();
                        System.out.println("Nhập năm xuất bản :");
                        int year = Integer.parseInt(sc.nextLine());
                        books.put("B01" , new Books (name,author,year));
                        System.out.println("Đã thêm sách");
                        break;
                    case 2 :
                        System.out.println("Tìm kiếm sách");
                        System.out.println("Nhập tên cần tìm : ");
                        String searchName = sc.nextLine();
                        boolean found = false;
                        for (Books b : books.values()){
                            if (b.getName().equals(searchName)) {
                                System.out.println(b);
                                found = true;
                            }
                        }
                        if (!found){
                            System.out.println("Không tìm thấy sách!!");
                        }
                    case 3 :
                        System.out.println("Hiển thị danh sách sách");
                        if(books.isEmpty()){
                            System.out.println("Danh sách sách trống");
                        }else {
                            for (Map.Entry<String,Books> entry : books.entrySet()){
                                System.out.println(entry.getKey() + " - " + entry.getValue());
                            }
                        }
                        break;
                    case 4 :
                        System.out.println("Thoát chương trình.");
                        return;
                    default:
                        System.out.println("Nhập sai thông tin vui lòng nhập lại!!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng thông tin định dạng.");
            }
        }
        }

    }


