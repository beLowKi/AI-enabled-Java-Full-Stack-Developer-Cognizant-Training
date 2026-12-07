
Stands for hypertext transfer protocol; i.e., a format or "language" of network communication. It's the basis for the entire internet.

## Core Concepts

### Stateless

Every request stands alone. The server doesn't hold any memory of previous requests. To "carry over" information, it needs to be included in the request in some way. Commonly, this is done is with cookies or headers.

#### Cookies

Small data the browser stores and sends back with every request. This can contain session IDs, history, etc. 

#### Tokens

Another way to handle state is signed tokens kept in an authorization token such as a JWT.

### Methods

Each HTTP request contains a method signifying its intent. The most common ones are as follows:

| Name   | Desciption                      |
| ------ | ------------------------------- |
| GET    | Retrieving data from the server |
| POST   | Create an object/data           |
| PUT    | Update existing data            |
| DELETE | Delete existing data            |

#### GET

These requests don't contain a body, but they can include parameters in the URL. However URLs have a character limit (typically < 2000). Clients who send this type of request conventionally expect a response containing some data.

#### POST

These requests can have URL parameters and/or a body. Although typically used to create data, can also be used for advanced data requests that would exceed URL character limit if they simply used parameters. Think of these variants as creating a query or initiating an action rather than adding data.

### Body

The bulk of a request's data is kept here. POST and PUT requests are the most common types of requests that have a body. It's formatted as JSON--often a map of key-value parameters.

### Headers

These are key-value pairs containing additional information about the request. Consider these as a sort of meta data. Includes things like host, accepted response formats, accepted encoding, content length, etc.

### Lifecycle

Every HTTP request repeats this cycle.

| Step         | Description                                                      |
| ------------ | ---------------------------------------------------------------- |
| DNS lookup   | The browser converts domain name to IP address                   |
| Connect      | Browser and server open a connection. HTTPS adds a TLS handshake |
| Send request | The client sends the method, URL, headers, and an optional body  |
| Process      | Routing, application logic and database calls run on the server  |
| Response     | The server returns a status code, headers, and a body            |
| Render       | The page is displayed; the connection closes or is kept alive    |

### Status Codes

HTTP Responses always contain a 3-digit code summarizing the consequence of the request.

| Format | Description                                     |
| ------ | ----------------------------------------------- |
| 1xx    | Informational                                   |
| 2xx    | Success                                         |
| 3xx    | Redirection                                     |
| 4xx    | Client error; e.g., invalid parameters          |
| 5xx    | Server error; e.g., database connection failure |
