import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.math.MathUtils;

/**
 * Projeto jogo Pong
 * 
 * @author Prof. Dr. David Buzatto
 * @copyright Copyright (c) 2025
 */
public class Main extends EngineFrame {

    private static final int ESTADO_PARADO = 0;
    private static final int ESTADO_JOGANDO = 1;
    
    private int estado;

    private Jogador jogador1;
    private Jogador jogador2;
    private Bola bola;

    private double aumentoVelocidadeAcumulado = 0.0;
    private final double INCREMENTO_POR_GOL = 50.0;

    public Main() {

        
        super( 
            800,                  // 800 pixels de largura
            600,                  // 600 pixels de altura
            "Pong",   // título da janela
            60,                   // 60 quadros por segundo
            true                  // ativa a suavização (antialiasing)
        );

    }

   
    @Override
    public void create() {
        jogador1 = new Jogador(40, getScreenHeight() / 2 - 60, 20, 120, WHITE);
        jogador2 = new Jogador(getScreenWidth() - 60, getScreenHeight() / 2 - 60, 20, 120, WHITE);
        bola = new Bola(getScreenWidth() / 2, getScreenHeight() / 2, 15, WHITE);
        estado = ESTADO_PARADO;
        setDefaultFontSize(40);
    }


    @Override
    public void update( double delta ) {

        if (isKeyPressed(KEY_ENTER)){
            estado = ESTADO_JOGANDO;
        }

        if(estado != ESTADO_PARADO){

            jogador1.update(delta, KEY_W, KEY_S, this);
            jogador2.update(delta, KEY_UP, KEY_DOWN, this);
            bola.update(delta, this);

            resolverColisao();

            if(bola.jogador1Pontuou()){
                jogador1.pontuar();
                bola.resetar(this);
                estado = ESTADO_PARADO;
                aumentoVelocidadeAcumulado += INCREMENTO_POR_GOL;
                double velocidadeTotal = 200 + aumentoVelocidadeAcumulado;
                bola.configurarVelocidades(
                    200, 
                    MathUtils.getRandomValue(0, 1) == 0 ? velocidadeTotal : -velocidadeTotal
                    ); 
                
            } else if (bola.jogador2Pontuou()) {
                jogador2.pontuar();
                bola.resetar(this);
                estado = ESTADO_PARADO;
                aumentoVelocidadeAcumulado += INCREMENTO_POR_GOL;
                double velocidadeTotal = 200 + aumentoVelocidadeAcumulado;
                bola.configurarVelocidades(
                    -200, 
                    MathUtils.getRandomValue(0, 1) == 0 ? velocidadeTotal : -velocidadeTotal
                    );
                

            }
        }
    }

  
    @Override
    public void draw() {
        clearBackground(BLACK);
        jogador1.draw(this);
        jogador2.draw(this);
        bola.draw(this);

        String placar = String.format(
            "%d | %d", jogador1.obterPontos(), jogador2.obterPontos()
            );
        int larguraPlacar = measureText(placar, 40);    
        drawText(placar, getScreenWidth() / 2 - larguraPlacar, 20, WHITE);    


    }

    private void resolverColisao(){

        if (jogador1.checarColisao( bola ) ){
            bola.configurarX(jogador1.obterX() + jogador1.obterLargura() + bola.obterRaio());
            bola.inverterVx();
        } else if (jogador2.checarColisao( bola )){
            bola.configurarX(jogador2.obterX() - bola.obterRaio());
            bola.inverterVx();
        }
    }


    public static void main( String[] args ) {
        new Main();
    }

}