public class clock {
    public static void main(String[] args) throws InterruptedException{
        for(int day =1;day<365;day++){
        for(int hour=0;hour<24;hour++){
            for(int minute=0;minute<=59;minute++){
                for(int second=0;second<=59;second++){
                    System.out.printf("\rDay %d : %02d : %02d : %02d", day, hour, minute, second);
                    Thread.sleep(1000);
                }
            }
        }
    }
}
}
