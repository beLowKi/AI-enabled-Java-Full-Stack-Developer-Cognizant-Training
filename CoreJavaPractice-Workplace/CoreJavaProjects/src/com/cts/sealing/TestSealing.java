package com.cts.sealing;

public class TestSealing {
    public static void main(String[] args) {
        Vehicle car = new Car("Sedan", 4);
        Vehicle motorcycle = new Motorcycle("Sport Bike", 600);

        System.out.println(car.describe());
        System.out.println(motorcycle.describe());

        Printable text = new TextContent("Sealed interfaces restrict implementations.");
        Printable image = new ImageContent("vehicle.png");

        System.out.println(text.print());
        System.out.println(image.print());

        // Records implement sealed interfaces and benefit from concise data carriers.
        if (text instanceof TextContent record) {
            System.out.println("Record text: " + record.text());
        }
    }
}
