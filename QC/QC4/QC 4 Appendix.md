
Important terms for the HTML, CSS, JavaScript, TypeScript, and Angular study guide.

## HTML

| Term               | Definition                                                                                                                                                     |
| ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| HTML               | HyperText Markup Language; the standard markup language used to structure content on the web.                                                                  |
| Element            | A document building block, usually consisting of a start tag, content, and an end tag; some elements are void.                                                 |
| Attribute          | A name/value setting in an element's start tag that provides additional information or behavior.                                                               |
| Semantic HTML      | Markup that communicates the meaning and purpose of content, such as `<nav>`, `<main>`, and `<article>`.                                                       |
| Document structure | The conventional `<!doctype html>`, `<html>`, `<head>`, and `<body>` framework of an HTML document.                                                            |
| Metadata           | Information about a document, commonly placed in `<head>` using elements such as `<title>` and `<meta>`.                                                       |
| Heading hierarchy  | The ordered heading structure from `<h1>` through `<h6>` that communicates sections and their nesting.                                                         |
| Landmark element   | A semantic region such as `<header>`, `<nav>`, `<main>`, `<aside>`, or `<footer>` that helps users navigate a page.                                            |
| Anchor             | The `<a>` element that links to another resource or to a location within the current document.                                                                 |
| URL                | Uniform Resource Locator; an address identifying a resource and its retrieval location.                                                                        |
| Relative URL       | A URL resolved relative to the current document or a specified base URL.                                                                                       |
| Form               | A `<form>` element that groups controls and submits user-provided data.                                                                                        |
| Form control       | An input, select, textarea, or button through which a user views or supplies data.                                                                             |
| Label              | A `<label>` that names a form control and can enlarge its clickable target when correctly associated.                                                          |
| Native validation  | Browser validation based on attributes such as `required`, `type`, `min`, `max`, and `pattern`.                                                                |
| Accessible name    | The name assistive technology uses to identify a control, usually provided by visible text, a label, or an ARIA attribute.                                     |
| ARIA               | Accessible Rich Internet Applications attributes that add accessibility semantics when native HTML is insufficient. Prefer native semantic HTML when possible. |
| Alternative text   | The `alt` text for an image; it conveys the image's relevant information or is empty for decorative images.                                                    |
| Responsive image   | An image selected for different viewport sizes or resolutions using `<picture>`, `srcset`, and `sizes`.                                                        |
| Table              | Tabular data marked up with elements such as `<table>`, `<th>`, and `<td>`; use headers and captions to expose relationships.                                  |
| DOM                | Document Object Model; the browser's tree-shaped, programmable representation of an HTML document.                                                             |

## CSS

| Term                   | Definition                                                                                                                              |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| CSS                    | Cascading Style Sheets; the language that controls the presentation and layout of documents.                                            |
| Rule set               | A selector followed by a declaration block containing one or more property/value declarations.                                          |
| Selector               | A pattern that identifies which elements a CSS rule can style.                                                                          |
| Declaration            | A CSS property and value, such as `color: navy;`.                                                                                       |
| Cascade                | The algorithm that resolves competing declarations using origin, importance, layer, specificity, and source order.                      |
| Specificity            | A selector weight used by the cascade to resolve certain conflicts; IDs outweigh classes, which outweigh type selectors.                |
| Inheritance            | The process by which some CSS properties pass from an element to its descendants unless overridden.                                     |
| Box model              | The layout model comprising content, padding, border, and margin; `box-sizing: border-box` includes padding and border in the set size. |
| Display                | The `display` property controls an element's outer and inner layout behavior, for example `block`, `inline`, `flex`, or `grid`.         |
| Flexbox                | A one-dimensional layout model for aligning and distributing items along a row or column.                                               |
| CSS Grid               | A two-dimensional layout system for arranging content in rows and columns.                                                              |
| Normal flow            | The browser's default placement of inline and block-level content before other layout mechanisms are applied.                           |
| Positioning            | CSS placement modes such as `static`, `relative`, `absolute`, `fixed`, and `sticky`.                                                    |
| Media query            | A conditional CSS rule that applies styles based on viewport or device characteristics.                                                 |
| Responsive design      | Designing layouts and content to work across screen sizes, orientations, and input methods.                                             |
| Pseudo-class           | A selector for an element state or condition, such as `:hover`, `:focus-visible`, or `:checked`.                                        |
| Pseudo-element         | A selector for a generated or specific part of an element, such as `::before` or `::first-letter`.                                      |
| CSS custom property    | A reusable, cascading variable declared with `--name` and read with `var(--name)`.                                                      |
| Stacking context       | A self-contained layer-ordering context that controls how positioned and transformed elements stack.                                    |
| Accessible focus style | A visible indication of keyboard focus that helps users identify the currently focused control.                                         |
| BEM                    | Block Element Modifier, a CSS class-naming convention for expressing component structure and variations.                                |

