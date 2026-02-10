package payloadBuilder;

import org.json.simple.JSONObject;

public class weatherStationPayload {
    public static JSONObject registerWeatherStationPayload(String external_id, String name, String latitude, String longitude, String altitude){
        JSONObject registerWeatherStation = new JSONObject();
        registerWeatherStation.put("external_id",external_id);
        registerWeatherStation.put("name",name);
        registerWeatherStation.put("latitude",latitude);
        registerWeatherStation.put("longitude",longitude);
        registerWeatherStation.put("altitude",altitude);

        return registerWeatherStation;
    }

    public static JSONObject getWeatherStationPayload(String external_id, String name, String latitude, String longitude, String altitude){
        JSONObject getWeatherStation = new JSONObject();
        getWeatherStation.put("external_id",external_id);
        getWeatherStation.put("name",name);
        getWeatherStation.put("latitude",latitude);
        getWeatherStation.put("longitude",longitude);
        getWeatherStation.put("altitude",altitude);

        return getWeatherStation;
    }

     public static JSONObject updateWeatherStationPayload(String external_id, String name, String latitude, String longitude, String altitude){
        JSONObject updateWeatherStation = new JSONObject();
        updateWeatherStation.put("external_id",external_id);
        updateWeatherStation.put("name",name);
        updateWeatherStation.put("latitude",latitude);
        updateWeatherStation.put("longitude",longitude);
        updateWeatherStation.put("altitude",altitude);

        return updateWeatherStation;
    }

    public static JSONObject deleteWeatherStationPayload(String external_id, String name, String latitude, String longitude, String altitude){
        JSONObject deleteWeatherStation = new JSONObject();
        deleteWeatherStation.put("external_id",external_id);
        deleteWeatherStation.put("name",name);
        deleteWeatherStation.put("latitude",latitude);
        deleteWeatherStation.put("longitude",longitude);
        deleteWeatherStation.put("altitude",altitude);

        return deleteWeatherStation;
    }

}
