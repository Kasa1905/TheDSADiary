class FreqStack {
	private final Map<Integer, Deque<Integer>> freqToStack = new HashMap<>();
	private final Map<Integer, Integer> numToMaxFreq = new HashMap<>();
	private int maxFreq;
	public FreqStack() {}
	public void push(int val) {
		var freq = numToMaxFreq.compute(val, (k, v) -> v == null ? 1 : ++v);
		freqToStack.computeIfAbsent(freq, k -> new ArrayDeque<>())
				   .push(val);
		maxFreq = Math.max(maxFreq, freq);
	}
	public int pop() {
		var stack = freqToStack.get(maxFreq);
		var top = stack.pop();
		numToMaxFreq.compute(top, (k, v) -> --v);
		if (stack.isEmpty())
			maxFreq--;
		return top;
	}
}