
The "as const" assertion in TypeScript tells it to infer the narrowest possible type: literals stay literals, arrays become readonly tuples, and every property becomes readonly.

~~~typescript
const config = {
	env: "prod",
	retries: 3,
} as const;
// Both properties become readonly

// becomes readonly of type ["admin", "editor"]
const roles = ["admin", "editor"] as const;
~~~