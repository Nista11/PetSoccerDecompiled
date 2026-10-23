# PetSoccerDecompile

This project contains the decompiled Java code of Techland's 2002 Pet Soccer game.
The game runs with the chromeengine.dll, likely written in C/C++, and also loads the Java class bytecodes from code.pak, with code_inf.pak being a list of the original .class filenames, and a required file.
However the code can be expanded with new classes without needing to specify them in that file.
The game also uses custom .src files, containing an animation language, likely used by the C/C++ engine.
PetSoccer.exe just appends {CurrentGameDir}\jre\bin\classic to PATH, then calls petsoccer.bum (the actual exe).

I managed to modify things with the following:

Decompiled the .class files into .java files  (with vineflower), refactored code to run (used chrome engine source files from chrome game as reference when needed, mostly some nested classes issues), used java 8 sdk but made options to compile to 1.4, used by the game, 
put the compiled .class filed into a zip archive, renamed code.pak, added to root game.

