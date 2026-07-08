import java.util.Scanner;

public class first {
    static Scanner input = new Scanner(System.in);
    static double balance = 1000 ;
    static final int pin = 1234;

    static void main() {
        String shortnum =  "*770#";
        String user = input.next();
        if (user.equalsIgnoreCase("*770#")){


                System.out.println("\n-EVCPLUS-");
                System.out.println("Fadlan geli PIN-kaaga(Enter PIN) ");
                int tryPin = input.nextInt();
                if (tryPin == pin){

                    menu();

                    int choice = input.nextInt();

                    switch (choice){
                        case 1 :
                            Haraaga(balance);
                            break;
                        case 2 :
                            kaarkaHadalka();
                            break;
                        case 3 :
                            BixiBiil();
                            break;
                        case 4 :
                            Uwareeji();
                            break;
                        case 5 :
                            WarbixinKooban();
                            break;
                        case 6 :
                            SalaamBank();
                            break;
                        case 7 :
                            Maareynta();
                            break;
                        case 8 :
                            BillPayment();
                            break;
                        default:
                            System.out.println("fadlan dooro number sax ah");
                            break;

                    }
                }


                else {
                    System.out.println("Nambarka Sirta ah waa Khalad");
                }

            


        }
        else {
            System.out.println("Qaabka U isticmashe waa qalad Fadlan mrkle so geli");
        }

    }
    // Part 1

    public static void menu(){
        System.out.println("\nEVCPlus");
        System.out.println("1.Itus Haraaga");
        System.out.println("2.Kaarka hadalka");
        System.out.println("3.Bixi Biil");
        System.out.println("4.U wareeji EVCPlus");
        System.out.println("5.Warbixin Kooban");
        System.out.println("6.Salaam Bank");
        System.out.println("7.Maareynta");
        System.out.println("8.Bill Payment");
    }

