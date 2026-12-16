
// Widens to "string" Type
let status = "ACTIVE";
console.log(`Application status: ${status}; \t\tType: ${typeof status}`);

status = "DEACTIVATED"
console.log(`Application status: ${status}; \tType: ${typeof status}`);

const env = "prod";
console.log(`Environment: ${env};\t\t\tType: ${typeof env}`);

const config = {
    env: "prod",
    retries: 3
} as const;

console.log(`Config: ${JSON.stringify(config)};\tType: ${typeof config}`);

// Error: Cannot assign to 'env' because it is a read-only property.
// "as const" makes the type of config readonly and its properties of literal type
// config.env = "dev";
