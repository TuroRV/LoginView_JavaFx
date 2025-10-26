package edu.jarv.login_fx.dao;

import edu.jarv.login_fx.DatabaseConnection;
import edu.jarv.login_fx.Jugador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JugadorDAOImpl implements  JugadorDAO {

    @Override
    public void anhadirJugador(Jugador jugador) {

        String sql = "INSERT INTO jugadores_poker (name,surname,nickname,country,birthdate,gameType) VALUES (?,?,?,?,?,?)";
        try (
                Connection connection = DatabaseConnection.connect();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ){
            preparedStatement.setString(1, jugador.getName());
            preparedStatement.setString(2, jugador.getSurname());
            preparedStatement.setString(3, jugador.getNickname());
            preparedStatement.setString(4, jugador.getCountry());
            preparedStatement.setDate(4, Date.valueOf(jugador.getBirthdate()));
            preparedStatement.setString(5, jugador.getGameType());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modificarJugador(Jugador jugador) {
        String sql = "UPDATE jugadores_poker SET name=?,surname=?,nickname=?,country=?,birthdate=?,gameType=? WHERE id=?";
        try (
                Connection connection = DatabaseConnection.connect();
                PreparedStatement preparedStatement =  connection.prepareStatement(sql);
                ){
            preparedStatement.setString(1, jugador.getName());
            preparedStatement.setString(2, jugador.getSurname());
            preparedStatement.setString(3, jugador.getNickname());
            preparedStatement.setString(4, jugador.getCountry());
            preparedStatement.setDate(5, Date.valueOf(jugador.getBirthdate()));
            preparedStatement.setString(6, jugador.getGameType());
            preparedStatement.setInt(7,jugador.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void eliminarJugador(int id) {
        String sql = "DELETE FROM jugadores_poker WHERE id=?";
        try (
                Connection connection = DatabaseConnection.connect();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @Override
    public List<Jugador> listarJugadores() {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "select * from players";

        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery();
             ) {
            while (resultSet.next()) {
                Jugador jugador = new Jugador(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("surname"),
                        resultSet.getString("nickname"),
                        resultSet.getString("country"),
                        resultSet.getDate("birthdate").toLocalDate(),
                        resultSet.getString("gameType")
                );
                jugadores.add(jugador);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return jugadores;
    }

    @Override
    public Jugador buscarJugador(int id) {
        return null;
    }
}
