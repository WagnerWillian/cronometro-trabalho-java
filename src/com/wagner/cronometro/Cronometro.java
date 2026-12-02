package com.wagner.cronometro;

public class Cronometro {
    private long tempoInicio = 0;

    private long tempoFim = 0;

    private long tempoTotal = 0;


    private EstadoCronometro estado = EstadoCronometro.INATIVO;

    public boolean isSessaoAtiva() {
        return estado == EstadoCronometro.EM_EXECUCAO || estado == EstadoCronometro.PAUSADO;
    }

    public long getTempoTotal() {
        return tempoTotal;
    }

    private void play() {
        this.tempoInicio = System.nanoTime();
        estado = EstadoCronometro.EM_EXECUCAO;
    }

    private void pause() {
        this.tempoFim = System.nanoTime();
        estado = EstadoCronometro.PAUSADO;
        this.tempoTotal += this.tempoFim - this.tempoInicio;
        this.tempoInicio = 0;
        this.tempoFim = 0;
    }

    public boolean iniciar() {
        if (estado == EstadoCronometro.INATIVO) {
            this.tempoTotal = 0;
            play();
            return true;
        } else {
            return false;
        }

    }

    public boolean pausar() {
        if (estado == EstadoCronometro.EM_EXECUCAO) {
            pause();
            return true;
        } else {
            return false;
        }
    }

    public boolean retomar() {
        if (estado == EstadoCronometro.PAUSADO) {
            play();
            return true;
        } else {
            return false;
        }
    }

    public boolean encerrar() {
        if (estado == EstadoCronometro.EM_EXECUCAO) {
            pause();
            finalizarSessao();
            return true;
        } else if (estado == EstadoCronometro.PAUSADO) {
            finalizarSessao();
            return true;
        } else {
            return false;
        }
    }

    private void finalizarSessao() {
        estado = EstadoCronometro.INATIVO;
    }

}

