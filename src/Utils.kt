import java.math.BigInteger
import java.security.MessageDigest

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

fun Any?.println(pre: String? = null, post: String? = null) {
    var sb = ""
    if (pre != null) sb += pre
    sb += this
    if (post != null) sb += post
    kotlin.io.println(sb)
}
