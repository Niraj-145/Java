public class passingExample{
    public static void main(String[] args){
        String name = "Niraj Chauhan";
        System.out.println("Before Change");
        System.out.println(name);
        name = changeName(name);
        System.out.println("After Change");
        System.out.println(name);
    }
    static String changeName(String naam){
        naam =  "Nirajsingh Chauhan";
        return naam;
    }
}