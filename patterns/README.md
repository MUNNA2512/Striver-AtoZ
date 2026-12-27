# Java Pattern Programs

This folder contains small Java programs that print patterns to the console. Each source file has a `main` method with a sample input size. The descriptions below reflect what each program currently prints; a few source names are legacy labels.

## Compile and run

From the repository root, compile the programs into an `out` folder:

```bash
javac -d out patterns/*.java
```

Run any program with its class name. For example:

```bash
java -cp out HollowSquarePattern
```

Change the `N` value in that class's `main` method to print a different size, then compile again.

## Programs

| Source file | Output |
| --- | --- |
| [BinaryTriangle.java](BinaryTriangle.java) | Mirrored number triangle |
| [ButterflyHalfPattern.java](ButterflyHalfPattern.java) | Triangle of alternating `0` and `1` values |
| [ButterflyPattern.java](ButterflyPattern.java) | Full butterfly made of stars |
| [ConcentricNumberSquarePattern.java](ConcentricNumberSquarePattern.java) | Square of concentric number rings |
| [DecreasingAlphabetTriangle.java](DecreasingAlphabetTriangle.java) | Alphabet rows starting at `A`, with each row shorter |
| [DecreasingNumberTriangle.java](DecreasingNumberTriangle.java) | Centered star pyramid that grows row by row |
| [DecreasingTriangle.java](DecreasingTriangle.java) | Number rows that count up from `1` and get shorter |
| [DiamondPattern.java](DiamondPattern.java) | Star triangle that expands and then contracts |
| [FloydsTriangle.java](FloydsTriangle.java) | Solid square made of stars |
| [HollowSquarePattern.java](HollowSquarePattern.java) | Hollow square made of stars |
| [HourglassPattern.java](HourglassPattern.java) | Symmetric star pattern with widening and narrowing sides |
| [IncreasingAlphabetTriangle.java](IncreasingAlphabetTriangle.java) | Alphabet rows growing from `A` |
| [IncreasingRepeatedAlphabetTriangle.java](IncreasingRepeatedAlphabetTriangle.java) | Rows that repeat one alphabet letter, advancing each row |
| [IncreasingTriangle.java](IncreasingTriangle.java) | Number rows growing from `1` |
| [InvertedAlphabetRightTriangle.java](InvertedAlphabetRightTriangle.java) | Alphabet rows ending at `D` for the default size |
| [InvertedPyramid.java](InvertedPyramid.java) | Centered star pyramid that expands and contracts, repeating its widest row |
| [NumberTriangle.java](NumberTriangle.java) | Rows that repeat the row number |
| [PalindromicAlphabetPyramid.java](PalindromicAlphabetPyramid.java) | Centered alphabet pyramid with mirrored letters |
| [PalindromicNumberPyramid.java](PalindromicNumberPyramid.java) | Number triangle counting upward across rows |
| [RepeatedNumberTriangle.java](RepeatedNumberTriangle.java) | Star rows that get shorter |
| [RightAlignedPyramid.java](RightAlignedPyramid.java) | Right-shifted star rows that get shorter |
| [SolidSquare.java](SolidSquare.java) | Star rows that grow longer |
