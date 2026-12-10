
- Capturing (phase 1) the event travels down from window through each ancestor to the target. Listeners run here only with { caputre: true }
- Bubbling (phase 3) after the target, the event travels back up through every ancestor to window. Listeners run here by default.
- Delegation: one listener on a parent handles all its children--even ones added later