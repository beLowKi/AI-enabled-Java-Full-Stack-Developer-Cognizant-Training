package com.cts.sealing;

public record TextContent(String text) implements Printable {
    @Override
    public String print() {
        return "Text: " + text;
    }
}
