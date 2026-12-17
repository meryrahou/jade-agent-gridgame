# Reference edits

`colored-trails-reference-edits.patch` holds my local edits (May 2025) to a classmate's
Colored Trails project (Fadouaslm/Colored-Trails-game, commit c31dc4d) that I used as a
reference: moved sources into `src/`, replaced the busy-wait loop in `PlayerAgent` with
`block()`, fixed icon paths and start positions in `MainAgent`.

Apply with: `git apply colored-trails-reference-edits.patch` inside a clone of that repo at c31dc4d.
