# SimLinkX relay · what it does with that wake-up
def push(b):
    token, c = b["token"], b["c"]          # c = the sealed blob above
    payload = {"c": c, "aps": {}}          # passed on to Apple as is
    ...send to Apple Push for this one device...
    stats[f"push {code}"] += 1             # only a counter is kept
# Tokens and payloads are never written to disk. Request logging is off.
