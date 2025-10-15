import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StringBuilder sb = new StringBuilder(scanner.nextLine());
        sb.append(",");

        int by = -1, bm = -1, bd = -1, cy = -1, cm = -1, cd = -1;

        StringBuilder cur = new StringBuilder();
        for(int i = 0; i < sb.length(); ++ i){
            if(sb.charAt(i) == '-'){
                //1999-05-20, joriy sana: 2023-05-03
                if(by == -1) by = Integer.parseInt(cur.toString());
                else if(bm == -1) bm = Integer.parseInt(cur.toString());
                else if(cy == -1) cy = Integer.parseInt(cur.toString());
                else cm = Integer.parseInt(cur.toString());
                cur = new StringBuilder();
            }
            else if(sb.charAt(i) == ','){
                if(bd == -1) bd = Integer.parseInt(cur.toString());
                else cd = Integer.parseInt(cur.toString());
                cur = new StringBuilder();
            }
            else if(sb.charAt(i) >= '0' && sb.charAt(i) <= '9') cur.append(sb.charAt(i));
        }

        if((by > cy) || (by == cy && bm > cm) || (by == cy && bm == cy && bd > cd)){
            System.out.println("Xatolik! Tugilgan sana hozirgi sanadan keyin!");
            return ;
        }

        System.out.println(by + " " + bm + " " + bd);
        System.out.println(cy + " " + cm + " " + cd);


        LocalDate birthday = LocalDate.of(by, bm, bd);
        LocalDate current = LocalDate.of(cy, cm, cd);

        Period gaps = Period.between(birthday, current);

        System.out.printf("Yosh: %d yil %d oy %d kun", gaps.getYears(), gaps.getMonths(), gaps.getDays());
    }
}
