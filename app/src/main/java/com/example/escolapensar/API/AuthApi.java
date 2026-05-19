//package com.example.escolapensar.API;
//import com.google.gson.JsonObject;
//
//import java.io.IOException;
//
//import okhttp3.Request;
//import okhttp3.Response;
//
///** Chamadas à API de autenticação (FastAPI): JWT + Emergent Google. */
//
//public class AuthApi {
//    public static class LoginResult {
//        public String token;
//        public String role;
//        public String nome;
//        public String user_id;
//        public String email;
//    }
//
//    public static LoginResult login(String identificador, String senha) throws IOException {
//        JsonObject body = new JsonObject();
//        body.addProperty("identificador", identificador);
//        body.addProperty("senha", senha);
//        Request req = new Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/auth/login")
//                .post(ApiClient.jsonBody(body))
//                .build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) throw new IOException("Login falhou: " + res.code());
//            JsonObject json = ApiClient.gson.fromJson(res.body().string(), JsonObject.class);
//            LoginResult r = new LoginResult();
//            r.token = json.get("token").getAsString();
//            JsonObject u = json.getAsJsonObject("user");
//            r.role = u.get("role").getAsString();
//            r.nome = u.get("nome").getAsString();
//            r.user_id = u.get("user_id").getAsString();
//            r.email = u.has("email") && !u.get("email").isJsonNull() ? u.get("email").getAsString() : null;
//            return r;
//        }
//    }
//
//    /** Troca session_id do Emergent Google Auth pelo JWT do nosso backend */
//    public static LoginResult googleSession(String sessionId) throws IOException {
//        JsonObject body = new JsonObject();
//        body.addProperty("session_id", sessionId);
//        Request req = new Request.Builder()
//                .url(ApiClient.BASE_URL + "/api/auth/google/session")
//                .post(ApiClient.jsonBody(body))
//                .build();
//        try (Response res = ApiClient.client().newCall(req).execute()) {
//            if (!res.isSuccessful()) throw new IOException("Google Auth falhou: " + res.code());
//            JsonObject json = ApiClient.gson.fromJson(res.body().string(), JsonObject.class);
//            LoginResult r = new LoginResult();
//            r.token = json.get("token").getAsString();
//            JsonObject u = json.getAsJsonObject("user");
//            r.role = u.get("role").getAsString();
//            r.nome = u.get("nome").getAsString();
//            r.user_id = u.get("user_id").getAsString();
//            return r;
//        }
//    }
//}