    // 1. Method-ka Haraaga
    public static void Haraaga(double haraaga){
        System.out.println("\n<-EVCPlus-> Haraaga Xisaabtaadu waa: $" + haraaga);
    }
    // 2. Methodka  Kaarka hadalka
    public static void  kaarkaHadalka(){
        System.out.println("\nKaarka hadalka");
        System.out.println("1.Ku Shubo Airtime");
        System.out.println("2.Ugu Shub Airtime");
        System.out.println("3.MIFI Packages");
        System.out.println("4.Ku shubo Internet");
        System.out.println("5.Ugu shub qof kale (MMT)");
        int dorasho = input.nextInt();
        switch (dorasho){
            case 1 :
                KuShuboAirtime(balance);;
                break;
            case 2 :
                System.out.println("Ugu Shub Airtime");
                break;
            case 3 :
                System.out.println("MIFI Packages");
                break;
            case 4 :
                System.out.println("Ku shubo Internet");
                break;
            case 5 :
                System.out.println("Ugu shub qof kale (MMT");
                break;
            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }

    }
    // 3. Method-ka Bixi Biil
    public static void BixiBiil (){
        System.out.println("\nBixi Biil");
        System.out.println("1.Post Paid");
        System.out.println("2.Ku Iibso");
        int choice = input.nextInt();
        switch (choice){
            case 1:
                System.out.println("Post Paid");
                break;
            case 2: // error
                System.out.println("Ku iibso");
            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }
    }
    // 4. Method-ka Bixi Biil
    public static void Uwareeji (){
        System.out.println("\nFadlan Geli Mobile-ka");
        int mobileNo = input.nextInt();
        System.out.println("\nFadlan Geli Lacagta");
        int money = input.nextInt();
        System.out.println("Ma hubtaa inaad $" + money +" u wareejisid " + mobileNo);
        System.out.println("1.Haa");
        System.out.println("2.Maya");
        int short_choice = input.nextInt();
        switch (short_choice){
            case 1:
                System.out.println("HAA");
                break;
            case 2:
                System.out.println("MAYA");
        }
    }
    // 5. Method-ka Warbixin Kooban
    public static void WarbixinKooban(){
        System.out.println("\nWarbixin Kooban");
        System.out.println("1.Last Action");
        System.out.println("2.Wareejintii u dambeysay");
        System.out.println("3.Iibsashadii u dambeysay");
        System.out.println("4.Last 3 Actions");
        System.out.println("5.Email Me My Activity");

        int choice = input.nextInt();
        switch (choice){
            case 1 :
                System.out.println("Last Action");;
                break;
            case 2 :
                System.out.println("Wareejintii u dambeysay");
                break;
            case 3 :
                System.out.println("Iibsashadii u dambeysay");
                break;
            case 4 :
                System.out.println("Last 3 Actions");
                break;
            case 5 :
                System.out.println("Email Me My Activity");
                break;

            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }

    }
    // 6. Method-ka Salaam Bank
    public static void SalaamBank(){
        System.out.println("\nSalaam Bank");
        System.out.println("1.Itus Haraaga");
        System.out.println("2.Lacag dhigasho");
        System.out.println("3.Lacag qaadasho");
        System.out.println("4.Ka Wareeji EVCPlus");

        int choice = input.nextInt();

        switch (choice){
            case 1 :
                System.out.println("Itus Haraaga");;
                break;
            case 2 :
                System.out.println("Lacag dhigasho");
                break;
            case 3 :
                System.out.println("Lacag qaadasho");
                break;
            case 4 :
                System.out.println("Ka Wareeji EVCPlus");
                break;

            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }

    }
    // 7. Method-ka Salaam Bank
    public static void Maareynta(){
        System.out.println("\nMaareynta");
        System.out.println("1.Bedel lambarka sirta ah");
        System.out.println("2.Bedel luqadda");
        System.out.println("3.Wargelin Mobile Lumay");
        System.out.println("4.Lacag Xirasho");
        System.out.println("5.U celi lacag qaldantay");

        int choice = input.nextInt();

        switch (choice){
            case 1 :
                System.out.println("Bedel lambarka sirta ah");;
                break;
            case 2 :
                System.out.println("Bedel luqadda");
                break;
            case 3 :
                System.out.println("Wargelin Mobile Lumay");
                break;
            case 4 :
                System.out.println("Lacag Xirasho");
                break;
            case 5 :
                System.out.println("U celi lacag qaldantay");
                break;

            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }
    }
    // 8. Method-ka Bill Payment
    public static void BillPayment(){
        System.out.println("\nEVCPlus");
        System.out.println("1.Itus Haraaga Bill ka");
        System.out.println("2.Wada Bixi Bill-ka");
        System.out.println("3.Qayb ka bixi Bill-ka ");

        int choice = input.nextInt();

        switch (choice){
            case 1 :
                System.out.println("Itus Haraaga Bill ka");;
                break;
            case 2 :
                System.out.println("Wada Bixi Bill-ka");
                break;
            case 3 :
                System.out.println("Qayb ka bixi Bill-ka");
                break;

            default:
                System.out.println("fadlan dooro number sax ah");
                break;

        }
    }

    // Part 2
    // Ku shubo airtime
    public static void KuShuboAirtime(double balance){
        System.out.println("\nFadlan Geli lacagta");
        int lacagta = input.nextInt();
        System.out.println("Ma hubtaa inaad $"+lacagta+" ugu shubtid undefined?");
        System.out.println("1.Haa");
        System.out.println("2.Mya");
        int choice = input.nextInt();
        switch (choice){
            case 1:
                if (lacagta <= balance){
                    System.out.println("Waad ku guleysatey ku shubashada Airtime $"+lacagta+" Haraagaagu waa: "+(balance-lacagta));
                }
                else
                    System.out.println("Haraaga xisaabtaadu kuguma filna, haraagaagu waa: "+balance);
                break;
            case 2:
                System.out.println("Mahadsanid");
            default:
                System.out.println("fadlan dooro number sax ah");
                break;
        }


    }
    // 2 Ugu Shub Airtime
    public static void UguShubAirtime(){
        int countTry = 5;
        System.out.println("Fadlan Geli Mobile");
        int mobile = input.nextInt();
        System.out.println("Fadlan Geli Lacagta");
        int lacag = input.nextInt();
        while (countTry <= mobile){

        }
    }


}