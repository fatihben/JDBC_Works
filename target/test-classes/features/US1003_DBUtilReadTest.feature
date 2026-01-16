Feature: US1003 Kullanici DB Utils ile database baglantisi yapabilir
  @DBUtils
  Scenario: TC03 Kullanici istenilen değeri test edebilmeli
    Given kullanici DBUtils ile HMC veri tabanina baglanir
    And kullanici DBUtils ile  "tHOTELROOM" tablosundaki "Price" verilerini alir
    # SELECT Price FROM tHOTELROOM
    And kullanici DBUtils ile  "Price" sutunundaki verileri okur
    Then DBUtils ile 4. "Price" in 425 oldugunu test eder