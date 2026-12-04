
An open-source, document-oriented NoSQL database. Instead of tables, it has "Collections", and instead of rows they have "Documents". Data is stored similar to JSON.

## Collection

The MongoDB equivalent of a SQL table, it represents a group of related documents.

- Does not require a predefined schema
- Documents can have different structures; e.g., fields and value types

## Document

Similar to a row in SQL

- Stored in BSON (binary JSON)
- Contains field-value pairs
- Fields' type can be numbers, arrays, strings, and even nested documents

## Embed or Reference

Embedding is when the child belongs to one parent

Reference is when child is shared between parents

## ObjectId

This is a 12-byte unique identifier of a 