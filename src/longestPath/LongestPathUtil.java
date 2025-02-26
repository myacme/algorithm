package longestPath;


import longestPath.bean.Line;
import longestPath.bean.LineAndPoint;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 找出最长路径工具类
 *
 * @author ljx
 * @version 1.0.0
 * @create 2025/2/20 下午3:40
 */
public class LongestPathUtil {

    /**
     * 获取最长路径（广度优先） ，每个点只经过一次
     *
     * @param lines 所有连在一起的线段
     * @return LineAndPoint
     */
    public static LineAndPoint get(List<Line> lines) {
        List<String> edgeNodes = getEdgeNodes(lines);
        if (edgeNodes == null) {
            return null;
        }
        List<LineAndPoint> lineAndPoints = new ArrayList<>();
        for (String edgeNode : edgeNodes) {
            LineAndPoint bfs = getLineAndPoint(edgeNode, null, lines);
            lineAndPoints.add(bfs);
        }
        return lineAndPoints.stream().max(Comparator.comparing(LineAndPoint::getSize)).get();
    }

    /**
     * 获取最长路径（广度优先） ，每个线段经过一次，点可能经过多次
     *
     * @param lines 所有连在一起的线段
     * @return LineAndPoint
     */
    public static LineAndPoint getByLine(List<Line> lines) {
        List<String> edgeNodes = getEdgeNodes(lines);
        if (edgeNodes == null) {
            return null;
        }
        List<LineAndPoint> lineAndPoints = new ArrayList<>();
        for (String edgeNode : edgeNodes) {
            LineAndPoint lineAndPoint = getLineAndPointByLine(edgeNode, null, lines);
            lineAndPoints.add(lineAndPoint);
        }
        return lineAndPoints.stream().max(Comparator.comparing(LineAndPoint::getSize)).get();
    }


    /**
     * 获取最长路径（深度优先）
     *
     * @param node  开始节点
     * @param end   结束节点
     * @param lines 所有连在一起的线段
     * @return LineAndPoint
     */
    public static LineAndPoint getLineAndPoint(String node, String end, List<Line> lines) {
        LineAndPoint lineAndPoint = new LineAndPoint();
        Line line = dfs1(node, end, null, lines, new HashSet<>(), null, 0);
        if (end == null) {
            end = line.getNode();
        }
        lineAndPoint.setEnd(end);
        lineAndPoint.getPoints().add(end);
        //反向找出路径
        while (true) {
            lineAndPoint.getLines().add(line);
            // 判断节点是否与上一个节点重复，去不重复的节点
            end = end.equals(line.getEnd()) ? line.getStart() : line.getEnd();
            lineAndPoint.getPoints().add(end);
            if (line.getLast() == null) {
                break;
            }
            line = line.getLast();
        }
        lineAndPoint.setStart(node);
        lineAndPoint.reverse();
        // 重置
        clearLines(lines);
        return lineAndPoint;
    }

    /**
     * 反向找出路径
     *
     * @param line 线段
     * @return LineAndPoint
     */
    public static LineAndPoint getLineAndPoint(Line line) {
        LineAndPoint lineAndPoint = new LineAndPoint();
        String end = line.getNode();
        lineAndPoint.setEnd(end);
        lineAndPoint.getPoints().add(end);
        //反向找出路径
        while (true) {
            lineAndPoint.getLines().add(line);
            // 判断节点是否与上一个节点重复，去不重复的节点
            end = end.equals(line.getEnd()) ? line.getStart() : line.getEnd();
            lineAndPoint.getPoints().add(end);
            if (line.getLast() == null) {
                lineAndPoint.setStart(line.getFirst());
                break;
            }
            line = line.getLast();
        }
        lineAndPoint.reverse();
        return lineAndPoint;
    }

    /**
     * 获取最长路径（深度优先）
     *
     * @param node  起点
     * @param end   终点
     * @param lines 所有的线段
     * @return LineAndPoint
     */
    public static LineAndPoint getLineAndPointByLine(String node, String end, List<Line> lines) {
        Line lastLine = null;
        for (Line line : lines) {
            if (isNextLine(node, line)) {
                lastLine = line;
                lastLine.setFirst(node);
            }
        }
        List<LineAndPoint> lineAndPoints = new ArrayList<>();
        dfs2(lastLine, end, lines, new HashSet<>(), 1, lineAndPoints);
        // 重置
        clearLines(lines);
        return lineAndPoints.stream().max(Comparator.comparing(LineAndPoint::getSize)).get();
    }


