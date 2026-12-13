class StockSpanner {
    Stack<Integer> s = new Stack<>();
    ArrayList<Integer> prices = new ArrayList<>();

    public StockSpanner() {
    }

    public int next(int price) {
        prices.add(price);

        int i = prices.size() - 1;

        while (!s.isEmpty() && prices.get(s.peek()) <= price) {
            s.pop();
        }

        int span;

        if (s.isEmpty()) {
            span = i + 1;
        } else {
            span = i - s.peek();
        }

        s.push(i);

        return span;
    }
}