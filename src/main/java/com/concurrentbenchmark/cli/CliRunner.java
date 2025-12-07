package com.concurrentbenchmark.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.concurrentbenchmark.dto.BenchmarkRequest;
import com.concurrentbenchmark.dto.BenchmarkResponse;
import com.concurrentbenchmark.dto.ModeInfoDTO;
import com.concurrentbenchmark.service.BenchmarkService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CLI entry to execute benchmark operations without starting a web server.
 * Commands:
 *  - modes
 *  - start --tasks N --threads M --taskType PRIMES|MATRIX|HASH [--executorType FIXED|CACHED]
 *  - result
 */
@Component
public class CliRunner implements CommandLineRunner {

    private final BenchmarkService benchmarkService;
    private final ObjectMapper mapper = new ObjectMapper();

    public CliRunner(BenchmarkService benchmarkService) {
        this.benchmarkService = benchmarkService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (args == null || args.length == 0) {
            printHelp();
            return;
        }
        // Support HTTP-like shorthand: e.g. "POST" "/benchmark/start?tasks=50&threads=8"
        if (isHttpLike(args)) {
            handleHttpLike(args[0], args[1]);
            return;
        }
        String command = args[0].toLowerCase();
        switch (command) {
            case "modes" -> handleModes();
            case "start" -> handleStart(parseOptions(args));
            case "result" -> handleResult();
            case "help" -> printHelp();
            default -> {
                System.err.println("Unknown command: " + command);
                printHelp();
            }
        }
    }

    private void handleModes() throws Exception {
        List<ModeInfoDTO> modes = benchmarkService.getModes();
        System.out.println(mapper.writeValueAsString(modes));
    }

    private void handleStart(Map<String, String> opts) throws Exception {
        int tasks = parseInt(opts.getOrDefault("tasks", "50"));
        int threads = parseInt(opts.getOrDefault("threads", "4"));
        String taskType = opts.getOrDefault("taskType", "PRIMES");
        String executorType = opts.getOrDefault("executorType", "FIXED");
        BenchmarkRequest req = new BenchmarkRequest(tasks, threads, taskType, executorType);
        BenchmarkResponse resp = benchmarkService.startBenchmark(req);
        System.out.println(mapper.writeValueAsString(resp));
    }

    private void handleResult() throws Exception {
        Optional<BenchmarkResponse> last = benchmarkService.getLastResult();
        if (last.isPresent()) {
            System.out.println(mapper.writeValueAsString(last.get()));
        } else {
            System.out.println("null");
        }
    }

    private boolean isHttpLike(String[] args) {
        if (args.length < 2) return false;
        String m = args[0];
        return ("GET".equalsIgnoreCase(m) || "POST".equalsIgnoreCase(m)) && args[1].startsWith("/");
    }

    private void handleHttpLike(String method, String pathAndQuery) throws Exception {
        String path = pathAndQuery;
        String query = "";
        int idx = pathAndQuery.indexOf('?');
        if (idx >= 0) {
            path = pathAndQuery.substring(0, idx);
            query = pathAndQuery.substring(idx + 1);
        }
        Map<String, String> q = parseQuery(query);
        if ("GET".equalsIgnoreCase(method) && "/benchmark/modes".equals(path)) {
            handleModes();
            return;
        }
        if ("GET".equalsIgnoreCase(method) && "/benchmark/result".equals(path)) {
            handleResult();
            return;
        }
        if ("POST".equalsIgnoreCase(method) && "/benchmark/start".equals(path)) {
            Map<String, String> opts = new HashMap<>();
            opts.put("tasks", q.getOrDefault("tasks", "50"));
            opts.put("threads", q.getOrDefault("threads", "4"));
            opts.put("taskType", q.getOrDefault("taskType", "PRIMES"));
            opts.put("executorType", q.getOrDefault("executorType", "FIXED"));
            handleStart(opts);
            return;
        }
        System.err.println("Unsupported HTTP-like command: " + method + " " + pathAndQuery);
        printHelp();
    }

    private Map<String, String> parseOptions(String[] args) {
        Map<String, String> map = new HashMap<>();
        for (int i = 1; i < args.length; i++) {
            String a = args[i];
            if (a.startsWith("--")) {
                String key = a.substring(2);
                if (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                    map.put(key, args[++i]);
                } else {
                    map.put(key, "true");
                }
            }
        }
        return map;
    }

    private Map<String, String> parseQuery(String query) {
        Map<String, String> map = new HashMap<>();
        if (query == null || query.isEmpty()) return map;
        String[] pairs = query.split("&");
        for (String p : pairs) {
            int eq = p.indexOf('=');
            if (eq > 0) {
                String k = p.substring(0, eq);
                String v = p.substring(eq + 1);
                map.put(k, v);
            } else if (!p.isEmpty()) {
                map.put(p, "true");
            }
        }
        return map;
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 1; }
    }

    private void printHelp() {
        System.out.println("Commands:\n" +
                "  modes\n" +
                "  start --tasks N --threads M --taskType PRIMES|MATRIX|HASH [--executorType FIXED|CACHED]\n" +
                "  result\n");
    }
}


