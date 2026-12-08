
Stands for cascading style sheet, and it describes how HTML looks: colors, fonts, spacing, layout, etc. Formatted as rule = selector + declaration block of key-value pairs for style properties. There are a couple ways in which CSS is used to style HTML:

- Inline: "style" property of HTML elements
- Internal: defined in \<style\> tags inside the head
- External (most common): kept in a separate .css file

## Selectors

### Sibling Selectors

- \+ Selects adjacent sibling; i.e., the first matching sibling
- \~ Selects all sibling elements

### Advanced Selectors

#### Descendant & Child

~~~css
.skill-list li {...}
.nav > ul > li {...}
~~~

A space between names means any depth inside; \> means direct children only. .skill-list li styles only the skills list items.

#### Pseudo-Classes: State & Position

~~~css
:nth-child(odd) {...}
:hover {...}
:first-child {...}
~~~

Match by position or state. :nth-child(odd) tints items 1, 3, and 5 to stripe the skills list.

#### Attribute Selectors

~~~css
a[target="_blank"]
~~~

Match by an attribute or its value. a\[target="\_blank\] will match a tags with a "target" property of "\_blank".

#### Pseudo-Elements

~~~css
::after {...}
::before {...}
~~~

Inserts content before/after an element

## Cascading Nature of CSS

Rules affecting the same property are decided by the browser in this order:

1. Importance
2. Origin
3. Specificity: numeric value for how direct a style is
	- least to most specific is element => class => ID
4. Source order

## Flexbox

One-dimensional CSS layout model that lays its direct children in a row or column the distributes space and alignment between them even when their sizes are unknown or change.