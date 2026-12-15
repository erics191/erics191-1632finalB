class Edge {
    StateNode previous;
    String addedPart;

    Edge(StateNode previous, String addedPart) {
        this.previous = previous;
        this.addedPart = addedPart;
    }
}