    /**
     * 递归获取最长路径（深度优先），不能进同一个点的循环， 点只经过一次
     *
     * @param node     当前节点
     * @param lastLine 当前节点的上一段线
     * @param lines    所有连在一起的线段
     * @param visited  访问过的节点
     * @param maxLine  最长路径的线段
     * @param level    循环深度
     * @return 当前分支最长路径的线段
     */
    public static Line dfs(String node, String end, Line lastLine, List<Line> lines, Set<String> visited, Line maxLine, int level) {
        visited.add(node);
        //是否边缘节点
        boolean notFound = true;
        if (end == null || !end.equals(node)) {
            for (Line line : lines) {
                if (isNextLine(node, lastLine, line)) {
                    if (notFound) {
                        level++;
                        notFound = false;
                    }
                    String nextNode = line.getStart().equals(node) ? line.getEnd() : line.getStart();
                    //循环判断，遇到循环节点，则回退到分叉节点
                    if (!visited.contains(nextNode)) {
                        line.setLast(lastLine);
                        Line path = dfs(nextNode, end, line, lines, visited, maxLine, level);
                        if (maxLine == null || path.getLevel() >= maxLine.getLevel()) {
                            maxLine = path;
                        }
                    } else {
                        lastLine.setLevel(0);
                    }
                }
            }
        }
        if ((end == null && notFound) || (end != null && end.equals(node))) {
            lastLine.setLevel(level);
            lastLine.setFirst(lastLine.getStart().equals(node) ? lastLine.getEnd() : lastLine.getStart());
            maxLine = lastLine;
        }
        visited.remove(node);
        return maxLine;
    }

    /**
     * 递归获取最长路径（深度优先） ，在循环里面停下，点只经过一次
     *
     * @param node     当前节点
     * @param lastLine 当前节点的上一段线
     * @param lines    所有连在一起的线段
     * @param visited  访问过的节点
     * @param maxLine  最长路径的线段
     * @param level    循环深度
     * @return 当前分支最长路径的线段
     */
    public static Line dfs1(String node, String end, Line lastLine, List<Line> lines, Set<String> visited, Line maxLine, int level) {
        visited.add(node);
        //是否边缘节点
        boolean notFound = true;
        if (end == null || !end.equals(node)) {
            for (Line line : lines) {
                if (isNextLine(node, lastLine, line)) {
                    String nextNode = line.getStart().equals(node) ? line.getEnd() : line.getStart();
                    //循环判断，遇到循环节点，则回退到分叉节点
                    if (!visited.contains(nextNode)) {
                        if (notFound) {
                            level++;
                            notFound = false;
                        }
                        line.setLast(lastLine);
                        Line path = dfs1(nextNode, end, line, lines, visited, maxLine, level);
                        if (maxLine == null || path.getLevel() >= maxLine.getLevel()) {
                            maxLine = path;
                        }
                    }
                }
            }
        }
        if ((end == null && notFound) || (end != null && end.equals(node))) {
            lastLine.setLevel(level);
            lastLine.setFirst(lastLine.getStart().equals(node) ? lastLine.getEnd() : lastLine.getStart());
            maxLine = lastLine;
        }
        visited.remove(node);
        return maxLine;
    }

    /**
     * 递归获取最长路径（深度优先） ，边只经过一次
     *
     * @param lastLine 当前节点的上一段线
     * @param end      结束点
     * @param lines    所有连在一起的线段
     * @param visited  访问过的节点
     * @param level    循环深度
     */
    public static void dfs2(Line lastLine, String end, List<Line> lines, Set<Line> visited, int level, List<LineAndPoint> lineAndPoints) {
        visited.add(lastLine);
        String node = lastLine.getNode();
        //是否边缘节点
        boolean notFound = true;
        if (end == null || !end.equals(node)) {
            for (Line line : lines) {
                if (isNextLine(node, lastLine, line)) {
                    //循环判断，遇到循环节点，则回退到分叉节点
                    if (!visited.contains(line)) {
                        if (notFound) {
                            level++;
                            notFound = false;
                        }
                        line.setFirst(node);
                        line.setLast(lastLine);
                        dfs2(line, end, lines, visited, level, lineAndPoints);
                    }
                }
            }
        }
        if ((end == null && notFound) || (end != null && end.equals(node))) {
            lastLine.setLevel(level);
            lineAndPoints.add(getLineAndPoint(lastLine));
        }
        visited.remove(lastLine);
    }

