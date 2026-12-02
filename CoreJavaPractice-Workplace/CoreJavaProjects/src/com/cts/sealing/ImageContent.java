package com.cts.sealing;

public final class ImageContent implements Printable {
    private final String fileName;

    public ImageContent(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String print() {
        return "Image: " + fileName;
    }
}
