public class Cat {
    private String breed;
    private int age;
    private String name;

    private Cat(CatBuilder builder) {
        this.breed = builder.breed;
        this.age = builder.age;
        this.name = builder.name;
    }

    public void showCat() {
        System.out.println("Breed: " + breed);
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
    }

    public static class CatBuilder {
        private String breed;
        private int age;
        private String name;

        public CatBuilder setBreed(String breed) {
            this.breed = breed;
            return this;
        }

        public CatBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public CatBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public Cat build() {
            return new Cat(this);
        }
    }
}

