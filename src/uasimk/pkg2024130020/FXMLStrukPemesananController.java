/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package uasimk.pkg2024130020;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author User
 */
public class FXMLStrukPemesananController implements Initializable {
    
    
    @FXML
    private Label lblpemesan;
    @FXML
    private Label lbldipesan;
    @FXML
    private Label lbltotmakan;
    @FXML
    private Label lbltotminum;
    @FXML
    private Label lbljumakan;
    @FXML
    private Label lbljuminum;
    @FXML
    private Label lblhrgminu;
    @FXML
    private Label lblhrgmak;
    @FXML
    private Label lblhrgsamb;
    @FXML
    private Label lblsub;
    @FXML
    private Label lbltax;
    @FXML
    private Label lbltotal;
    @FXML
    private Button btnbalik;
    @FXML
    private Label lbldiskon;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    public void getdata(SeafoodModel d){
        int pajakmak,pajakmin;
        
        
        int hamakan=0, haminum=0;
        String makn="";
        switch(d.getPilihmakan()){
            case 0 : hamakan=FXMLDocumentController.dtharga.getHnasgor();
                     makn="Nasi Goreng Seafood";
                     pajakmak=(int)Math.round(hamakan*0.1);break;
            case 1 : hamakan=FXMLDocumentController.dtharga.getHudang();
                     makn="Udang Asam Manis";
                     pajakmak=(int)Math.round(hamakan*0.1);break;
            case 2 : hamakan=FXMLDocumentController.dtharga.getHkerang();
                     makn="Kerang Hijau Padang";
                     pajakmak=(int)Math.round(hamakan*0.15);break;
            case 3 : hamakan=FXMLDocumentController.dtharga.getHtuna();
                     makn="Steak Tuna";
                     pajakmak=(int)Math.round(hamakan*0.05);break;
            default: makn="tidak ada";hamakan=0;pajakmak=0;
        }
        
        String minm="";
        switch(d.getPilihminum()){
            case 0 : haminum=FXMLDocumentController.dtharga.getHair();
                     minm="Air";
                     pajakmin=0;
                     ;break;
            case 1 : haminum=FXMLDocumentController.dtharga.getHteh();
                     minm="Teh Manis";
                     pajakmin=0;
                     ;break;
            case 2 : haminum=FXMLDocumentController.dtharga.getHkoktail();
                     minm="Koktail Raspberry";
                     pajakmin=(int)Math.round(haminum*0.05);break;
            case 3 : haminum=FXMLDocumentController.dtharga.getHjus();
                     minm="Jus Lemon";
                     pajakmin=(int)Math.round(haminum*0.1);break;
            default: haminum=0;minm="tidak ada";pajakmin=0;
        }
        
        int totalminuman=haminum * d.getJuminum();
        int totalmakan=hamakan * d.getJumakan();
        int sub=(totalmakan+totalminuman);
        int pajak=pajakmak+pajakmin;
        
        int total=0;
        if(d.pilsamb==false){
        sub=sub+0;
        lblhrgsamb.setText("Tidak pesan");
        }
        if(d.pilsamb==true){
        sub=sub+5000;
        lblhrgsamb.setText("5000");
        }
        //kalau total pesanan lebih dari 500000 akan mendapat diskon 15%
        int diskon;
        if(sub>500000){
            diskon=((int)Math.round(sub*0.15));
            lbldiskon.setText(String.valueOf("-"+diskon));
        }else{
            lbldiskon.setText("-");
            diskon=0;}
        
        total=sub+pajak-diskon;
        
        lblpemesan.setText(d.getPembeli());
        lbldipesan.setText(makn+" dan "+minm);
        lblhrgmak.setText(String.valueOf(hamakan));
        lbljumakan.setText(String.valueOf(d.getJumakan()));
        lbltotmakan.setText(String.valueOf(totalmakan));
        lblhrgminu.setText(String.valueOf(haminum));
        lbljuminum.setText(String.valueOf(d.getJuminum()));
        lbltotminum.setText(String.valueOf(totalminuman));
        lblsub.setText(String.valueOf(sub));
        lbltax.setText(String.valueOf(pajak));
        lbltotal.setText(String.valueOf(total));
        
        }

    @FXML
    private void balikklik(ActionEvent event) {
        btnbalik.getScene().getWindow().hide();
    }
        
        
    }

