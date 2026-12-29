# Java Compression

[![CI](https://github.com/Fadymbt/Java-compression/actions/workflows/ci.yml/badge.svg)](https://github.com/Fadymbt/Java-compression/actions/workflows/ci.yml)

My implementations of four lossless compression algorithms from the data compression course of my Computer Science degree. Each one was written from the algorithm as taught in class, with a small Swing interface to try it.

The code is kept as I wrote it. I later went back over it to fix bugs (listed below) and added automated tests and CI.

| Algorithm | Code | How it works |
| --- | --- | --- |
| Huffman coding | [`src/huffman/`](src/huffman) | Counts each character, builds the tree by repeatedly joining the two least frequent nodes, and gives frequent characters shorter bit codes. The code table is saved to `Dictionary`. |
| LZW | [`src/lzw/`](src/lzw) | Starts with a dictionary of the 256 single characters and adds every new string it meets, so repeated strings become a single code. |
| LZ77 | [`src/lz77/`](src/lz77) | Replaces repeated text with `<pointer, length, next character>` tags that copy from earlier in the text. Copies may overlap, so `aaaaaaaa` becomes `<0,0,a><1,7,>`. |
| Arithmetic coding | [`src/arithmetic/`](src/arithmetic) | Narrows the interval [0, 1) to each character's share in turn, then picks the number with the fewest digits inside the final interval. The tag is a `double`, so it works for texts of up to about 15 characters, which was the scope of the course. |

## Example

For `ABRACADABRA` (11 characters, 88 bits):

| Algorithm | Output |
| --- | --- |
| Huffman | 23 bits |
| LZW | `65 66 82 65 67 65 68 256 258` |
| LZ77 | `<0,0,A><0,0,B><0,0,R><3,1,C><5,1,D><7,4,>` |
| Arithmetic | one number plus the table of character frequencies |

## Run

Needs JDK 17 or newer and Maven.

```sh
mvn verify                                           # build and run the tests
java -cp target/classes Huffman                      # or LZW, LZ77, Arithmetic
```

Huffman, LZW and Arithmetic open a window: type a text, press **Compress**, then **Decompress** to get it back. LZ77 asks for a text, writes its tags to `tags.txt` and prints the decompressed text. The programs save their output (`tags.txt`, `Dictionary`, `Table.txt`) in the folder they run from.

## Tests

The tests in [`tests/`](tests) compress and decompress more than 200 texts with each algorithm: empty text, a single repeated character, text with spaces and accents, and random texts. They also check known outputs: the classic LZW example `TOBEORNOTTOBEORTOBEORNOT`, the optimal 23 bits for `ABRACADABRA` with prefix-free Huffman codes, overlapping LZ77 copies, and the shortest arithmetic tag.

## Bugs fixed since

- Huffman joined the characters in a chain instead of always joining the two lowest frequencies, so the codes were valid but not optimal. It also crashed on empty text, and gave a text of one repeated character an empty code.
- LZW crashed on empty text, and on characters above 127 such as `é`. Its dictionary now starts with 256 characters, and it gives a clear error for characters outside them.
- LZ77 used a space to mean "no next character", so spaces in the text were lost. The interface removed every space to work around it. It now uses a separate marker and keeps spaces, and closing the input dialog exits.
- Arithmetic decoding crashed when the code fell exactly on the lower end of a character's range.

## License

[MIT](LICENSE)
