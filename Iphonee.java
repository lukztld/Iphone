public class Iphonee implements ReprodutorMusical, AparelhoTelefonico {
    private int volume = 5;
    private boolean estaTocando = false;
    private String musicaAtual = "";
    private boolean emChamada = false;

    @Override
    public void selecionarMusica(String nomeMusica){
        musicaAtual = nomeMusica;
    }
    public void aumentarVolume() {
        if (volume < 10) {
            volume ++;
            System.out.println("Volume " + volume);
        } else {
            System.out.println("Volume máximo atingido!");
        }
    }

    public void diminuirVolume() {
        if (volume > 0){
            volume --;
            System.out.println("Volume " + volume);
        } else {
            System.out.println("Volume mínimo atingido!");
        }
    }

    @Override
    public void pausar() {
        if (estaTocando) {
            estaTocando = false;
        }
    }

    @Override
    public void tocar(){
    if (emChamada){
        System.out.println("Não é possível tocar durante a chamada");
    } else {
        if (!musicaAtual.isEmpty()) {
            if (estaTocando) {
                System.out.println("A música já está tocando!");
            } else {
                estaTocando = true; 
            } 
        } else{
            System.out.println("Nenhuma música está selecionada");
        }
     }
}

     @Override
     public void iniciarCorreioVoz(){
        System.out.println("Iniciando correio de voz");
     }

     @Override
     public void ligar(String numero){
        if(estaTocando){
            System.out.println("Não é possível realizar a ligação");
        } else{
        System.out.println("Ligando para " + numero);
     }
    }

     @Override
     public void atender(){
        if(emChamada){
            System.out.println("Não é possível atender outra ligação");
        } else {
        emChamada = true;
        estaTocando = false;
        System.out.println("Chamada atendida");
        }
     }

     public void encerrarChamada(){
        if(emChamada){
            emChamada = false;
            System.out.println("Chamada encerrada");
        } else {
            System.out.println("Não há chamada em andamento");
        }
     }
}
    




