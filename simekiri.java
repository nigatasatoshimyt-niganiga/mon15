import java.util.Arrays;
import java.util.Scanner;

class simekiri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();   // タスク数
        sc.nextLine();
        String taskline  = sc.nextLine();
        String[] task = taskline.split(" "); 
        int[] taski = new int[N];

        for (int i = 0; i < N; i++) {
        taski[i] = Integer.parseInt(task[i]);
        }

        Arrays.sort(taski);

        int time = 0;

        for (int i = 0; i < N; i++) {
            if (time < taski[i]) {
                time++;       

            }

        }
        System.out.println(time);

    }
}    
