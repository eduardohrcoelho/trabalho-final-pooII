package com.edu.agenda.command;

import com.edu.agenda.model.Compromisso;

import java.awt.*;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

public class PrepararWhatsAppCommand implements Command{
    private static final Logger LOGGER = Logger.getLogger(PrepararWhatsAppCommand.class.getName());
    private final Compromisso compromisso;

    public PrepararWhatsAppCommand(Compromisso compromisso) {
        this.compromisso = compromisso;
    }

    @Override
    public void executar() throws Exception {
        LOGGER.entering(PrepararWhatsAppCommand.class.getName(), "executar", compromisso);

        // Remove tudo que nao for digito e garante o codigo do Brasil (55) se vier apenas DDD + numero
        String telefoneLimpo = compromisso.getTelefone().replaceAll("\\D", "");
        if (telefoneLimpo.length() == 10 || telefoneLimpo.length() == 11) {
            telefoneLimpo = "55" + telefoneLimpo;
        }

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

        String mensagem = String.format(
                "Olá, %s! Escrevo este lembrete sobre nosso compromisso: \"%s\", agendado para o dia %s às %s.",
                compromisso.getNomeContato(),
                compromisso.getDescricao(),
                compromisso.getDataCompromisso().format(formatoData),
                compromisso.getHorario().format(formatoHora)
        );

        LOGGER.finest("Mensagem de lembrete montada: " + mensagem);

        String textoCodificado = URLEncoder.encode(mensagem, StandardCharsets.UTF_8);
        String url = "https://wa.me/" + telefoneLimpo + "?text=" + textoCodificado;

        LOGGER.finer("Abrindo URL do WhatsApp no navegador padrao: " + url);

        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(url));
            LOGGER.fine("Navegador acionado com sucesso para o contato: " + compromisso.getNomeContato());
        } else {
            throw new UnsupportedOperationException("Este ambiente nao suporta abertura automatica do navegador.");
        }

        LOGGER.exiting(PrepararWhatsAppCommand.class.getName(), "executar");
    }
}
