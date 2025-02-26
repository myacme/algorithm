package longestPath.bean;


import java.util.Objects;

/**
 * @author ljx
 * @version 1.0.0
 * @create 2025/2/20 下午3:41
 */
//@Data
public class Line {

    private String id;

    private String start;


    private String end;

    private String first;

    private Line last;

    private int level;

    public Line() {
    }

    public Line(String start, String end) {
        this.start = start;
        this.end = end;
    }

    public Line(String id, String start, String end) {
        this.id = id;
        this.start = start;
        this.end = end;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getFirst() {
        return first;
    }

    public void setFirst(String first) {
        this.first = first;
    }

    public Line getLast() {
        return last;
    }

    public void setLast(Line last) {
        this.last = last;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getNode() {
        return Objects.equals(first, start) ? end : start;
    }

    @Override
    public String toString() {
        return "Line{" +
                "id='" + id + '\'' +
                ", start='" + start + '\'' +
                ", end='" + end + '\'' +
                ", frist='" + first + '\'' +
                ", level=" + level +
                ", last=" + last +
                '}';
    }
}
