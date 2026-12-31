package generics;

/*
Create a generic class named Box<T>.
Requirements:
- Store a value of type T.
- Create a setter and getter.
- Create a method display() to print the stored value.
- Test it with String, Integer, Double, and Boolean.
*/


public class Question001 {
    public static void main(String[] args) {
        Box<String> s = new Box<>("Gamer");
        s.display();

        Box<Integer> i = new Box<>(23);
        i.display();

        Box<Boolean> b = new Box<>(false);
        b.display();

    }
}

final class Box<T> {
    T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void display() {
        System.out.println(this.value);
    }
}