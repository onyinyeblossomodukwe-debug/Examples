
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════╗
 *  BLOSSOM EATS — Java Web Server (Main Class)
 *  Serves the food website + handles API requests.
 * ╚══════════════════════════════════════════════════════╝
 *
 * HOW TO RUN:
 *   1. Place this file alongside food_website.html
 *   2. Compile:  javac Main.java
 *   3. Run:      java Main
 *   4. Open:     http://localhost:8080
 */
public class main {

    // ── Server configuration ──────────────────────────────
    static final int    PORT        = 8080;
    static final String SITE_TITLE  = "BLOSSOM EATS";
    static final String HTML_FILE   = "food_website.html";   // path to your HTML file

    // ── In-memory reservation store ───────────────────────
    static final List<Reservation> reservations = new ArrayList<>();

    // ── In-memory dish catalogue ──────────────────────────
    static final List<Dish> menu = Arrays.asList(
        new Dish(1, "Truffle Tagliatelle",      "Hand-rolled pasta with black truffle, aged parmesan & brown butter.",          38.00, "Italian",       "Chef's Pick", "🍝"),
        new Dish(2, "Golden Risotto",           "Carnaroli rice with Milanese saffron, osso buco ragù & gremolata.",            42.00, "Italian",       "Signature",   "🍚"),
        new Dish(3, "Miso-Glazed Salmon",        "Atlantic salmon, white miso glaze, sesame broccolini & pickled ginger.",       44.00, "Asian",         "Seasonal",    "🐟"),
        new Dish(4, "Lamb Tagine",               "Slow-braised lamb shoulder, preserved lemon, apricot & fragrant couscous.",    49.00, "Mediterranean", "Popular",     "🍲"),
        new Dish(5, "Burrata & Heirloom Tomato", "Pugliese burrata, heirloom tomatoes, basil oil & sourdough crostini.",        22.00, "Italian",       "Starter",     "🧀"),
        new Dish(6, "Chocolate Fondant",         "Dark Valrhona chocolate, salted caramel core & Madagascar vanilla gelato.",    18.00, "Desserts",      "Dessert",     "🍫")
    );

    // ─────────────────────────────────────────────────────
    //  MAIN ENTRY POINT
    // ─────────────────────────────────────────────────────
    public static void main(String[] args) throws IOException {
    }

        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        // Route table
        server.createContext("/",            new IndexHandler());
        server.createContext("/api/menu",    new MenuHandler());
        server.createContext("/api/reserve", new ReservationHandler());
        server.createContext("/api/health",  new HealthHandler());

        server.setExecutor(null); // default executor
        server.start();

