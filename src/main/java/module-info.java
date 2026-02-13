module com.maisonneuve.pokemontest {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires org.json;


    opens com.maisonneuve.pokemontest to javafx.fxml;
    exports com.maisonneuve.pokemontest;
}