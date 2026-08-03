class Passbyreference {
    String name;
    int noofSeats;
    float cost;
}
class sample2{
    public static void main(String[] args) {
        Passbyreference a = new Passbyreference();
        a.name = "Maruthi";
        a.noofSeats = 5;
        a.cost = 3.78f;
        System.out.println(a.name);
        System.out.println(a.noofSeats);
        System.out.println(a.cost);
        Passbyreference b;
        b=a;
        b.name = "KIA";
        b.noofSeats = 7;
        b.cost = 54.8f;
        System.out.println(b.name);
        System.out.println(b.noofSeats);
        System.out.println(b.cost);

        System.out.println(a.name);
        System.out.println(a.noofSeats);
        System.out.println(a.cost);
    }
}