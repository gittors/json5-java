package de.marhali.json5;

import de.marhali.json5.stream.Json5Lexer;
import de.marhali.json5.stream.Json5Parser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class TestJson {
    private Json5 json5;

    @BeforeEach
    void setup() {
        json5 = Json5.builder(builder ->
                builder.allowInvalidSurrogate().quoteSingle().indentFactor(2).build());
    }

    /**
     * 测试json文件有单行注释，自动去掉注释
     * @throws IOException
     */
    @Test
    public void testJson() throws IOException {
        String json = getTestResourceContent("test1.json5");
        Json5Options options = new Json5Options(true, true, false, 0);
        Json5Lexer lexer = new Json5Lexer(new StringReader(json), options);
        Json5Element parse = Json5Parser.parse(lexer);
        String serialize = json5.serialize(parse);
        System.out.println("serialize: "+ serialize);
    }

    private String getTestResourceContent(String fileName) throws IOException {
        try (BufferedInputStream bis = new BufferedInputStream(getTestResource(fileName))) {
            ByteArrayOutputStream buf = new ByteArrayOutputStream();
            for (int result = bis.read(); result != -1; result = bis.read()) {
                buf.write((byte) result);
            }
            return buf.toString(StandardCharsets.UTF_8);
        }
    }

    private InputStream getTestResource(String fileName) {
        return Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName);
    }
}
