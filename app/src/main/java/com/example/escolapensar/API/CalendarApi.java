//package com.example.escolapensar.API;
//
//import com.google.gson.JsonArray;
//import com.google.gson.JsonObject;
//
//import java.io.IOException;
//
//import okhttp3.Request;
//import okhttp3.Response;
//
//public class CalendarApi {
//    public static String getAuthUrl() throws IOException {
//        Request req = new PixelCopy.Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/calendar/auth/url")
//                .get().build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) throw new IOException("Erro auth-url: " + res.code() + " " + res.body().string());
//            JsonObject json = ApiClient.gson.fromJson(res.body().string(), JsonObject.class);
//            return json.get("authorization_url").getAsString();
//        }
//    }
//
//    public static JsonArray listEvents() throws IOException {
//        Request req = new Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/calendar/events")
//                .get().build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) throw new IOException("Erro listar eventos: " + res.code());
//            return ApiClient.gson.fromJson(res.body().string(), JsonArray.class);
//        }
//    }
//
//    public static JsonObject createEvent(String summary, String startIso, String endIso, String description, String colorId) throws IOException {
//        JsonObject body = new JsonObject();
//        body.addProperty("summary", summary);
//        body.addProperty("start", startIso);
//        body.addProperty("end", endIso);
//        if (description != null) body.addProperty("description", description);
//        if (colorId != null) body.addProperty("color_id", colorId);
//        Request req = new Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/calendar/events")
//                .post(ApiClient.jsonBody(body)).build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) throw new IOException("Erro criar evento: " + res.code());
//            return ApiClient.gson.fromJson(res.body().string(), JsonObject.class);
//        }
//    }
//
//    public static boolean isConfigured() throws IOException {
//        Request req = new Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/calendar/status")
//                .get().build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) return false;
//            JsonObject json = ApiClient.gson.fromJson(res.body().string(), JsonObject.class);
//            return json.has("configured") && json.get("configured").getAsBoolean()
//                    && json.has("connected") && json.get("connected").getAsBoolean();
//        }
//    }
//}
