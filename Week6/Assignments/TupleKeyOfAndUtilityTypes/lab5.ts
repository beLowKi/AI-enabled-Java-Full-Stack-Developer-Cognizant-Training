interface Vehicle {
    id?: number,
    brand: string,
    model: string
}

type RequiredVehicle = Required<Vehicle>;
type ReadonlyVehicle = Readonly<Vehicle>;

const v : ReadonlyVehicle = {
    id: 100,
    brand: "Car",
    model: "Car Model"
};

// Error: Cannot assign to 'brand' because it is a read-only property.
// v.brand = "Car 2";
