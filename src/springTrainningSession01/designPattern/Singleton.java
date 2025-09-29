package springTrainningSession01.designPattern;

public class Singleton {

    private static volatile Singleton instance;

    private Singleton () {

    }

    private static Singleton getInstance() {
        if (instance == null){
            synchronized (Singleton.class) {
                if (instance == null){
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
    public void showMessage(){
        System.out.println("Hello from singleton!");
    }

    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.showMessage();
        System.out.println(s1 == s2);

    }

}
