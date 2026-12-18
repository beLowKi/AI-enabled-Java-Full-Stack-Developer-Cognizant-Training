
These are practice interview questions based on the Week 5–6 HTML, CSS, JavaScript, and TypeScript curriculum, your associated exercises, and the React UI context in the curriculum project brief. No dedicated React lecture notes or exercises were present, so the React questions extend those foundations with standard modern React concepts. They are study prompts, not actual assessment questions.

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

## React

42. What is React, and how do function components, JSX, React elements, and the browser DOM relate? What does `createRoot` do?
43. How do props and state differ? Explain how a state update leads to rendering, why state should be treated as immutable, and what happens when an event handler mutates an object directly.
44. How do you render conditional UI and arrays of components? Why do list items need stable keys, and why can array indexes be unsafe keys?
45. What are Hooks, and what are the Rules of Hooks? Compare `useState`, `useReducer`, and a custom Hook.
46. When should `useEffect` be used, how do dependencies work, and what belongs in its cleanup? How is synchronization with an external system different from deriving a value during render?
47. Compare controlled and uncontrolled form inputs. How would you implement validation, display errors accessibly, and submit a form?
48. When should state be lifted up or shared through Context? How can Context with `useReducer` organize state shared across a feature?
49. How would a component fetch data while handling loading, empty, success, and error states? How do you prevent stale results or update-after-unmount problems?
50. How do client-side routing and lazy loading work in React? Describe how you would test a user interaction and keep a React UI accessible and performant.

