HashSet<String> bannlysta_set;
void main(){
    // Uppg 2.1
        String eposter="";
        String bannlysta="";
        String vips="";
        String volontärer="";

        try {
            // Läs in hela filen som en sträng
            eposter = Files.readString(Path.of("src/epost.txt"));
            bannlysta = Files.readString(Path.of("src/bannlysta.txt"));
            vips = Files.readString(Path.of("src/vips.txt"));
            volontärer = Files.readString(Path.of("src/volontärer.txt"));

        }
        catch(Exception e){
            IO.println("Fel på fil, meddelande: "+e.getMessage());
        }

        //Gör om Strängen till enArray där ett nytt element för varje ny rad
        String[] eposter_arr = eposter.split(System.lineSeparator());

        // Gör om Array till List som är inparameter till HGashSet konstuktor
        List<String> epost_lista =Arrays.asList(eposter_arr);

        // HashSet<String> eposter_set = new HashSet<String>(Arrays.asList(eposter_arr));
        // Skapa Set med Listan
        HashSet<String> eposter_set = new HashSet<String>(epost_lista);
        bannlysta_set = new HashSet<String>(Arrays.asList(bannlysta.split(System.lineSeparator())));
        HashSet<String> vips_set = new HashSet<String>(Arrays.asList(vips.split(System.lineSeparator())));
        HashSet<String> volontärer_set = new HashSet<String>(Arrays.asList(volontärer.split(System.lineSeparator())));

        IO.println("antal innan rensning: "+eposter_set.size());
        eposter_set.removeAll(bannlysta_set);
        IO.println("antal efter rensning: "+eposter_set.size());

        Set<String> set1 = new HashSet<>();
        set1.add("Geek1");
        set1.add("Geek2");
        set1.add("Geek3");
        set1.add("Geek4");

        Set<String> set2 = new HashSet<>();
        set2.add("Geek3");
        set2.add("Geek4");

        // Remove all elements from set1 that are in set2
        set1.removeAll(set2);

        // Uppg 2.2
        while (true) {
            
            String email=IO.readln(" email (Tryck ENTER för Avslut):");
            if (email.isBlank()) {
                break;
            } 
            
            if(check_email(email))
                IO.println("emalil EJ OK");
            else
                IO.println("email  OK");
        }

// Uppg 2.3
    Set<String> specialBadge = new HashSet<>(vips_set);
    specialBadge.retainAll(volontärer_set); // Behåll bara de som finns i BÅDA

    IO.println("Personer som ska ha specialbadge: " + specialBadge);
}

public boolean check_email(String email)
{
    if(bannlysta_set.contains(email))
        return true;
    else
        return false;
}

    
