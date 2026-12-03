
A security vulnerability where an attacker types SQL code into an app's input. This is where [[Prompt Injection]] gets its name.

~~~sql
-- <input> is substituted with user input
SELECT * FROM Users WHERE email = '<input>'

-- sub converts this to a very different query
SELECT * FROM Users WHERE email = '' OR '1' = '1';
~~~

## How to Prevent SQL Injection

Parameterized queries help defend against this by converting input to plain data that won't be treated as SQL commands.