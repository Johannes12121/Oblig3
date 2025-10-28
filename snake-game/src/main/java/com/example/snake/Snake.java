public class Snake {
    private List<Point> body;
    private Direction direction;
    private boolean isGrowing;

    public Snake(int initialX, int initialY) {
        body = new ArrayList<>();
        body.add(new Point(initialX, initialY));
        direction = Direction.RIGHT;
        isGrowing = false;
    }

    public void move() {
        Point head = body.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }

        body.add(0, newHead);
        if (!isGrowing) {
            body.remove(body.size() - 1);
        } else {
            isGrowing = false;
        }
    }

    public void grow() {
        isGrowing = true;
    }

    public List<Point> getBody() {
        return body;
    }

    public void setDirection(Direction newDirection) {
        if ((direction == Direction.UP && newDirection != Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection != Direction.UP) ||
            (direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
            direction = newDirection;
        }
    }

    public Direction getDirection() {
        return direction;
    }
}