    /**
     * 找出边缘节点
     *
     * @param lines 所有连在一起的线段
     * @return List<String> 边缘节点
     */
    public static List<String> getEdgeNodes(List<Line> lines) {
        List<String> nodes = new ArrayList<>();
        for (Line line : lines) {
            nodes.add(line.getStart());
            nodes.add(line.getEnd());
        }
        return nodes.stream().collect(
                Collectors.groupingBy(
                        node -> Collections.frequency(nodes, node))
        ).get(1);
    }

    /**
     * 判断是否是下一段
     *
     * @param node     当前线段
     * @param nextLine 下一段线段
     * @return boolean
     */
    public static boolean isNextLine(String node, Line nextLine) {
        return nextLine.getStart().equals(node) || nextLine.getEnd().equals(node);
    }

    /**
     * 判断是否是下一段
     *
     * @param node     当前线段
     * @param nextLine 下一段线段
     * @return boolean
     */
    public static boolean isNextLine(String node, Line lastLine, Line nextLine) {
        if (lastLine == nextLine) {
            return false;
        }
        return nextLine.getStart().equals(node) || nextLine.getEnd().equals(node);
    }

    /**
     * 判断是否是下一段
     *
     * @param line     当前线段
     * @param nextLine 下一段线段
     * @return boolean
     */
    public static boolean isNextLine(Line line, Line nextLine) {
        if (line.getEnd().equals(nextLine.getStart())) {
            return true;
        }
        if (line.getEnd().equals(nextLine.getEnd())) {
            return true;
        }
        if (line.getStart().equals(nextLine.getStart())) {
            return true;
        }
        return line.getStart().equals(nextLine.getEnd());
    }

    /**
     * 清除上级线段和循环深度
     *
     * @param lines 所有连在一起的线段
     */
    public static void clearLines(List<Line> lines) {
        lines.forEach(line -> {
            line.setLast(null);
            line.setLevel(0);
        });
    }

    /**
     * 获取所有连在一起的点
     *
     * @param lines 所有的线段
     * @return List<List < Line>> 连在一起的线段集合
     */
    public static List<List<Line>> getAllPath(List<Line> lines) {
        List<List<Line>> result = new ArrayList<>();
        while (!lines.isEmpty()) {
            List<Line> visited = new ArrayList<>();
            List<Line> nextLine = new ArrayList<>();
            nextLine.add(lines.get(0));
            int lastSzie = 0;
            while (true) {
                List<Line> temp = new ArrayList<>();
                for (Line next : nextLine) {
                    for (Line line : lines) {
                        if (!visited.contains(line) && isNextLine(line, next)) {
                            visited.add(line);
                            temp.add(line);
                        }
                    }
                }
                //如果没有找到线段，则跳出循环
                if (visited.size() == lastSzie) {
                    break;
                }
                lastSzie = visited.size();
                nextLine = temp;
            }
            result.add(visited);
            lines.removeAll(visited);
        }
        return result;
    }


    public static void main(String[] args) {
        List<Line> lines = new ArrayList(List.of(
                new Line("A2", "A"),
                new Line("A1", "A"),
                new Line("A", "B"),
                new Line("B", "C"),
                new Line("C", "D"),
                new Line("D", "E"),
                new Line("E", "F"),
                new Line("B", "B1"),
                new Line("B1", "B2"),
                new Line("C", "C1"),
                new Line("C1", "C2"),
                new Line("C2", "C3"),
                new Line("C3", "C4"),
                new Line("E", "E1"),
                new Line("E1", "E2"),
                new Line("E2", "E3"),
                new Line("E3", "E4"),
                new Line("E5", "E4"),
                new Line("C", "D1"),
                new Line("D1", "D2"),
                new Line("D2", "E"),
                new Line("5", "4"),
                new Line("4", "5"),
                new Line("1", "2"),
                new Line("E6", "E5")
        ));
//        List<Line> lines = new ArrayList(List.of(
//                new Line("A1", "B"),
//                new Line("A2", "B"),
//                new Line("B", "C"),
//                new Line("C", "D"),
//                new Line("D", "E"),
//                new Line("C", "D1"),
//                new Line("D1", "D2"),
//                new Line("D2", "E"),
//                new Line("C", "C1")
//        ));
        List<List<Line>> allPath = getAllPath(lines);
        List<LineAndPoint> lineAndPoints = new ArrayList<>(allPath.size());
        for (List<Line> line : allPath) {
            LineAndPoint lineAndPoint = LongestPathUtil.get(line);
            lineAndPoints.add(lineAndPoint);
        }
//        LineAndPoint lineAndPoint = getLineAndPointByLine("C4", "A", lines);
        System.out.println();
    }
}
