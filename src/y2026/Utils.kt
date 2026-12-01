package y2026

import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
internal fun readInput(name: String) = Path("src/y2026/$name.txt").readText().trim().lines()