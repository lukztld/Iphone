public class Main {
    public static void main(String[] args) {
        Iphonee meuIphone = new Iphonee();

        for (int i = 0; i < 7; i++) {
            meuIphone.aumentarVolume();
        }

        for (int i = 0; i < 12; i++) {
        meuIphone.diminuirVolume();
        }
    }
}
