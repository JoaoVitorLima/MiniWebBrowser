import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class MiniWebBrowser extends Application {

    private WebEngine motor;
    private TextField campoUrl;
    private WebView navegador;

    @Override
    public void start(Stage palco) {
        // Configurar a interface
        BorderPane painelPrincipal = new BorderPane();
        
        // Criar barra de navegação
        HBox barraNavegacao = new HBox(5);
        campoUrl = new TextField();
        campoUrl.setPromptText("Digite a URL aqui...");
        campoUrl.setPrefWidth(400);
        
        Button btnVoltar = new Button("←");
        Button btnAvancar = new Button("→");
        Button btnRecarregar = new Button("↻");
        Button btnIr = new Button("Ir");
        
        barraNavegacao.getChildren().addAll(btnVoltar, btnAvancar, btnRecarregar, campoUrl, btnIr);
        
        // Configurar o navegador
        navegador = new WebView();
        motor = navegador.getEngine();
        
        // Carregar página inicial
        motor.load("https://www.google.com");
        
        // Configurar eventos
        btnIr.setOnAction(evento -> navegarParaUrl());
        campoUrl.setOnAction(evento -> navegarParaUrl());
        
        btnVoltar.setOnAction(evento -> {
            if (motor.getHistory().getCurrentIndex() > 0) {
                motor.getHistory().go(-1);
            }
        });
        
        btnAvancar.setOnAction(evento -> {
            if (motor.getHistory().getCurrentIndex() < motor.getHistory().getEntries().size() - 1) {
                motor.getHistory().go(1);
            }
        });
        
        btnRecarregar.setOnAction(evento -> motor.reload());
        
        // Atualizar a barra de URL quando a página mudar
        motor.locationProperty().addListener((observable, oldValue, newValue) -> {
            campoUrl.setText(newValue);
        });
        
        // Configurar o layout
        painelPrincipal.setTop(barraNavegacao);
        painelPrincipal.setCenter(navegador);
        
        Scene cena = new Scene(painelPrincipal, 800, 600);
        
        palco.setTitle("Mini Navegador Web");
        palco.setScene(cena);
        palco.show();
    }
    
    private void navegarParaUrl() {
        String url = formataUrl(campoUrl.getText());
        motor.load(url);
    }
    
    public String formataUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            return "https://www.google.com";
        }
        
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }
        return url;
    }

    public static void main(String[] args) {
        launch(args);
    }
}