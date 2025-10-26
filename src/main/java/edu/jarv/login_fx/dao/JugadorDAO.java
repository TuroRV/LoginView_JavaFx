package edu.jarv.login_fx.dao;

import edu.jarv.login_fx.Jugador;

import java.util.List;


public interface JugadorDAO {
    void anhadirJugador(Jugador jugador);
    void modificarJugador(Jugador jugador);
    void eliminarJugador(int id);
    List<Jugador> listarJugadores();
    Jugador buscarJugador(int id);
}
