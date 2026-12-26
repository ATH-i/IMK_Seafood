/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package uasimk.pkg2024130020;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author andrewth
 */
public class FXMLDocumentController implements Initializable {

    public static model_harga dtharga=new model_harga();
    SeafoodModel dts=new SeafoodModel();
    
    @FXML
    private TextField txtpembeli;
    @FXML
    private Button btnpesan;
    @FXML
    private TextField txtjmakan;
    @FXML
    private ComboBox<String> cmbmakan;
    @FXML
    private Button btnreset;
    @FXML
    private TextField txtjminum;
    @FXML
    private CheckBox cbsambal;
    @FXML
    private ChoiceBox<String> chbminum;
    @FXML
    private Button btnkeluar;
    @FXML
    private Label lblnasgor;
    @FXML
    private Label lblair;
    @FXML
    private Label lbltuna;
    @FXML
    private Label lblteh;
    @FXML
    private Label lbludang;
    @FXML
    private Label lblkerang;
    @FXML
    private Label lblkokta;
    @FXML
    private Label lbljus;
    @FXML
    private TextField txtnasgor;
    @FXML
    private TextField txtudang;
    @FXML
    private TextField txttuna;
    @FXML
    private TextField txtkerang;
    @FXML
    private TextField txtair;
    @FXML
    private TextField txtteh;
    @FXML
    private TextField txtkoktail;
    @FXML
    private TextField txtjus;
    @FXML
    private Button btnkembali;
    @FXML
    private Button btnubah;
    @FXML
    private Button btnbuat;
    @FXML
    private TabPane tbp;
    @FXML
    private Button btnformres;
    
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        //minuman
        dtharga.setHair(0);dtharga.setHteh(5000);dtharga.setHkoktail(15000);dtharga.setHjus(10000);
        //makanan
        dtharga.setHnasgor(25000);dtharga.setHudang(28000);dtharga.setHkerang(23000);dtharga.setHtuna(35000);
        
        chbminum.setItems(FXCollections.observableArrayList(
        "Air","Teh Manis","Koktail Raspberry","Jus Lemon"));
        chbminum.getSelectionModel().select(0);
        
