package com.dhruv.portfolio_agent.knowledge;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;
import org.springframework.util.StreamUtils;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
public class KnowledgeLoader {

    private final Map<String, String> files = new HashMap<>();

    public KnowledgeLoader() throws IOException {
        Resource[] resources = (Resource[]) new PathMatchingResourcePatternResolver()
                .getResources("classpath:knowledge/*.md");

        for (Resource r : resources) {
            try (InputStream in = r.getInputStream()) {
                String text = StreamUtils.copyToString(in, StandardCharsets.UTF_8);
                files.put(r.getFilename(), text);
            }

        }
        System.out.println("Loaded: " + files.keySet());


    }
    public String getCore() {
        return files.get("core.md");
    }

    public String getFile(String name) {
        return files.get(name);
    }



}
