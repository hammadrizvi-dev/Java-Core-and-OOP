# Java Basics Notes

Core syntax exercises covering loops, conditionals, methods, arrays, and immutable `String` vs mutable `StringBuilder`.

## Key Points

- `String` is immutable: concatenating inside a loop allocates a new object on every pass. `StringBuilder` modifies an internal character buffer in place (`O(n)` total for `n` appends).
- Arrays have fixed length (`arr.length`), so 2D arrays like `int[][]` are arrays of row references.
- Always guard null or zero-length inputs cleanly with `IllegalArgumentException` before indexing.
