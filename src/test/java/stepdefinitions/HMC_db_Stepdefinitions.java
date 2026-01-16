package stepdefinitions;

import io.cucumber.java.en.Given;

import java.sql.*;

public class HMC_db_Stepdefinitions {
    String url="jdbc:sqlserver://184.168.194.58:1433;databaseName=hotelmycamp ;"
        +"user=techproed;password=P2s@rt65";
    String username="techproed";
    String password="P2s@rt65";
    Connection connection;//database'e baglanmanızı saglar
    Statement statement; // Query calıstırmamızı saglıyor
    ResultSet resultSet;//Query sonucunda donen sonucu store etmemize yarıyor

    @Given("kullanici HMC veri tabanina baglanir")
    public void kullanici_hmc_veri_tabanina_baglanir() throws SQLException {
        connection= DriverManager.getConnection(url,username,password);
        statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
    }
    @Given("kullanici {string} tablosundaki {string} verilerini alir")
    public void kullanici_tablosundaki_verilerini_alir(String table, String field) throws SQLException {
   String query="SELECT "+field+" FROM "+table;
        resultSet=statement.executeQuery(query);
    }
    @Given("kullanici {string} sutunundaki verileri okur")
    public void kullanici_sutunundaki_verileri_okur(String field) throws SQLException {
        //resultset iterator gibi calisir
        //

        resultSet.first();
        System.out.println(resultSet.getNString("Price"));//225.00
    resultSet.next();//iteratora benzer şekilde çalışır
                     // next()'u imleç/cursor ü bir sonraki degerin yanina goturur
                     // bize true veya false döner
        System.out.println(resultSet.getNString("Price"));//4000.00
        System.out.println(resultSet.next());//true
        System.out.println(resultSet.getNString("Price"));//400.00
        //next kullanılırken cok dikkatli olmaliyiz cunku nerede olursa olsun imleci
        //bir sonraki elemente geçirecektir
        System.out.println("=====================Liste==================");
        resultSet.absolute(0);
        int sira=1;
        while (resultSet.next()){

            System.out.println(sira+".nci kayit"+resultSet.getNString("Price"));
            sira++;
        }
        //tablosa kac satir oldugunu nasil buluruz?
        resultSet.last();
        System.out.println(resultSet.getRow());//416
    }
}
