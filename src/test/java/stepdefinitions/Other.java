/*
        WebDriverWait wait=new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='login--button login--submit-button']")));

        JavascriptExecutor js= (JavascriptExecutor) Driver.getDriver();
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");//"arguments[0].scrollIntoView();",element);

        WebElement ddm= Driver.getDriver().findElement(By.xpath("//button[@class='login--button login--submit-button']"));
        Select select=new Select(ddm);
select.selectByIndex(2);

        TakesScreenshot ts= (TakesScreenshot) Driver.getDriver();
        File source=ts.getScreenshotAs(OutputType.FILE);
        String date=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        String target=System.getProperty("user.dir")+"/target/Screenshots/"+date+".png";
File finalDestination=new File(target);
        FileUtils.copyFile(source,finalDestination);

        String fileway="src/resources/ulkeler.xlx";//APACHE POI dependency
        FileInputStream fis=new FileInputStream(fileway);
        Workbook workbook= WorkbookFactory.create(fis);
        String actualData=workbook.getSheet("Sayfa1").getRow(2).getCell(3).toString();

        Actions actions=new Actions(Driver.getDriver());
        actions.moveToElement(ddm).sendKeys("selenium").click().doubleClick().clickAndHold().
                keyDown(ddm,Keys.SHIFT).keyUp(Keys.CONTROL).perform();//PERFORM önemli

Driver.getDriver().switchTo().parentFrame();

String mainWindow=Driver.getDriver().getWindowHandle();
Set<String> WHD=Driver.getDriver().getWindowHandles();
        for (String h: WHD)
        {
            // switching to each window
           if (h!=mainWindow) {
               Driver.getDriver().switchTo().window(h);
           }
        };

       API

     SELENIUM GRID
        driver=new RemoteWebDriver(new URL("http://192.168.1.4:4444"), new ChromeOptions());
        driver.manage().window().maximize();
        driver.get("https://medunna.com");
        DesiredCapabilities cap=new DesiredCapabilities();
        cap.setBrowserName("chrome");
        cap.setPlatform(Platform.ANDROID);
        cap.setVersion("104.0.5112.102");

        //git init
        //git add .
        //git commit -m

           String url="https://www.herokuapp.com";

        public void kullaniciRoomlarIçinPutRequestYapar() {
            Room1 roomPut=new Room1();
            Room1[] rooms;
            roomPut.setId(180673);
            roomPut.setRoomType("DELUXE");
            roomPut.setRoomNumber(2124124);
            roomPut.setDescription("Deneme 234");
            roomPut.setStatus(true);
            roomPut.setPrice(452);
            Response response = given().headers(
                    "Authorization",
                    "Bearer " + generateToken(),
                    "Content-Type",
                    ContentType.JSON,
                    "Accept",
                    ContentType.JSON).body(roomPut).contentType(ContentType.JSON).when().put(ConfigReader.getProperty("room_endpoint"));
            response.then().assertThat().statusCode(200);

        }

        @Then("kullanıcı post request validation yapar")
        public void kullanıcıPostRequestValidationYapar() throws IOException {
            Room1 roomPut=new Room1();

            // 1 Validation
            response.then().assertThat().statusCode(201);
            response.then().assertThat().body("price",equalTo(452)).
                    body("roomnumber",equalTo(2124124)).
                    body("roomType",equalTo("DELUXE"));

            //2 . Validation:
            JsonPath json=response.jsonPath();
            assertEquals(roomPut.getRoomType(),json.getString("roomType"));
            assertEquals(roomPut.getRoomNumber(),json.getInt("roomNumber"));
            assertEquals(roomPut.getPrice(),json.getInt("price"));

            //3.Validation:
            Map<String, Object> actualMapData=response.as(HashMap.class);
            assertEquals(roomPut.getPrice(),actualMapData.get("price"));
            assertEquals(roomPut.getRoomType(),actualMapData.get("roomType"));
            assertEquals(roomPut.getRoomNumber(),actualMapData.get("roomNumber"));

            //4.Validation:
            Room1 room1ActualData=response.as(Room1.class);
            assertEquals(roomPut.getRoomNumber(),room1ActualData.getRoomNumber());
            assertEquals(roomPut.getRoomType(),room1ActualData.getRoomType());
            assertEquals(roomPut.getPrice(),room1ActualData.getPrice());

            //5.Validation
            ObjectMapper obj=new ObjectMapper();

            Room1 room2ActualData=obj.readValue(response.asString(),Room1.class);
            assertEquals(roomPut.getPrice(),room2ActualData.getPrice());
            assertEquals(roomPut.getDescription(),room2ActualData.getDescription());
            assertEquals(roomPut.getRoomNumber(),room2ActualData.getRoomNumber());

            //6.Validation:
            Gson gson=new Gson();
            Room1 room3ActualData=gson.fromJson(response.asString(),Room1.class);
            assertEquals(roomPut.getPrice(),room3ActualData.getPrice());
            assertEquals(roomPut.getDescription(),room3ActualData.getDescription());
            assertEquals(roomPut.getRoomNumber(),room3ActualData.getRoomNumber());

            Scenario Outline: Delete rooms
            Given kullanici Delete request eder "<id>"
            Then delete validation

            Examples: test data(ids)
                    |id|
      |180677|
        }
}
*/