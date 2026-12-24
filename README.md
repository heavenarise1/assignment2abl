Assignment 2 — Playlist
A console-based Java application modeling the core of a music streaming app. It demonstrates encapsulation, immutable objects, association, and aggregation using plain arrays without external collections or exceptions. Artists cannot be modified after creation, songs track their own play and like counts with safe validation, and playlists store ordered song references. The same song object can be shared across multiple playlists while keeping its playback statistics synchronized.
Compile and Run
Requires Java 17 or newer (no package declarations are used). Run these commands from the project root directory:
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
Design Notes & Reflection
Why getArtist() may return the object itself, while getSongs() must return a new array:
Artist is immutable—all of its fields are private final and it has no setters—so returning the direct reference is safe because external code cannot change its state. In contrast, Java arrays are mutable; if getSongs() returned the internal songs array directly, a caller could replace elements, insert null, or corrupt the playlist order from outside the class. Returning a copy protects the playlist's encapsulation.
Why the link between Playlist and Song is an aggregation:
A Song has an independent lifecycle and does not rely on a Playlist to exist. It can be created before being added to any playlist, shared across several playlists at the same time, and remain alive even after being removed from a playlist or after the playlist is discarded.
One bug I met and how I fixed it:
During implementation, remove(int index) shifted the remaining songs one cell to the left and decremented count, but initially left the old song reference in the freed last cell (songs[count]). This caused a stale reference to remain inside the array. I fixed it by explicitly setting songs[count] = null after decrementing count.
AI Use
Used AI (Gemini) to draft the initial class boilerplate, test structure, and README layout, then reviewed, compiled, and verified the code locally. AI code completion in the IDE is turned off.
