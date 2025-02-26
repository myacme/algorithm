package longestPath.bean;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author ljx
 * @version 1.0.0
 * @create 2025/2/20 下午5:05
 */
public class LineAndPoint {

    private List<Line> lines;

    private List<String> points;

    private String start;

    private String end;

    private int size;

    public LineAndPoint() {
        this.lines = new ArrayList<>();
        this.points = new ArrayList<>();
    }

    public LineAndPoint( LineAndPoint lineAndPoint) {
        this.lines = lineAndPoint.lines;
        this.points = lineAndPoint.points;
        this.start = lineAndPoint.start;
        this.end = lineAndPoint.end;
        this.size = lineAndPoint.size;
    }

    public void reverse() {
        Collections.reverse(lines);
        Collections.reverse(points);
        size = points.size();
    }

    public List<Line> getLines() {
        return lines;
    }

    public void setLines(List<Line> lines) {
        this.lines = lines;
    }

    public List<String> getPoints() {
        return points;
    }

    public void setPoints(List<String> points) {
        this.points = points;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
