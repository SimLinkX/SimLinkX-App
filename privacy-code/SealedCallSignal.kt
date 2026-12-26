// Android app · the incoming-call wake-up, sealed before it leaves the phone
internal fun seal(key: ByteArray, plain: ByteArray): String {
    val nonce = ByteArray(12).also(rnd::nextBytes)        // rnd = SecureRandom
    val c = Cipher.getInstance("AES/GCM/NoPadding")
    c.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, nonce))
    c.updateAAD(AAD)
    return Base64.encodeToString(nonce + c.doFinal(plain), Base64.NO_WRAP)
}
// `key` is 256 bits, made on YOUR iPhone and handed to your Android phone over the
// encrypted link when you pair. We never receive it.
