import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Person> register = new ArrayList<>();
        Iterator<Person> it = register.iterator();
        register.add(new Person("Anna", 1990));
        register.add(new Person("Berit", 1955));
        register.add(new Person("Carl", 2005));
        register.add(new Person("David", 1982));

        // Menyloop
        while (true) {
            IO.println("1. Lägg till person");
            IO.println("2. Sök");
            IO.println("3. Ta bort");
            IO.println("4. Sortera");
            IO.println("5. Avsluta");
            String val = IO.readln("Ditt val: ");
            if (val.equals("1")) {
                String namn = IO.readln("Namn: ");
                int födelseår = Integer.parseInt(IO.readln("Födelseår: "));
                register.add(new Person(namn, födelseår));
            } 
            else if (val.equals("2")) {
                String söktPerson = IO.readln("Namn som sökes: ");
                it = register.iterator();
                boolean personHittades = false;
                while (it.hasNext()) {
                    Person p = it.next();
                    if (p.getNamn().equals(söktPerson)) {
                        IO.println(p);
                        personHittades = true;
                    } 
                }
                if (!personHittades) {
                    IO.println("Personen hittades inte");
                }
            }
            else if (val.equals("3")) {
                String personAttTaBort = IO.readln("Namn som sökes: ");
                it = register.iterator();
                while (it.hasNext()) {
                    Person p = it.next();
                    if (p.getNamn().equals(personAttTaBort)) {
                        it.remove();
                        IO.println("Tog bort " + personAttTaBort);
                    }
                }
            } 
            else if (val.equals("4")) {
                Collections.sort(register);
                IO.println(register.toString());
            }
            else if (val.equals("5")) {
                break;
            } else {
                IO.println("Ange giltigt alternativ");
            }
        }
    }
}
