package com.alexxwhite.jdscoring;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * location
 * salary
 *
 * graph: horiz - score, vert - salary, size - same
 *
 */
@Component
public class TextProcessor {

    public List<String> prepareJD(List<String> jdSource) {

        jdSource = jdSource.stream()
                .map(r->r.replace("(", ""))
                .map(r->r.replace(")", ""))
                .map(r->encodeForHtml(r))
                .collect(Collectors.toList());

        jdSource.removeIf(e->e.isEmpty() || e == null || e.length() == 1);

        return jdSource;
    }

    public List<String> splitText(final String bitText) {
        return Arrays.asList(bitText.split("\\s*[/,;:.\n]\\s*"));
    }

    public List<String> splitTextByLines(final String bitText) {
        return Arrays.asList(bitText.split("\\s*[\r?\n]\\s*"));
    }

    public String encodeForHtml(String input) {
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;")
                .replace("\\", "&#92;")
                .replace("/", "&#47;");
    }

    public UUID getUUIDbyText(StringBuilder sb) {
        return generateUUID(sb.toString());
    }

    private static UUID generateUUID(String text) {
        try {
            MessageDigest salt = MessageDigest.getInstance("MD5");
            salt.update(text.getBytes());
            byte[] hashedBytes = salt.digest();

            // Use bytes from the hash to populate the UUID.
            ByteBuffer bb = ByteBuffer.wrap(hashedBytes);
            long high = bb.getLong();
            long low = bb.getLong();

            return new UUID(high, low);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("No MD5 algorithm available!", e);
        }
    }

}
