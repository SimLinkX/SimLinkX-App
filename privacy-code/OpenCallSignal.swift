// iPhone app · the same signal, opened on the iPhone that made the key
private func open(_ b64: String) -> PushedCall? {
    guard let d = Data(base64Encoded: b64), d.count > 28,
          let box = try? AES.GCM.SealedBox(combined: d),
          let plain = try? AES.GCM.open(box, using: key, authenticating: aad) else { return nil }
    return try? JSONDecoder().decode(PushedCall.self, from: plain)
}
// Without `key` nobody, our server included, can read who is calling.
