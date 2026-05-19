//package com.example.escolapensar.API;
//import android.content.Context;
//
//import com.google.gson.Gson;
//
//import java.io.IOException;
//import java.util.concurrent.TimeUnit;
//
//import okhttp3.Interceptor;
//import okhttp3.MediaType;
//import okhttp3.OkHttpClient;
//import okhttp3.Request;
//import okhttp3.RequestBody;
//import okhttp3.Response;
//
//public class ApiClient {
//    public static String BASE_URL = "https://d9902910-67c3-49dd-a72b-c3aff4db44a7.preview.emergentagent.com";
//
//    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
//    public static final Gson gson = new Gson();
//    private static OkHttpClient client;
//    private static Context appContext;
//
//    public static void init(Context ctx) {
//        appContext = ctx.getApplicationContext();
//    }
//
//    public static OkHttpClient client() {
//        if (client == null) {
//            client = new OkHttpClient.Builder()
//                    .connectTimeout(15, TimeUnit.SECONDS)
//                    .readTimeout(30, TimeUnit.SECONDS)
//                    .addInterceptor(new AuthInterceptor())
//                    .build();
//        }
//        return client;
//    }
//
//    public static void saveToken(Context ctx, String token) {
//        ctx.getSharedPreferences("ep_api", Context.MODE_PRIVATE)
//                .edit().putString("jwt", token).apply();
//    }
//
//    public static String getToken(Context ctx) {
//        return ctx.getSharedPreferences("ep_api", Context.MODE_PRIVATE).getString("jwt", null);
//    }
//
//    public static void clearToken(Context ctx) {
//        ctx.getSharedPreferences("ep_api", Context.MODE_PRIVATE).edit().remove("jwt").apply();
//    }
//
//    public static RequestBody jsonBody(Object obj) {
//        return RequestBody.create(gson.toJson(obj), JSON);
//    }
//
//    private static class AuthInterceptor implements Interceptor {
//        @Override
//        public Response intercept(Chain chain) throws IOException {
//            Request original = chain.request();
//            Request.Builder b = original.newBuilder();
//            if (appContext != null) {
//                String tok = getToken(appContext);
//                if (tok != null && original.header("Authorization") == null) {
//                    b.header("Authorization", "Bearer " + tok);
//                }
//            }
//            return chain.proceed(b.build());
//        }
//    }
//}
