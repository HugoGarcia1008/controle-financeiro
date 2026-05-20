module com.financeiro.controlefinanceiro {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.financeiro.controlefinanceiro to javafx.fxml;
    opens com.financeiro.controlefinanceiro.controller to javafx.fxml;
    exports com.financeiro.controlefinanceiro;
}
