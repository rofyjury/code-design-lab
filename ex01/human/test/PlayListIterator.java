package test;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class PlayListIterator implements Iterator<String> {
	private Deque<Item> stack;

	public PlayListIterator(PlayList pl) {
		stack = new ArrayDeque<>();
		stack.push(pl);
	}

	@Override
	public boolean hasNext() {
		return stack.peek() != null;

	}

	@Override
	public String next() {
		while (hasNext()) {
			Item current = stack.pop();
			if (current instanceof PlayList) {
				PlayList pl = (PlayList) current;
				for (int i = pl.getItems().length - 1; i >= 0; i--) {
					stack.push(pl.getItems()[i]);
				}
			}
			else {
				return current.name;
			} 
		}
		throw new IllegalStateException("No more items to iterate.");
	}


}