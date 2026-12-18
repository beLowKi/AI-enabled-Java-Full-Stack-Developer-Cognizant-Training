
Fifty hands-on labs for building skills across HTML, CSS, JavaScript, TypeScript, and React. Complete them in order where practical. Unless a lab says otherwise, use semantic markup, accessible interactions, clear names, and test the result in a browser.

## HTML Labs

1. **Build a semantic profile page.** Create a valid HTML document with a title, viewport metadata, one `<main>`, a page heading, two `<section>` elements, and a footer. Check that the outline and landmarks make sense.
2. **Create a resource directory.** Build a list of at least six links grouped under headings. Use descriptive link text, valid URLs, and semantic navigation markup.
3. **Make an accessible contact form.** Add name, email, message, and submit controls. Associate every visible label, choose appropriate input types, and add required-field validation.
4. **Build an employee onboarding form.** Include fieldsets and legends for personal and job details, native validation, a select list, radio buttons, and checkboxes. Ensure every control has a label.
5. **Create a data table.** Display a small team schedule using a caption, column headers, and appropriate table sections. Verify that row and column relationships remain understandable.
6. **Add media accessibly.** Add informative and decorative images, correct alternative text, and explicit dimensions. Use `<picture>` or `srcset` to offer at least two image sources.
7. **Build an FAQ page.** Structure questions and answers with meaningful headings and sections. Add a table of contents with in-page anchor links and unique target IDs.
8. **Improve a non-semantic page.** Given a page made mostly of `<div>` elements, replace suitable containers with semantic landmarks and explain why each replacement helps.
9. **Create a sign-up flow.** Build a form with password, confirmation, date, and consent controls. Use `autocomplete`, appropriate input types, and helpful instructions; do not rely on placeholder text as the only label.
10. **Audit and validate a page.** Review Labs 1–9 for document validity, heading order, labels, keyboard reachability, image text alternatives, link purpose, and mobile viewport metadata. Record and fix at least five issues.

## CSS Labs

11. **Style the profile page.** Create an external stylesheet with a small color palette, readable typography, spacing, and a clear visual hierarchy. Avoid inline styles.
12. **Practice selectors.** Style the resource directory with element, class, descendant, child, attribute, pseudo-class, and pseudo-element selectors. Keep selectors understandable and avoid unnecessary IDs.
13. **Explore the box model.** Create cards with padding, borders, and margins. Compare default sizing to `box-sizing: border-box` and explain the measured width difference.
14. **Build a Flexbox navigation bar.** Align a logo, navigation links, and an action button. Make the layout wrap or adapt cleanly at a narrow viewport.
15. **Build a CSS Grid schedule.** Lay out a weekly schedule using named grid areas or explicit rows and columns. Collapse it to a readable single-column layout on small screens.
16. **Create responsive cards.** Use Grid or Flexbox and at least one media query to change the number of columns. Confirm there is no horizontal scrolling at mobile widths.
17. **Design a form state system.** Style default, focus-visible, valid, invalid, and disabled states. Keep focus clearly visible and pair color with other useful cues.
18. **Add a theme with custom properties.** Define reusable color, spacing, and radius variables on `:root`; add an alternate theme using a class or `data-theme` selector.
19. **Debug cascade and layering.** Create intentionally conflicting rules with different specificity and source order. Predict and then verify the winning styles; resolve the conflict without adding `!important`.
20. **Polish the responsive page.** Add a consistent page width, spacing scale, responsive typography, and reduced-motion handling for any animation. Test keyboard focus and at least three viewport widths.

## JavaScript and Browser Labs

21. **Create a profile data renderer.** Store profile values in an object and render them into existing elements using `textContent`. Handle empty optional values gracefully.
22. **Build a data transformation toolkit.** Given an array of employee objects, use `filter`, `map`, `find`, and `reduce` to select, project, search, and total data without mutating the source.
23. **Implement form validation.** Validate required values and email format on submit, show field-specific messages, and focus the first invalid field. Keep native constraints where appropriate.
24. **Make a DOM-based FAQ search.** Filter questions as a user types, show an empty-state message, and update result counts without using unsafe `innerHTML`.
25. **Create an interactive to-do list.** Add, complete, and delete tasks; trim whitespace; reject empty or over-25-character entries; clear the input after a successful add.
26. **Use event delegation.** Refactor the to-do list so one parent listener handles complete/delete actions for existing and newly added tasks. Confirm clicks on nested button content work.
27. **Handle event propagation.** Build nested clickable elements and demonstrate capture and bubbling. Use `target` and `currentTarget` correctly and prevent only the intended default behavior.
28. **Build a JSON data viewer.** Parse a supplied JSON string with error handling, render a list of records, and provide a clear error state for malformed input.
29. **Fetch and display remote data.** Request a public JSON endpoint, show loading/success/error states, check `response.ok`, and render results with safe DOM APIs. Include a retry action.
30. **Create an asynchronous search.** Add a debounced search interface that cancels or ignores stale requests, reports loading and no-result states, and handles network or HTTP errors.

