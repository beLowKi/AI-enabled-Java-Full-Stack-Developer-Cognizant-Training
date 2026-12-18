
Important terms for the HTML, CSS, JavaScript, TypeScript, and React study guide.

## HTML

| Term | Definition |
| ---- | ---------- |
| HTML | HyperText Markup Language; the standard markup language used to structure content on the web. |
| Element | A document building block, usually consisting of a start tag, content, and an end tag; some elements are void. |
| Attribute | A name/value setting in an element's start tag that provides additional information or behavior. |
| Semantic HTML | Markup that communicates the meaning and purpose of content, such as `<nav>`, `<main>`, and `<article>`. |
| Document structure | The conventional `<!doctype html>`, `<html>`, `<head>`, and `<body>` framework of an HTML document. |
| Metadata | Information about a document, commonly placed in `<head>` using elements such as `<title>` and `<meta>`. |
| Heading hierarchy | The ordered heading structure from `<h1>` through `<h6>` that communicates sections and their nesting. |
| Landmark element | A semantic region such as `<header>`, `<nav>`, `<main>`, `<aside>`, or `<footer>` that helps users navigate a page. |
| Anchor | The `<a>` element that links to another resource or to a location within the current document. |
| URL | Uniform Resource Locator; an address identifying a resource and its retrieval location. |
| Relative URL | A URL resolved relative to the current document or a specified base URL. |
| Form | A `<form>` element that groups controls and submits user-provided data. |
| Form control | An input, select, textarea, or button through which a user views or supplies data. |
| Label | A `<label>` that names a form control and can enlarge its clickable target when correctly associated. |
| Native validation | Browser validation based on attributes such as `required`, `type`, `min`, `max`, and `pattern`. |
| Accessible name | The name assistive technology uses to identify a control, usually provided by visible text, a label, or an ARIA attribute. |
| ARIA | Accessible Rich Internet Applications attributes that add accessibility semantics when native HTML is insufficient. Prefer native semantic HTML when possible. |
| Alternative text | The `alt` text for an image; it conveys the image's relevant information or is empty for decorative images. |
| Responsive image | An image selected for different viewport sizes or resolutions using `<picture>`, `srcset`, and `sizes`. |
| Table | Tabular data marked up with elements such as `<table>`, `<th>`, and `<td>`; use headers and captions to expose relationships. |
| DOM | Document Object Model; the browser's tree-shaped, programmable representation of an HTML document. |

## CSS

| Term | Definition |
| ---- | ---------- |
| CSS | Cascading Style Sheets; the language that controls the presentation and layout of documents. |
| Rule set | A selector followed by a declaration block containing one or more property/value declarations. |
| Selector | A pattern that identifies which elements a CSS rule can style. |
| Declaration | A CSS property and value, such as `color: navy;`. |
| Cascade | The algorithm that resolves competing declarations using origin, importance, layer, specificity, and source order. |
| Specificity | A selector weight used by the cascade to resolve certain conflicts; IDs outweigh classes, which outweigh type selectors. |
| Inheritance | The process by which some CSS properties pass from an element to its descendants unless overridden. |
| Box model | The layout model comprising content, padding, border, and margin; `box-sizing: border-box` includes padding and border in the set size. |
| Display | The `display` property controls an element's outer and inner layout behavior, for example `block`, `inline`, `flex`, or `grid`. |
| Flexbox | A one-dimensional layout model for aligning and distributing items along a row or column. |
| CSS Grid | A two-dimensional layout system for arranging content in rows and columns. |
| Normal flow | The browser's default placement of inline and block-level content before other layout mechanisms are applied. |
| Positioning | CSS placement modes such as `static`, `relative`, `absolute`, `fixed`, and `sticky`. |
| Media query | A conditional CSS rule that applies styles based on viewport or device characteristics. |
| Responsive design | Designing layouts and content to work across screen sizes, orientations, and input methods. |
| Pseudo-class | A selector for an element state or condition, such as `:hover`, `:focus-visible`, or `:checked`. |
| Pseudo-element | A selector for a generated or specific part of an element, such as `::before` or `::first-letter`. |
| CSS custom property | A reusable, cascading variable declared with `--name` and read with `var(--name)`. |
| Stacking context | A self-contained layer-ordering context that controls how positioned and transformed elements stack. |
| Accessible focus style | A visible indication of keyboard focus that helps users identify the currently focused control. |
| BEM | Block Element Modifier, a CSS class-naming convention for expressing component structure and variations. |

## JavaScript