        cmbmakan.setItems(FXCollections.observableArrayList(
        "Nasi Goreng Seafood","Udang Asam Manis","Kerang Hijau Padang","Steak Tuna"));
        cmbmakan.getSelectionModel().select(0);
    }    

    @FXML
    private void klikpesan(ActionEvent event) {
        //Cek input pesanan
        if(txtpembeli.getText().isEmpty()){
            Alert al=new Alert(Alert.AlertType.ERROR,"Siapa namamu? Ayo masukkan namamu!",ButtonType.OK);
            al.showAndWait();
            txtpembeli.requestFocus();
        }else{
            if(txtjminum.getText().isEmpty() && txtjmakan.getText().isEmpty()){
            Alert al=new Alert(Alert.AlertType.WARNING,"Ayo jangan lupa jumlah pesanannya",ButtonType.OK);
            al.showAndWait();
        }else{
        if(txtjmakan.getText().isEmpty()){
            Alert al=new Alert(Alert.AlertType.INFORMATION,"Berapa makanan yang ingin anda pesan?",ButtonType.OK);
            al.showAndWait();
            do{
                TextInputDialog tx=new TextInputDialog();                
                tx.setContentText("Ayo masukkan jumlah makanan!");
                tx.setTitle("Input Makanan");
                tx.showAndWait();
                txtjmakan.setText(tx.getResult());
            }while(txtjmakan.getText().isEmpty());
        }else if(txtjminum.getText().isEmpty()){
            Alert al=new Alert(Alert.AlertType.INFORMATION,"Berapa minuman yang ingin anda pesan?",ButtonType.OK);
            al.showAndWait();
            txtjminum.requestFocus();
            do{
                TextInputDialog tx=new TextInputDialog();                
                tx.setContentText("Masukkan jumlah minuman!");
                tx.setTitle("Input Minuman");
                tx.showAndWait();
                txtjminum.setText(tx.getResult());
            }while(txtjminum.getText().isEmpty());
        }else
        dts.setPembeli(txtpembeli.getText());
        dts.setJumakan(Integer.parseInt(txtjmakan.getText()));
        dts.setJuminum(Integer.parseInt(txtjminum.getText()));
        dts.setPilihmakan(cmbmakan.getSelectionModel().getSelectedIndex());
        dts.setPilihminum(chbminum.getSelectionModel().getSelectedIndex());
        dts.setPilsamb(cbsambal.isSelected());
        
        
            try{
        FXMLLoader loader=new    
        FXMLLoader(getClass().getResource("FXMLStrukPemesanan.fxml"));    
        Parent root = (Parent)loader.load();
        
        //coding untuk mengirim data ke tampilan output
        FXMLStrukPemesananController isidt=     
        (FXMLStrukPemesananController)loader.getController();
        isidt.getdata(dts);
        //membuat windows baru
        Scene scene = new Scene(root);
        Stage stg=new Stage();  
        //koding untuk windows dialog / modal       
        stg.initModality(Modality.APPLICATION_MODAL);
        stg.setResizable(false);
        stg.setIconified(false);
        //koding untuk /menampilkan windows
        stg.setScene(scene);
        stg.show();        
        }catch (IOException e){e.printStackTrace();}
        }}
        
            
    }

    @FXML
    private void klikreset(ActionEvent event) {
        chbminum.getSelectionModel().select(0);
        cmbmakan.getSelectionModel().select(0);
        txtjmakan.setText("");
        txtjminum.setText("");
        txtpembeli.setText("");
        lblnasgor.setText("Rp 25000");
        lblair.setText("Rp 0");
        lbljus.setText("Rp 10000");
        lblkerang.setText("Rp 23000");
        lblkokta.setText("Rp 15000");
        lblteh.setText("Rp 5000");
        lbltuna.setText("Rp 35000");
        lbludang.setText("Rp 28000");
        txtnasgor.setText("25000");
        txtair.setText("0");
        txtjus.setText("10000");
        txtkerang.setText("23000");
        txtkoktail.setText("15000");
        txtteh.setText("5000");
        txttuna.setText("35000");
        txtudang.setText("28000");
        cbsambal.setSelected(false);
        txtjmakan.requestFocus();
    }

    @FXML
    private void klikkeluar(ActionEvent event) {
        Alert al=new Alert(Alert.AlertType.INFORMATION,
                "Eh tidak jadi pesan?",
                ButtonType.OK,ButtonType.CANCEL);
        al.showAndWait();
        if(al.getResult()==ButtonType.OK){ 
            System.exit(0);
            }
    }

    @FXML
    private void klikkembali(ActionEvent event) {
        txtnasgor.setText("25000");
        txtair.setText("0");
        txtjus.setText("10000");
        txtkerang.setText("23000");
        txtkoktail.setText("15000");
        txtteh.setText("5000");
        txttuna.setText("35000");
        txtudang.setText("28000");
    }

    @FXML
    private void klikubah(ActionEvent event) {
        Alert al=new Alert(Alert.AlertType.CONFIRMATION,
                "Yakin untuk mengubah?",
                ButtonType.OK,ButtonType.CANCEL);
        al.showAndWait();
        if(al.getResult()==ButtonType.OK){ 
            dtharga.setHair(Integer.parseInt(txtair.getText()));
            dtharga.setHteh(Integer.parseInt(txtteh.getText()));
            dtharga.setHkoktail(Integer.parseInt(txtkoktail.getText()));
            dtharga.setHjus(Integer.parseInt(txtjus.getText()));
            
            dtharga.setHnasgor(Integer.parseInt(txtnasgor.getText()));
            dtharga.setHudang(Integer.parseInt(txtudang.getText()));
            dtharga.setHkerang(Integer.parseInt(txtkerang.getText()));
            dtharga.setHtuna(Integer.parseInt(txttuna.getText()));
            
            lblair.setText("Rp "+txtair.getText());lblteh.setText("Rp "+txtteh.getText());
            lblkokta.setText("Rp "+txtkoktail.getText());lbljus.setText("Rp "+txtjus.getText());
            lblnasgor.setText("Rp "+txtnasgor.getText());lbludang.setText("Rp "+txtudang.getText());
            lblkerang.setText("Rp "+txtkerang.getText());lbltuna.setText("Rp "+txttuna.getText());
            
            }
    }

    @FXML
    private void klikbuat(ActionEvent event) {
        tbp.getSelectionModel().select(1);
    }

    @FXML
    private void klikformres(ActionEvent event) {
        chbminum.getSelectionModel().select(0);
        cmbmakan.getSelectionModel().select(0);
        cbsambal.setSelected(false);
        txtjmakan.setText("");
        txtjminum.setText("");
        txtpembeli.setText("");
        txtjmakan.requestFocus();
    }
    
}