## JavaScript

| Term               | Definition                                                                                                                               |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| JavaScript         | A dynamic programming language standardized as ECMAScript and widely used in browsers and servers.                                       |
| ECMAScript         | The language specification that defines JavaScript syntax and core behavior.                                                             |
| Primitive          | An immutable value type such as `string`, `number`, `bigint`, `boolean`, `undefined`, `symbol`, or `null`.                               |
| Reference type     | An object value accessed through a reference; objects, arrays, and functions are reference types.                                        |
| Type coercion      | Conversion between types, either implicit through language operations or explicit through conversion functions.                          |
| Strict equality    | The `===` operator, which compares without performing type coercion.                                                                     |
| Scope              | The region of code in which an identifier can be accessed; JavaScript includes global, function, and block scope.                        |
| Closure            | A function bundled with access to variables from its lexical outer scope, even after that outer function has returned.                   |
| Hoisting           | The behavior where declarations are processed before execution; `let` and `const` remain inaccessible in their temporal dead zone.       |
| Temporal Dead Zone | The period from entering a scope until a `let` or `const` declaration is initialized, during which access throws a `ReferenceError`.     |
| `this`             | A value determined by how a function is called, except arrow functions, which capture `this` lexically.                                  |
| Callback           | A function passed to another function to be called later or when an operation completes.                                                 |
| Array methods      | Built-ins such as `map`, `filter`, `reduce`, `find`, and `forEach` for transforming, selecting, or processing arrays.                    |
| Destructuring      | Syntax that extracts values from arrays or properties from objects into variables.                                                       |
| Spread syntax      | `...` syntax that expands iterable values or object properties into another expression.                                                  |
| Rest parameter     | `...` syntax that collects remaining function arguments into an array.                                                                   |
| DOM event          | A browser notification of an interaction or occurrence, such as a click, input, or submit.                                               |
| Event bubbling     | Event propagation from the target up through its ancestors; most event listeners use this phase by default.                              |
| Event delegation   | Handling events for multiple descendants through a listener on a common ancestor, often using `event.target`.                            |
| `preventDefault()` | An event method that cancels the browser's default action when that action is cancelable.                                                |
| Promise            | An object representing the eventual fulfillment or rejection of an asynchronous operation.                                               |
| `async` / `await`  | Syntax for writing Promise-based asynchronous code in a sequential style; `await` pauses the async function, not the whole thread.       |
| Fetch API          | The browser API for making HTTP requests; it returns a Promise and does not reject solely because the response is an HTTP error status.  |
| JSON               | JavaScript Object Notation; a text data format commonly used for exchanging structured data.                                             |
| Web Storage        | Browser key/value storage: `localStorage` persists across sessions while `sessionStorage` is scoped to a tab session.                    |
| ES module          | A JavaScript module that shares code through `export` and `import` declarations.                                                         |
| Error handling     | Managing failures with mechanisms such as `throw`, `try`, `catch`, `finally`, and Promise rejection handling.                            |
| XSS                | Cross-Site Scripting; injection of untrusted content as executable script. Treat untrusted data as text and avoid unsafe HTML insertion. |

## TypeScript

