import com.edu.agenda.util.LogConfig;
import com.edu.agenda.view.MainFrame;

import javax.swing.*;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // 1. Inicializa o mecanismo de logging antes de qualquer operacao
        LogConfig.inicializar();
        LOGGER.fine("Iniciando aplicacao Agenda de Compromissos...");

        // 2. Aplica o visual nativo do sistema operacional na interface Swing
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            LOGGER.finer("Nao foi possivel aplicar LookAndFeel nativo; usando padrao Swing.");
        }

        // 3. Abre a janela principal na thread grafica do Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            MainFrame tela = new MainFrame();
            tela.setVisible(true);
            LOGGER.fine("Janela principal exibida com sucesso.");
        });
    }
}
