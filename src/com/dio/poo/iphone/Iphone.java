package com.dio.poo.iphone;

public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    // ------------------------------------
    // Implementação ReprodutorMusical
    // ------------------------------------
    @Override
    public void tocar() {
        System.out.println("🎵 Reproduzindo música...");
    }

    @Override
    public void pausar() {
        System.out.println("⏸️ Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("🎶 Música selecionada: " + musica);
    }

    // ------------------------------------
    // Implementação AparelhoTelefonico
    // ------------------------------------
    @Override
    public void ligar(String numero) {
        System.out.println("📞 Ligando para " + numero + "...");
    }

    @Override
    public void atender() {
        System.out.println("✅ Chamada atendida.");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("🗣️ Correio de Voz iniciado.");
    }

    // ------------------------------------
    // Implementação NavegadorInternet
    // ------------------------------------
    @Override
    public void exibirPagina(String url) {
        System.out.println("🌐 Exibindo página: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("➕ Nova aba adicionada.");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("🔄 Página atualizada.");
    }
    
    // Teste Simples (para rodar no console)
    public static void main(String[] args) {
        Iphone meuIphone = new Iphone();
        
        meuIphone.selecionarMusica("Smooth Criminal");
        meuIphone.tocar();
        meuIphone.exibirPagina("www.google.com");
        meuIphone.ligar("123456789");
    }
}
