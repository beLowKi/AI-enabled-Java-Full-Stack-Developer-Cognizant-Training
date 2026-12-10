
Stands for document object model, and it refers to an HTML document and all its elements. 

- HTML is parsed into a tree of node objects
- document is the root and entry of every DOM API
- Each tab becomes an Element node

DOM hierarchy:

![[DOM-Structure.png]]

## DOM Manipulation

"document" has many different methods for accessing DOM elements: 

| Method                 | Returns             | Best for               |
| ---------------------- | ------------------- | ---------------------- |
| getElementById         | One Element or null | A unique element       |
| querySelector          | First match or null | Any single element     |
| querySelectorAll       | Static NodeList     | Many elements, forEach |
| getElementsByClassName | Live HTMLCollection | Auto-updating lists    |
| getElementsByTagName   | Live HTMLCollection | All tags of one type   |

You can also create new elements programmatically using "createElement". 

## BOM

Similarly is the BOM (browser object model) which includes stuff outside of the page that JavaScript can access. BOM structure:

![[BOM-Structure.png]]