        printBanner();
    }

    // ─────────────────────────────────────────────────────
    //  HANDLER: "/"  → serve food_website.html
    // ─────────────────────────────────────────────────────
    class IndexHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "text/plain", "Method Not Allowed");
                return;
            }
            try {
                URI HTML_FILE;
                byte[] html = Files.readAllBytes(Paths.get(HTML_FILE));
                exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, html.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(html);
                }
            } catch (IOException e) {
                // If HTML file not found, serve a minimal fallback
                String fallback = "<h1>BLOSSOM EATS</h1><p>Place food_website.html next to Main.java and restart.</p>";
                sendResponse(exchange, 200, "text/html", fallback);
            }
        }

        private void sendResponse(HttpExchange exchange, int i, String string, String string2) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'sendResponse'");
        }
    }

    // ─────────────────────────────────────────────────────
    //  HANDLER: GET /api/menu  → return dish list as JSON
    //           GET /api/menu?category=Italian  → filtered
    // ─────────────────────────────────────────────────────
    class MenuHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            setCors(exchange);
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }

            // Parse optional ?category= query param
            String query    = exchange.getRequestURI().getQuery();
            String category = null;
            if (query != null && query.startsWith("category=")) {
                category = query.substring(9).replace("%20", " ").trim();
            }

            List<Dish> result = new ArrayList<>();
            Dish[] menu;
            for (Dish d : menu) {
                if (category == null || d.category.equalsIgnoreCase(category)) {
                    result.add(d);
                }
            }

            sendResponse(exchange, 200, "application/json", dishesToJson(result));
            log("GET /api/menu" + (category != null ? "?category=" + category : "") + " → " + result.size() + " dishes");
        }

        private String dishesToJson(List<Dish> result) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'dishesToJson'");
        }

        private void log(String string) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'log'");
        }

        private void sendResponse(HttpExchange exchange, int i, String string, String string2) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'sendResponse'");
        }

        private void setCors(HttpExchange exchange) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'setCors'");
        }
    }

    // ─────────────────────────────────────────────────────
    //  HANDLER: POST /api/reserve  → accept reservation JSON
    // ─────────────────────────────────────────────────────
    class ReservationHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            setCors(exchange);

            // Preflight
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }

            String body = readBody(exchange);
            Reservation res = parseReservation(body);

            if (res.firstName.isEmpty() || res.date.isEmpty()) {
                sendResponse(exchange, 400, "application/json",
                    "{\"success\":false,\"message\":\"firstName and date are required.\"}");
                return;
            }

            List<Reservation> reservations;
            res.id = reservations.size() + 1;
            reservations.add(res);

            String json = String.format(
                "{\"success\":true,\"message\":\"Reservation confirmed!\",\"id\":%d,\"name\":\"%s %s\",\"date\":\"%s\",\"time\":\"%s\",\"guests\":%d}",
                res.id, res.firstName, res.lastName, res.date, res.time, res.guests
            );
            sendResponse(exchange, 201, "application/json", json);
            log("POST /api/reserve → #" + res.id + " for " + res.firstName + " " + res.lastName + " on " + res.date);
        }

        private Reservation parseReservation(String body) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'parseReservation'");
        }

        private String readBody(HttpExchange exchange) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'readBody'");
        }

        private void sendResponse(HttpExchange exchange, int i, String string, String string2) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'sendResponse'");
        }

        private void setCors(HttpExchange exchange) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'setCors'");
        }

        private void log(String msg) {
            main.log(msg);
        }
    }

    // ─────────────────────────────────────────────────────
    //  HANDLER: GET /api/health  → simple health check
    // ─────────────────────────────────────────────────────
    static class HealthHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String json = String.format(
                "{\"status\":\"UP\",\"service\":\"%s\",\"port\":%d,\"reservations\":%d,\"menuItems\":%d}",
                SITE_TITLE, PORT, reservations.size(), menu.size()
            );
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    // ─────────────────────────────────────────────────────
    //  DATA MODELS
    // ─────────────────────────────────────────────────────
    static class Dish {
        int    id;
        String name, description, category, tag, emoji;
        double price;

        Dish(int id, String name, String description, double price,
             String category, String tag, String emoji) {
            this.id = id; this.name = name; this.description = description;
            this.price = price; this.category = category;
            this.tag = tag; this.emoji = emoji;
        }
    }

    static class Reservation {
        int    id, guests;
        String firstName, lastName, date, time;

        Reservation() {
            this.firstName = ""; this.lastName = "";
            this.date = ""; this.time = "7:00 PM"; this.guests = 2;
        }
    }

    // ─────────────────────────────────────────────────────
    //  UTILITY HELPERS
    // ─────────────────────────────────────────────────────

    /** Send a plain text or JSON response. */
    static void sendResponse(HttpExchange ex, int code, String contentType, String body) throws IOException {
        byte[] bytes = body.getBytes("UTF-8");
        ex.getResponseHeaders().set("Content-Type", contentType + "; charset=UTF-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(bytes); }
    }

    /** Set permissive CORS headers (fine for local dev). */
    static void setCors(HttpExchange ex) {
        ex.getResponseHeaders().set("Access-Control-Allow-Origin",  "*");
        ex.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        ex.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    /** Read the full request body as a String. */
    static String readBody(HttpExchange ex) throws IOException {
        try (InputStream is = ex.getRequestBody();
             Scanner sc = new Scanner(is, "UTF-8")) {
            sc.useDelimiter("\\A");
            return sc.hasNext() ? sc.next() : "";
        }
    }

    /** Very lightweight JSON → Reservation parser (no external libraries needed). */
    static Reservation parseReservation(String json) {
        Reservation r = new Reservation();
        r.firstName = extractJson(json, "firstName");
        r.lastName  = extractJson(json, "lastName");
        r.date      = extractJson(json, "date");
        r.time      = extractJson(json, "time");
        try { r.guests = Integer.parseInt(extractJson(json, "guests")); } catch (Exception ignored) {}
        return r;
    }

    /** Pull a string value from a simple flat JSON object. */
    static String extractJson(String json, String key) {
        String search = "\"" + key + "\"";
        int idx = json.indexOf(search);
        if (idx < 0) return "";
        int colon = json.indexOf(":", idx + search.length());
        if (colon < 0) return "";
        int start = json.indexOf("\"", colon + 1);
        if (start < 0) {
            // numeric value
            int numStart = colon + 1;
            while (numStart < json.length() && !Character.isDigit(json.charAt(numStart))) numStart++;
            int numEnd = numStart;
            while (numEnd < json.length() && (Character.isDigit(json.charAt(numEnd)) || json.charAt(numEnd) == '.')) numEnd++;
            return json.substring(numStart, numEnd).trim();
        }
        int end = json.indexOf("\"", start + 1);
        return end > start ? json.substring(start + 1, end) : "";
    }

    /** Serialize a list of Dish objects to a JSON array string. */
    static String dishesToJson(List<Dish> dishes) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < dishes.size(); i++) {
            Dish d = dishes.get(i);
            sb.append(String.format(
                "{\"id\":%d,\"name\":\"%s\",\"description\":\"%s\",\"price\":%.2f,\"category\":\"%s\",\"tag\":\"%s\",\"emoji\":\"%s\"}",
                d.id, d.name, d.description, d.price, d.category, d.tag, d.emoji
            ));
            if (i < dishes.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    /** Console logger with timestamp. */
    static void log(String msg) {
        System.out.printf("[%s] %s%n", new java.util.Date(), msg);
    }

    /** Print startup banner to console. */
    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║   🍽️  BLOSSOM EATS — Server Started     ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.printf ("  ║   Website  →  http://localhost:%d            ║%n", PORT);
        System.out.printf ("  ║   Menu API →  http://localhost:%d/api/menu   ║%n", PORT);
        System.out.printf ("  ║   Reserve  →  POST /api/reserve              ║%n");
        System.out.printf ("  ║   Health   →  http://localhost:%d/api/health ║%n", PORT);
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║   Press Ctrl+C to stop the server            ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }
}