class Hello{
    public void sayHello(){
        System.out.println("Hello from Parent");
    }
}

class Child extends Hello{
    @Override
    public void sayHello(){
        System.out.println("Hello from Child");
    }
}

class Main1{
    public static void main(String[] args) {
        Hello p = new Child();
        p.sayHello();
    }
}