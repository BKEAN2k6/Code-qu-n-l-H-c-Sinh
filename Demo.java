package HocSinh;
import java.util.Scanner;
import java.util.*;

public class Demo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);   
        int choice = 0;
        do{
            System.out.println("1. Nhập dữ liệu học sinh");
            System.out.println("2. Hiển thị danh sách học sinh GIỎI");
            System.out.println("3. Danh sách học sinh loại YẾU");
            System.out.println("4. Nhập dữ liệu giáo viên");
            System.out.println("5. Tìm giáo viên theo tên");
            System.out.println("6. In bảng lương của giáo viên");
            System.out.println("7. Kết thúc chương trình");
            System.out.println("Input your choice: ");
            choice = sc.nextInt();
        }while(choice <= 6);

    }
    switch(choice){
        case 1:
          Person p = new Person();
                
    }
     
    
            



    
        
    
}
