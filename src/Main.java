//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cat catMaha = new Cat.CatBuilder()
                .setBreed("scottish fold")
                .setAge(6)
                .setName("Maha")
                .build();

        catMaha.showCat();
    }
;}