| Term | Definition |
| ---- | ---------- |
| JavaScript | A dynamic programming language standardized as ECMAScript and widely used in browsers and servers. |
| ECMAScript | The language specification that defines JavaScript syntax and core behavior. |
| Primitive | An immutable value type such as `string`, `number`, `bigint`, `boolean`, `undefined`, `symbol`, or `null`. |
| Reference type | An object value accessed through a reference; objects, arrays, and functions are reference types. |
| Type coercion | Conversion between types, either implicit through language operations or explicit through conversion functions. |
| Strict equality | The `===` operator, which compares without performing type coercion. |
| Scope | The region of code in which an identifier can be accessed; JavaScript includes global, function, and block scope. |
| Closure | A function bundled with access to variables from its lexical outer scope, even after that outer function has returned. |
| Hoisting | The behavior where declarations are processed before execution; `let` and `const` remain inaccessible in their temporal dead zone. |
| Temporal Dead Zone | The period from entering a scope until a `let` or `const` declaration is initialized, during which access throws a `ReferenceError`. |
| `this` | A value determined by how a function is called, except arrow functions, which capture `this` lexically. |
| Callback | A function passed to another function to be called later or when an operation completes. |
| Array methods | Built-ins such as `map`, `filter`, `reduce`, `find`, and `forEach` for transforming, selecting, or processing arrays. |
| Destructuring | Syntax that extracts values from arrays or properties from objects into variables. |
| Spread syntax | `...` syntax that expands iterable values or object properties into another expression. |
| Rest parameter | `...` syntax that collects remaining function arguments into an array. |
| DOM event | A browser notification of an interaction or occurrence, such as a click, input, or submit. |
| Event bubbling | Event propagation from the target up through its ancestors; most event listeners use this phase by default. |
| Event delegation | Handling events for multiple descendants through a listener on a common ancestor, often using `event.target`. |
| `preventDefault()` | An event method that cancels the browser's default action when that action is cancelable. |
| Promise | An object representing the eventual fulfillment or rejection of an asynchronous operation. |
| `async` / `await` | Syntax for writing Promise-based asynchronous code in a sequential style; `await` pauses the async function, not the whole thread. |
| Fetch API | The browser API for making HTTP requests; it returns a Promise and does not reject solely because the response is an HTTP error status. |
| JSON | JavaScript Object Notation; a text data format commonly used for exchanging structured data. |
| Web Storage | Browser key/value storage: `localStorage` persists across sessions while `sessionStorage` is scoped to a tab session. |
| ES module | A JavaScript module that shares code through `export` and `import` declarations. |
| Error handling | Managing failures with mechanisms such as `throw`, `try`, `catch`, `finally`, and Promise rejection handling. |
| XSS | Cross-Site Scripting; injection of untrusted content as executable script. Treat untrusted data as text and avoid unsafe HTML insertion. |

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

## React

| Term | Definition |
| ---- | ---------- |
| React | A JavaScript library for building user interfaces from reusable, declarative components. |
| React DOM | The React package that renders React components into browser DOM roots. |
| Root | The mount point created with `createRoot` where React manages a rendered component tree. |
| Component | A reusable function (or, in older code, class) that accepts inputs and returns React elements. |
| JSX | JavaScript syntax extension that describes UI with markup-like expressions and is transformed by a build tool. |
| React element | A lightweight description of a UI node returned by JSX or React APIs; it is not itself a DOM node. |
| Props | Read-only inputs passed from a parent component to a child component. |
| State | Component data that can change over time and, when updated, causes React to render the affected UI again. |
| `useState` | A Hook that adds state to a function component and provides a setter for scheduling updates. |
| State immutability | Updating arrays and objects by creating new values rather than mutating existing state in place. |
| Event handler | A function passed to a JSX event property such as `onClick` or `onChange`. |
| Conditional rendering | Selecting which React elements to return based on a condition, commonly with `if`, `&&`, or a ternary. |
| List key | A stable identity prop that helps React match list items between renders; it should come from the data, not the array index when ordering can change. |
| Controlled component | A form control whose displayed value is driven by React state and updated through an event handler. |
| Uncontrolled component | A form control that keeps its current value in the DOM, often read through a ref when needed. |
| Lifting state up | Moving shared state to the closest common ancestor so sibling components can stay in sync. |
| Props drilling | Passing props through several intermediate components that do not otherwise need the data. |
| Context | A React mechanism for making a value available to a subtree without manually passing it through every intermediate component. |
| Hook | A React function such as `useState` or `useEffect` that lets function components use React capabilities; Hooks follow rules about where they can be called. |
| `useEffect` | A Hook for synchronizing a component with external systems after rendering, with dependencies and optional cleanup. |
| Effect cleanup | A function returned from an effect to undo subscriptions, timers, or other external work before rerun or unmount. |
| `useRef` | A Hook that holds a stable mutable reference across renders without triggering a render when `.current` changes. |
| Custom Hook | A reusable function whose name begins with `use` and that composes built-in or other custom Hooks. |
| `useMemo` | A Hook that can cache a computed value between renders when its dependencies are unchanged; it is an optimization, not a correctness requirement. |
| `useCallback` | A Hook that can cache a function identity between renders when its dependencies are unchanged. |
| `React.memo` | A component wrapper that can skip rendering when its props are unchanged according to its comparison. |
| Reconciliation | React's process for comparing the next element tree with the previous one and applying necessary UI updates. |
| Strict Mode | A development-only wrapper that helps surface certain unsafe patterns; it may intentionally repeat some work to reveal side effects. |
| Fragment | A grouping element (`<>...</>`) that lets a component return multiple children without an extra DOM wrapper. |
| Portal | A way to render part of a React tree into a DOM node elsewhere while preserving React-tree event behavior. |
| Error boundary | A class-based React component that catches rendering errors in descendant components and displays fallback UI. |
| Suspense | A React mechanism for showing fallback UI while a supported child operation, such as lazy component loading, is pending. |
| `lazy` | A React API that defers loading a component's code until it is rendered, typically used with Suspense. |
| React Router | A common routing library that maps URL paths to React views and supports navigation and route parameters. |
| `useReducer` | A Hook that manages state through a reducer function and dispatched actions, useful for related or complex transitions. |
| Testing Library | A family of test tools that encourages testing UI through user-visible roles, labels, and interactions. |
| Hydration | Attaching client-side React behavior to HTML that was rendered on the server. |
| Server-side rendering | Producing HTML for a React view on the server before client-side JavaScript runs. |
