package com.cts.sealing;

public sealed interface Printable permits TextContent, ImageContent {
    String print();
}
