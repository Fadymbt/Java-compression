# Java Compression Algorithms

Original Java university implementations for Huffman coding, LZW, LZ77, and Arithmetic Coding. The source files remain close to the coursework versions; only confirmed bugs are corrected, and IDE/generated files are omitted.

## Source folders

- `src/huffman/`: Huffman compression GUI and classes
- `src/lzw/`: LZW compression GUI and classes
- `src/lz77/`: LZ77 compression and tag classes
- `src/arithmetic/`: Arithmetic Coding GUI and classes

## Build

Use a JDK with `javac`:

```sh
javac -d build/huffman src/huffman/*.java
javac -d build/lzw src/lzw/*.java
javac -d build/lz77 src/lz77/*.java
javac -d build/arithmetic src/arithmetic/*.java
```

Each GUI entry point opens its original Swing interface:

```sh
java -cp build/huffman Huffman
java -cp build/lzw LZW
java -cp build/lz77 LZ77
java -cp build/arithmetic Arithmetic
```
