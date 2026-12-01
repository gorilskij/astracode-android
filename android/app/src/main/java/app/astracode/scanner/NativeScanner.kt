package app.astracode.scanner

import java.nio.ByteBuffer

/**
 * The native library, `rust/astracode-android` (built by `build-rust.sh`): the astracode
 * scanner, and astracode-text to read what a code holds.
 */
internal object NativeScanner {
    init {
        System.loadLibrary("astracode_android")
    }

    /**
     * Find and read the codes in a camera frame.
     *
     * @param luma the frame's brightness (Y) plane, as a direct buffer
     * @param rowStride bytes per row of [luma], of which the first [width] are pixels
     * @param findSize look for stars in a copy of the frame shrunk to this many pixels on its
     *   longer side, which is quicker but misses small stars; 0 looks at full resolution
     * @return the codes found, packed as [parseCodes] expects, or null if nothing could be scanned
     */
    @JvmStatic
    external fun scan(luma: ByteBuffer, width: Int, height: Int, rowStride: Int, findSize: Int): ByteArray?

    /**
     * The text of a code's payload, read by astracode-text: its version, then the text.
     *
     * @param bits the payload's bits packed into bytes, first bit highest
     * @param bitLength how many of those bits are the payload
     * @return the text, or null if the payload is not text of a version this app knows
     */
    @JvmStatic
    external fun text(bits: ByteArray, bitLength: Int): String?
}
