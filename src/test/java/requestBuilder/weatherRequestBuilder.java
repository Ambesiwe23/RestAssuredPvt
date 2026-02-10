package requestBuilder;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static Common.BaseURI.baseUrl;

public class weatherRequestBuilder {

    static String stationId;

    public static Response registerWeatherStationResponse(String external_id, String name, String latitude, String longitude, String altitude){
        Response response = RestAssured.given()
                .baseUri(baseUrl)
                .basePath("/stations")
                .header("Content-Type", "application/json")
                .log().all()
                .body(payloadBuilder.weatherStationPayload.registerWeatherStationPayload(external_id,name,latitude,longitude,altitude))
                .post()
                .then()
                .extract().response();

return response;
    }
}
