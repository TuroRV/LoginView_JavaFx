package edu.jarv.login_fx;

import edu.jarv.login_fx.dao.JugadorDAO;
import edu.jarv.login_fx.dao.JugadorDAOImpl;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.*;

public class JugadoresController implements Initializable {
    @FXML
    private Label idLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private TextField nameField;
    @FXML
    private Label surnameLabel;
    @FXML
    private TextField surnameField;
    @FXML
    private Label nicknameLabel;
    @FXML
    private TextField nicknameField;
    @FXML
    private Label countryLabel;
    @FXML
    private TextField countryField;
    @FXML
    private Label birthdateLabel;
    @FXML
    private DatePicker birthdatePicker;
    @FXML
    private Label gameTypeLabel;
    @FXML
    private ComboBox<String> gameTypeComboBox;

    @FXML
    private Button back;
    @FXML
    private TableView<Jugador> tablaJugadores;
    @FXML
    private TableColumn<Jugador, Integer> colId;
    @FXML
    private TableColumn<Jugador, String> colName;
    @FXML
    private TableColumn<Jugador, String> colSurname;
    @FXML
    private TableColumn<Jugador, String> colNickname;
    @FXML
    private TableColumn<Jugador, String> colCountry;
    @FXML
    private TableColumn<Jugador, LocalDate> colBirthdate;
    @FXML
    private TableColumn<Jugador, String> colGameType;

    private JugadorDAO jugadorDAO;

    public JugadoresController(){
        this.jugadorDAO = new JugadorDAOImpl();
    }

    public void volver(ActionEvent actionEvent) {
        try {
            Scene scene = new Scene(FXMLLoader.load((LoginApplication.class.getResource("hello-view.fxml"))));
            Stage stage = (Stage) back.getScene().getWindow();
            stage.setTitle("Poker es Tars");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final ObservableList<Jugador> listaJugadores = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        tablaJugadores.getSelectionModel().selectedItemProperty().addListener((observable, oldvalue, newValue) -> {
            if (newValue != null) {
                idLabel.setText(String.valueOf(newValue.getId()));
                nameField.setText(newValue.getName());
                surnameField.setText(newValue.getSurname());
                nicknameField.setText(newValue.getNickname());
                countryField.setText(newValue.getCountry());
                birthdatePicker.setValue(newValue.getBirthdate());
                gameTypeComboBox.setValue(newValue.getGameType());
            }
        });

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSurname.setCellValueFactory(new PropertyValueFactory<>("surname"));
        colNickname.setCellValueFactory(new PropertyValueFactory<>("nickname"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));
        colBirthdate.setCellValueFactory(new PropertyValueFactory<>("birthdate"));
        colGameType.setCellValueFactory(new PropertyValueFactory<>("gameType"));

        gameTypeComboBox.setItems(FXCollections.observableArrayList("Farolero", "Agresivo", "Conservador", "Roca"));

        tablaJugadores.setItems(listaJugadores);

        cargarJugadoresBD();

        tablaJugadores.setFixedCellSize(25);
        tablaJugadores.prefHeightProperty().bind(Bindings.size(listaJugadores).multiply(tablaJugadores.getFixedCellSize()).add(30));
        tablaJugadores.setMinHeight(0);
        tablaJugadores.setMaxHeight(Control.USE_PREF_SIZE);
        tablaJugadores.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    }

    private void cargarJugadoresBD() {
        listaJugadores.clear();
        List<Jugador> listaBD = jugadorDAO.listarJugadores();
        listaJugadores.addAll(listaBD);
    }

    public void anhadirJugador(ActionEvent actionEvent) {
        if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || nicknameField.getText().isEmpty() || countryField.getText().isEmpty() || birthdatePicker.getValue() == null || gameTypeComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING,"Rellene todos los campos para añadir un nuevo jugador");
            alert.showAndWait();
        } else {
            Jugador jugadorNuevo = new Jugador(nameField.getText(),surnameField.getText(),nicknameField.getText(),countryField.getText(),birthdatePicker.getValue(),gameTypeComboBox.getValue());
            jugadorDAO.anhadirJugador(jugadorNuevo);
            cargarJugadoresBD();
            resetFields();
            Alert alert = new Alert(Alert.AlertType.INFORMATION,"El jugador ha sido añadido a la lista");
            alert.showAndWait();
        }
    }

    public void modificarJugador(ActionEvent actionEvent) {

        Jugador selectedplayer = tablaJugadores.getSelectionModel().getSelectedItem();

if (selectedplayer != null) {
    selectedplayer.setName(nameField.getText());
    selectedplayer.setSurname(surnameField.getText());
    selectedplayer.setNickname(nicknameField.getText());
    selectedplayer.setCountry(countryField.getText());
    selectedplayer.setBirthdate(birthdatePicker.getValue());
    selectedplayer.setGameType(gameTypeComboBox.getValue());

    jugadorDAO.modificarJugador(selectedplayer);
    cargarJugadoresBD();
    resetFields();
    tablaJugadores.refresh();
    Alert alert = new Alert(Alert.AlertType.INFORMATION,"El jugador ha sido modificado correctamente");
} else {
    Alert alert = new Alert(Alert.AlertType.WARNING,"Debes seleccionar un jugador para poder modificarlo");
    alert.showAndWait();
}

    }

    public void eliminarJugador(ActionEvent actionEvent) {
        Jugador selectedPlayer = tablaJugadores.getSelectionModel().getSelectedItem();
        if (selectedPlayer != null) {
            Alert confirmRemove = new Alert(Alert.AlertType.CONFIRMATION);
            confirmRemove.setTitle("Confirmar borrado");
            confirmRemove.setHeaderText("¿Estas seguro de que deseas eliminar a " + selectedPlayer.getName() + "?");
            confirmRemove.setContentText("Esta acción no se puede deshacer");

            Optional<ButtonType> result = confirmRemove.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                jugadorDAO.eliminarJugador(selectedPlayer.getId());
                cargarJugadoresBD();
                tablaJugadores.refresh();
                Alert alert = new Alert(Alert.AlertType.WARNING,"Jugador eliminado");
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING,"Debes seleccionar un jugador para eliminarlo");
            alert.showAndWait();
        }
    }

    public void resetFields() {
        nameField.clear();
        surnameField.clear();
        nicknameField.clear();
        countryField.clear();
        birthdatePicker.setValue(null);
        gameTypeComboBox.setValue(null);
    }

}
