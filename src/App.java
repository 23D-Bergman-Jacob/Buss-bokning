import java.util.Scanner;

public class App {

    static Scanner tb = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("välkommen in Jacobs Buss bokning!");
        System.out.println("Här kan du boka plats på Jacob Express. Det finns 20 platser och du kan välja vilken du vill sitta om denna är ledig");
        System.out.println("Priset är 299.9 för vukna och 149.9 för barn.");
        int[] passagerare = new int[20];
        int antal_Passagerare = 20;
        int val;
        // Scanner tb = new Scanner(System.in);

        for (int i = 0; i<antal_Passagerare; i++)
        {
            passagerare[i] = 0;
        }
        // Scanner tb = new Scanner(System.in);
        while (true) {
            val = meny();
            if (val == 1)
            {
                int val_Plats = bokning();
                bokning_karta(passagerare, val_Plats);
                passagerare = faktisk_bokning(passagerare, val_Plats);

            }
            else if (val == 2)
            {
                passagerare = avbokning(passagerare);
            }
            else if(val == 3)
            {
                System.out.println("alltså blir det " +pris(passagerare) + "kr föe samtliga biljetter");
                
                System.out.println("Tack och hej");
                break;
            }
        }

        // tb.close();
    }
    static int meny()
    {
        int val=0;
        // Scanner tb = new Scanner(System.in);
        while (true) {
            System.out.println("Så vad vill du göra?");
            System.out.println("1, Boka plats");
            System.out.println("2, Avboka plats");
            System.out.println("3, Avsluta programmet");
            try{
                val = tb.nextInt();
            }
            catch (Exception e)
            {
                System.out.println("skriv ett tal");
                tb.nextLine();
                continue;
            }
            if (val >= 1 && val <= 3)
            {
                System.out.println("iusdhifhsighdf");
                break;
            } 
            else
            {
                System.out.println("Skriv gärna ett av de möjliga alternativen");
            }
        }
        return val;
    }

    static int bokning()
    {
        // Scanner tb = new Scanner(System.in);
        System.out.println("Vart vill du sitta?");
        System.out.println("1, Vart som helst. 2, fönster plats. 3, Ytter plats.");
        int val = 0;
        while (true) {
            
            try{
                val = tb.nextInt();
            }
            catch (Exception e)
            {
                System.out.println("skriv ett tal");
                tb.nextLine();
                continue;
            }
            if (val<1||val>3)
            {
                System.out.println("Skriv ett möjligt alternativ");
                if (tb.hasNextLine()) {
                    tb.nextLine();
                    continue;
                }
            }
            break;
        }
        return val;
        }
        static void bokning_karta(int[] passagerare, int val)
        {
            System.out.println("Platser som passar dina preferenser, om det står en etta på platsen är den tagen medans 0 = ledig:");
            System.out.println("  1  2  3  4");
            int[] temp_passagerare = passagerare;
            int kordY = 1;
            for(int i = 0; i<passagerare.length; i++)
            {
                if (temp_passagerare[i] != 0) {
                    temp_passagerare[i] = 1;
                }
            }
            for(int i = 0; i<passagerare.length; i++)
            {
                if (temp_passagerare[i] != 0) {
                    temp_passagerare[i] = 1;
                }
                if (val == 1)
                {
                    System.out.print(kordY + " ");
                    for (int k = 0; k<4; k++)
                    {
                        System.out.print(temp_passagerare[i] + "  " );
                        i++;
                    }
                    System.out.println();
                }
                else if(val == 2)
                {
                    System.out.print(kordY+" "+temp_passagerare[i] + "  x");
                    i= i+3;
                    System.out.println("  x  " + temp_passagerare[i]);
                } 
                else if(val == 3)
                {
                    i++;
                    System.out.println( kordY + " x  " + temp_passagerare[i] + "  " + temp_passagerare[i+1] + "  x");
                    i++;
                    i++;
                }
                kordY++;
            }
            // return passagerare;
        }
        static int[] faktisk_bokning(int[] passagerare, int val)
        {
            System.out.println("Så vart vill du sitta?");
            System.out.println("Skriv kordinater med X axeln först sen Y axeln");
            String kordinater = "sdxfcgvhbj";
            tb.nextLine();
            while (true) {
                int kordinatY = 10;
                int kordinatX = 10;
                while (true) {
                    if(kordinater.length() != 2)
                    {
                        System.out.println("Kordinaten ska vara 2 siffror utan mellanrum");
                        kordinater = tb.nextLine();
                        continue;
                    }
                    char char_KordinatY =  kordinater.charAt(0);
                    char char_KordinatX =  kordinater.charAt(1);
                    char_KordinatX -= 1;
                    char_KordinatY -= 1;
                    
                    // System.out.println("fdcvgbhjnk");
                    int kordinatX2 = char_KordinatX;
                    int kordinatY2 = char_KordinatY;
                    kordinatX = kordinatX2 -48;
                    kordinatY = kordinatY2 - 48;
                    if (kordinatX < 5 || kordinatX >= 0 || kordinatY >= 0 || kordinatY < 5) {
                        break;
                    }
                }
                int sittplats = (kordinatX + 4* kordinatY);
                if ( passagerare[sittplats] != 0)
                {
                    System.out.println("Sittplatsen är tyvär upptagen vänligen välj en annan");
                    kordinater = "asdfgh";
                    continue;
                }
                else
                {

                    while (true) {
                        System.out.println("Platesen är ledig vänligen skriv in ditt födelsedatum (yyyymmdd)");
                        try
                        {
                            passagerare[sittplats] = tb.nextInt();
                        }
                    catch (Exception e)
                    {
                        System.out.println("Vänligen skriv in ditt födelsedatum");
                        tb.nextLine();
                        continue;
                    }
                    if (passagerare[sittplats]/10000000 < 1) {
                        System.out.println("skriv in med (yyyymmdd)");
                        continue;
                    }
                    break;
                }
                }
                break;
            }
                
            return passagerare;
        }   
    static int[] avbokning(int[] passagerare)
    {
        String kordinater = "sdfgf";
        System.out.println("Vilken plats vill du avboka?");
        while (true)
        {
            kordinater = tb.nextLine();
            if (kordinater.length() != 2)
             {
                System.out.println("Det ska vara 2 kordninater utan mellanrum");
                continue;
             }
            int x_Kordinat = Character.getNumericValue(kordinater.charAt(0));
            int y_Kordinat = Character.getNumericValue(kordinater.charAt(1));
            System.out.println(x_Kordinat-1 + y_Kordinat-1);
            int sittplats = x_Kordinat-1 + (y_Kordinat-1)*4;
            // if (x_Kordinat-0 < 1 || x_Kordinat -0 > 4|| y_Kordinat -0 <1 || y_Kordinat - 0 > 4) {
            if (sittplats>0|| sittplats<20) {
                
            
                if (passagerare[sittplats] != 0) {
                    System.out.println("Vänligen skriv in ditt födelsedatum för att avboka (yyyymmdd)");
                    while (true) {
                        int avbokningpers; 
                        try{
                            avbokningpers = tb.nextInt();
                        }
                        catch (Exception e)
                        {
                            tb.nextLine();
                            System.out.println("vänligen skriv bara in nummer");
                            continue;
                        }
                        if (passagerare[(x_Kordinat-1)*1 + (y_Kordinat-1)*4] == avbokningpers)
                        {
                            passagerare[(x_Kordinat-1)*1 + (y_Kordinat-1)*4] = 0;
                            break;
                        }
                        else
                        {
                            System.out.println("Fel födelsedatum");
                            break;
                        }
                        
                    }
                }
                else
                {
                    System.out.println("denna plats är inte bokad");
                    break;
                }
            }
            break;
        }
        return passagerare;
    }
    static int pris(int[] passagerare)
    {
        int pris = 0;
        for (int i = 0; i<passagerare.length; i++)
        {
            if (passagerare[i] != 0)
            {

                if(passagerare[i]/1000 > 2007)
                {
                    pris += 150;
                }
                else{
                    pris += 300;
                }
            }
        }


        return pris-1;
    }
}
    