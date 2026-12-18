
These are practice interview questions based on the Week 5–6 web-development curriculum and the associated exercises. They are study prompts, not actual assessment questions.

## HTML and Accessibility

1. What is the difference between an HTML element, a tag, and an attribute? Give an example of each.
2. How do semantic elements such as `<main>`, `<nav>`, `<article>`, and `<section>` improve structure and accessibility compared with generic `<div>` elements?
3. Describe the purpose of `<!doctype html>`, `<head>`, `<title>`, metadata, and the viewport meta tag.
4. How would you build a heading hierarchy for a page with a title, three sections, and subsections? Why should heading levels reflect structure rather than visual size?
5. How do you associate a `<label>` with an input, and why is a placeholder not a substitute for a label?
6. Compare native form validation (`required`, `type`, `min`, `max`, `pattern`) with custom JavaScript validation. What should the server still validate?
7. What is the difference between a button with `type="submit"` and one with `type="button"` inside a form?
8. How should alternative text be chosen for informative versus decorative images?
9. How do `srcset`, `sizes`, and `<picture>` help deliver responsive images?
10. What makes a data table accessible? Discuss header cells, captions, and when not to use a table for layout.

## CSS and Responsive Design

11. Explain the CSS cascade. How do origin, importance, specificity, and source order interact when declarations conflict?
12. Compare a type selector, class selector, ID selector, combinator, pseudo-class, and pseudo-element.
13. Explain the box model and the practical effect of `box-sizing: border-box`.
14. When would you choose Flexbox rather than Grid, and when might a page use both?
15. Explain normal document flow and compare `relative`, `absolute`, `fixed`, and `sticky` positioning.
16. How do media queries and a mobile-first approach support responsive interfaces?
17. How would you style keyboard focus so it is visible without relying on pointer hover?
18. What are CSS custom properties, and how could they support reusable themes or design tokens?

## JavaScript, DOM, and Web APIs

19. Compare JavaScript primitive values and objects. What does it mean that objects are accessed by reference?
20. Compare `var`, `let`, and `const` in terms of scope, redeclaration, reassignment, and initialization.
21. What are hoisting and the Temporal Dead Zone? How do they affect function declarations versus `let` and `const`?
22. Compare `==` and `===`. Give examples where implicit coercion could create a bug.
23. What is a closure? Describe a practical use and one common loop-related pitfall.
24. How does `this` differ in a regular function and an arrow function? How does a method call affect `this`?
25. Compare `map`, `filter`, `reduce`, `find`, and `forEach`. Which should you use when transforming data versus causing a side effect?
26. Explain the DOM tree and compare `querySelector`, `querySelectorAll`, `getElementById`, and a live `HTMLCollection`.
27. Compare `textContent`, `innerText`, and `innerHTML`. Which is safer for rendering untrusted text and why?
28. Explain event capturing, target phase, and bubbling. How can event delegation handle dynamically added list items?
29. What is the difference between `event.target` and `event.currentTarget`? When would `preventDefault()` or `stopPropagation()` be appropriate?
30. Compare synchronous execution, callbacks, Promises, and `async`/`await`. How should rejected Promises be handled?
31. What is the JavaScript event loop? Explain the roles of the call stack, task queue, and microtask queue.
32. What is JSON, and how would you serialize it or use `fetch` to make a JSON request? Why check `response.ok`, what do common HTTP status-code families indicate, and how can safe DOM APIs reduce XSS risk?

## TypeScript

33. What does TypeScript add to JavaScript, and what happens to types when TypeScript is compiled?
34. Compare `any`, `unknown`, `never`, and `void`. Which is suitable for untrusted input and why?
35. Compare union and intersection types. Give one realistic example of each.
36. When would you choose an `interface` versus a `type` alias? What is declaration merging?
37. How does type narrowing work with `typeof`, `instanceof`, the `in` operator, and discriminated unions? How can a user-defined type guard express narrowing?
38. How do generics preserve type information? Explain a generic constraint such as `T extends { id: string }`.
39. Explain `keyof`, `typeof` in a type position, and utility types such as `Pick`, `Omit`, `Partial`, and `Record`.
40. What does `as const` do? How does it differ from a type assertion such as `value as User`?
41. Which `tsconfig` options would you enable for safer application code, and what do `strictNullChecks` and `noImplicitAny` prevent?

## Angular

42. Describe Angular's component architecture and compare interpolation, property binding, event binding, and two-way binding.
43. Compare components and structural or attribute directives. What are standalone components, and how do they differ from the NgModule-centered approach?
44. How does dependency injection work in Angular, and when would you put reusable logic in a service instead of a component?
45. Compare component inputs and outputs. How can a child notify a parent that a user action occurred?
46. What are signals and computed signals, and how do they relate to change detection and component lifecycle hooks?
47. How do Angular `HttpClient` and RxJS Observables work together? Compare an Observable with a Promise and explain `map`, `switchMap`, and `catchError`.
48. How do reactive forms represent controls, groups, validation, and form submission?
49. When might a template-driven form be sufficient, and how does its approach differ from a reactive form?
50. How does Angular Router map a URL to a component? What are route parameters, lazy loading, and route guards?