## TypeScript Labs

31. **Type a JavaScript utility module.** Convert helpers for formatting a name, calculating a total, and selecting a record to TypeScript. Add parameter and return types; enable strict checking.
32. **Model an employee directory.** Define `Employee` and `Department` types, mark optional fields correctly, and write a typed function that filters employees by department.
33. **Handle untrusted values.** Accept `unknown` input from parsed JSON, validate its shape with type guards, and return a typed result or a useful error rather than asserting blindly.
34. **Build a discriminated message union.** Model loading, success, and error states with a `status` discriminator. Write an exhaustive renderer that fails compilation if a state is added but not handled.
35. **Write reusable generics.** Implement `first<T>`, `identity<T>`, and a generic `groupBy<T, K>` with a suitable key constraint. Preserve the inferred result types.
36. **Use utility types for updates.** Define a `User` type and a safe update type that excludes immutable identifiers. Implement an update function that accepts partial editable fields.
37. **Create a typed class hierarchy.** Implement an abstract `Notification` class with email and SMS subclasses. Use access modifiers, `readonly`, an abstract method, and a shared formatter.
38. **Define a service contract.** Create a `Repository<T, Id>` interface and an in-memory implementation with typed `findById`, `save`, and `remove` methods. Test missing IDs.
39. **Use literal types and `as const`.** Define application roles and route names using literal values, derive their union types, and write a function that only accepts supported roles.
40. **Configure a strict TS mini-project.** Organize a small set of modules with imports/exports, enable `strict` and `noUncheckedIndexedAccess`, fix compiler errors, and document the build/run commands.

## React Labs

41. **Scaffold a React + TypeScript app.** Use the project's chosen starter (for example, Vite), render a root component with `createRoot`, and confirm the development server and production build work. Keep app code in TSX.
42. **Build reusable components.** Create a typed `ProfileCard` that accepts props, renders semantic JSX, and handles an optional subtitle. Compose several cards inside a parent without duplicating markup.
43. **Add interactive state.** Build a task list with `useState`; add, complete, and delete tasks. Update arrays and objects immutably, and verify every action updates the rendered UI.
44. **Render lists and states.** Show tasks with stable data-backed keys, conditional empty/loading/error views, and a filtered view. Test sorting and filtering without mutating the source array.
45. **Create a controlled form.** Build a contact form whose values are controlled by React state. Validate required fields and email, show accessible inline errors, and clear the form only after valid submission.
46. **Fetch data with an effect.** Load a typed collection from a public test API in `useEffect`. Show loading, success, empty, and error states; clean up with `AbortController` or an equivalent stale-request strategy.
47. **Extract a custom Hook.** Create a `useLocalStorageState` or `useDebouncedValue` Hook. Keep it reusable, handle invalid stored JSON safely if using storage, and test initialization and updates.
48. **Share feature state.** Implement a small cart or task workflow using `useReducer` and Context. Define typed actions, keep state transitions immutable, and avoid unnecessary providers or unrelated global state.
49. **Add routing and code splitting.** Configure routes for a list, a parameterized detail page, and a not-found view using a React routing library. Lazy-load one route and provide a loading fallback.
50. **Integrate and verify a mini application.** Combine typed components, a form, shared state, fetched data, routing, and responsive CSS into a small task or catalog app. Add at least five focused tests with user-visible queries/interactions, verify keyboard access, and document run/test commands.

## Completion checklist

- For HTML/CSS labs, validate the document structure and test keyboard navigation and narrow viewports.
- For JavaScript/TypeScript labs, test normal, boundary, and invalid input; inspect console/compiler output and avoid unsafe DOM insertion.
- For React labs, follow the installed React/tooling conventions, keep components focused, handle asynchronous states and effect cleanup, and run the project's checks/tests.
