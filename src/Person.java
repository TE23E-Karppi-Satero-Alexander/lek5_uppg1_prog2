public class Person implements Comparable{
    private String namn; 
    private int födelseår;
    public Person(String namn, int födelseår){
        this.namn = namn;
        this.födelseår = födelseår;
    }
    String getNamn(){
        return namn;
    }
    int getFödeseår(){
        return födelseår;
    }

    @Override
    public String toString(){
        return "Namn: " + namn + " Födelseår: " + födelseår;
    }

    @Override
    public int compareTo(Object o){
        Person annan = (Person)o;

        return this.namn.compareTo(annan.getNamn());
    }
}
