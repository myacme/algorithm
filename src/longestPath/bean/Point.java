package longestPath.bean;


import java.util.List;

/**
 * @author ljx
 * @version 1.0.0
 * @create 2025/2/20 下午3:41
 */

public class Point {

    private String point;

    private String next;

    private int level;

    List<Line> lines;


    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Point) {
            return this == obj;
        }
        if (obj instanceof String) {
            return this.point.equals(obj);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return point.hashCode();
    }

    public String getPoint() {
        return point;
    }

    public void setPoint(String point) {
        this.point = point;
    }

    public String getNext() {
        return next;
    }

    public void setNext(String next) {
        this.next = next;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<Line> getLines() {
        return lines;
    }

    public void setLines(List<Line> lines) {
        this.lines = lines;
    }
}
