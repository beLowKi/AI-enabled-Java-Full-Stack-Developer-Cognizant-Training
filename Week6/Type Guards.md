
These are runtime checks that TypeScript understands. A wide type (union or unknown) is narrowed to a specific one. For example:

~~~typescript
let foo: unknown;

... 

if (typeof foo == "string") {
	// This won't show error because prior type guard
	// tells TypeScript compiler that "foo" will be a string here
	console.log(foo.toUpperCase();
}

~~~

| Guard         | Use it for                                    | Example                |
| ------------- | --------------------------------------------- | ---------------------- |
| typeof        | Getting primitive type of value               | typeof foo == "string" |
| instanceof    |                                               | foo instanceof Dog     |
| in            | Checking if a property exists in a type union | "id" in employee       |
| Equality      | Literal values, null, undefined               |                        |
| Truthiness    |                                               |                        |
| Array.isArray |                                               |                        |