| Term | Definition |
| ---- | ---------- |
| TypeScript | A language built on JavaScript that adds static type checking and compiles to JavaScript. |
| Type inference | The compiler's ability to determine a type from a value or expression without an explicit annotation. |
| Type annotation | Syntax that explicitly declares the expected type of a variable, parameter, property, or return value. |
| `any` | A type that disables most type checking for a value; it should be limited because it can conceal mistakes. |
| `unknown` | A type for any value that requires checking or narrowing before it can be safely used. |
| `never` | The type of values that cannot occur, used for non-returning functions and exhaustive checking. |
| Union type | A type such as `string | number` that accepts a value from any of its listed alternatives. |
| Intersection type | A type such as `A & B` that combines the requirements of multiple types. |
| Interface | A named object contract that can be implemented or extended and supports declaration merging. |
| Type alias | A name for any type expression, including primitives, unions, tuples, and object shapes. |
| Type narrowing | Refining a broad type to a more specific type using checks such as `typeof`, `in`, or a discriminant. |
| Type guard | A runtime check TypeScript uses to narrow the type of a value. |
| Discriminated union | A union of object types sharing a literal property that identifies and narrows each variant. |
| Generic | A type parameter that preserves type relationships while allowing reusable functions, classes, and interfaces. |
| Generic constraint | A restriction such as `T extends HasId` that limits which types a generic parameter can represent. |
| `keyof` | A type operator that creates a union of the keys of a type. |
| `typeof` type operator | In a type position, obtains the declared type of a variable or property. |
| Utility type | A built-in type transformation such as `Partial<T>`, `Pick<T, K>`, `Omit<T, K>`, or `Readonly<T>`. |
| Type assertion | A compile-time instruction such as `value as User`; it does not validate or convert the value at runtime. |
| `as const` | An assertion that preserves literal types and makes inferred object properties and arrays readonly. |
| `tsconfig.json` | TypeScript project configuration for compiler options, included files, and project behavior. |
| Strict null checks | A compiler option that treats `null` and `undefined` as distinct types requiring explicit handling. |
| Declaration file | A `.d.ts` file that describes types for JavaScript code without providing its implementation. |

## Angular

| Term                   | Definition                                                                                                                        |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| Angular                | A TypeScript-based framework for building web applications, with components, templates, dependency injection, and routing.        |
| Component              | A UI building block composed of a TypeScript class, an HTML template, and styles, typically declared with `@Component`.           |
| Template               | The HTML-like view for a component, enhanced with Angular bindings and template syntax.                                           |
| Decorator              | A TypeScript function-like annotation such as `@Component` or `@Injectable` that supplies metadata to Angular.                    |
| Standalone component   | A component that can declare its own imports without being declared in an NgModule; the modern default for new Angular code.      |
| NgModule               | A legacy-capable Angular grouping mechanism for declarations and imports; still used in existing applications and some libraries. |
| Template interpolation | `{{ expression }}` syntax that displays an expression's value as text in a template.                                              |
| Property binding       | `[property]="expression"` syntax that sets a DOM or component property from a template expression.                                |
| Event binding          | `(event)="handler"` syntax that responds to a DOM or component event.                                                             |
| Two-way binding        | A combination of property and event binding, commonly written `[(ngModel)]` for forms.                                            |
| Directive              | An instruction that changes a DOM element's appearance or behavior; directives can be structural or attribute-based.              |
| Structural directive   | A directive that adds, removes, or repeats template content; examples include `@if`, `@for`, `*ngIf`, and `*ngFor`.               |
| Attribute directive    | A directive that changes the behavior or appearance of an existing element without changing its structure.                        |
| Input                  | Data supplied to a component from its parent, commonly declared with `input()` or `@Input`.                                       |
| Output                 | An event a component exposes to its parent, commonly declared with `output()` or `@Output`.                                       |
| Signal                 | A reactive value container that notifies consumers when its value changes.                                                        |
| Computed signal        | A read-only signal whose value is derived reactively from other signals.                                                          |
| Dependency injection   | A mechanism for providing a class's dependencies rather than having it construct those dependencies itself.                       |
| Provider               | A registration telling Angular how to create or locate an injectable dependency.                                                  |
| Service                | An injectable class that encapsulates reusable application logic or data access.                                                  |
| `HttpClient`           | Angular's service for making typed HTTP requests; its methods return RxJS Observables.                                            |
| Observable             | An RxJS stream that can emit values over time and can be transformed or subscribed to.                                            |
| Subscription           | A handle to an active Observable execution; subscriptions should be cleaned up when necessary.                                    |
| RxJS operator          | A function such as `map`, `filter`, `switchMap`, or `catchError` used to transform or control an Observable stream.               |
| Router                 | Angular's navigation system for mapping URLs to views and handling route parameters, guards, and lazy loading.                    |
| Route guard            | A function that controls whether navigation can proceed; it is a client-side navigation aid, not server authorization.            |
| Reactive form          | A form model built and managed in TypeScript with `FormControl`, `FormGroup`, and validators.                                     |
| Template-driven form   | A form approach primarily configured in the template with directives such as `ngModel`.                                           |
| Pipe                   | A template transformation that formats or derives a displayed value, such as `date`, `currency`, or a custom pipe.                |
| Change detection       | Angular's process for determining which rendered views need updates after application state changes.                              |
| Lifecycle hook         | A component method called at a defined point in its lifetime, such as `ngOnInit` or `ngOnDestroy`.                                |
| Lazy loading           | Deferring the loading of a route or feature until it is needed to reduce initial application work.                                |
