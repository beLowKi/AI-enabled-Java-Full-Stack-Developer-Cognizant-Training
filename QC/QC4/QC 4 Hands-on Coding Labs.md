
Fifty hands-on labs for building skills across HTML, CSS, JavaScript, TypeScript, and Angular. Complete them in order where practical. Unless a lab says otherwise, use semantic markup, accessible interactions, clear names, and test the result in a browser.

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

## Angular Labs

41. **Scaffold a small standalone app.** Create a modern Angular app with a standalone root component and a feature component. Add a heading, external styles, and a working local development run.
42. **Create a reusable profile card.** Pass a typed profile into a child component and render its values. Support an optional subtitle and a meaningful empty state.
43. **Practice component events.** Add a child action button that emits a typed event to its parent. The parent updates a visible count or selected profile.
44. **Build a task list with template control flow.** Render tasks with `@for`, conditionally show the empty state with `@if`, and use stable tracking for list items.
45. **Add signal-based state.** Store tasks in a signal, derive completed-task count with a computed signal, and implement add/complete/remove actions without mutating the existing array.
46. **Create a reactive contact form.** Use `FormGroup` and `FormControl` with required, email, and length validators. Display accessible error messages and disable or guard submission until valid.
47. **Load data with HttpClient.** Configure `provideHttpClient`, fetch a typed list from a public test API, and show loading, empty, success, and error states. Check errors in the RxJS pipeline.
48. **Add search with RxJS.** Build a search box using `valueChanges`, `debounceTime`, `distinctUntilChanged`, and `switchMap`. Ensure stale responses do not replace newer results and handle failures.
49. **Add navigation.** Configure routes for a list and details view, pass an ID as a route parameter, provide a not-found path, and lazy-load at least one feature. Treat guards as navigation UX, not authorization.
50. **Integrate and verify a mini application.** Combine the task list, typed components, a service, reactive form, responsive CSS, and router navigation into a small task manager. Add at least five focused tests (component or service), verify keyboard usability, and document how to run it.

## Completion checklist

- For HTML/CSS labs, validate the document structure and test keyboard navigation and narrow viewports.
- For JavaScript/TypeScript labs, test normal, boundary, and invalid input; inspect console/compiler output and avoid unsafe DOM insertion.
- For Angular labs, use the Angular CLI conventions of the installed version, keep components focused, handle asynchronous states, and run the project's checks/tests.
