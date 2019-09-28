# COMP3021 PA1 Issue List

## Sep 14th 
We found a unicode display issue of the provided PA1_obfuscated.jar in windows. Students using Mac/Linux could ignore this.

When you use Powershell/Command to run PA1_obfuscated.jar, the arrows symbols indicating the directions of the source/sink cells would appear as “?”. We now provide 2 ways to solve this problem:

1. Use other terminal applications that can display the symbols correctly.

2. We have added a PA1_obfuscated_windows.jar, which replaces the arrows with English characters. “u” for unfilled cell pointing upward, “d” for unfilled downward, “l” for unfilled leftward, “r” for unfilled rightward; “U” for filled upward, “D” for filled downward, “L” for filled leftward and “R” for filled rightward.

The obfuscated executable is only provided for you to try out the expected logic, in case you are unclear about the descriptions in documents. For your own implementation, if you run the program in IntelliJ, the symbols can be displayed properly so you do not have to change them.

## Sep 17th

Two TODOs are missed in game/map/cells/FillableCell.java. You need to implement the two constructors
FillableCell(@NotNull Coordinate coord) and FillableCell(@NotNull Coordinate coord, @Nullable Pipe pipe).
