package shortestPath;


import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleWeightedGraph;

/**
 * 找出最长路径工具类
 *
 * @author ljx
 * @version 1.0.0
 * @create 2025/2/20 下午3:40
 */
public class JgraphTTest {

    public static void main(String[] args) {
        // 创建一个加权图
        Graph<String, DefaultWeightedEdge> graph = new SimpleWeightedGraph<>(DefaultWeightedEdge.class);
        // 添加顶点
        String v1 = "A";
        String v2 = "B";
        String v3 = "C";
        String v4 = "D";
        graph.addVertex(v1);
        graph.addVertex(v2);
        graph.addVertex(v3);
        graph.addVertex(v4);
        // 添加带权重的边
        DefaultWeightedEdge e1 = graph.addEdge(v1, v2);
        graph.setEdgeWeight(e1, 1.0);
        DefaultWeightedEdge e2 = graph.addEdge(v2, v3);
        graph.setEdgeWeight(e2, 1.0);
        DefaultWeightedEdge e3 = graph.addEdge(v1, v3);
        graph.setEdgeWeight(e3, 1.0);
        DefaultWeightedEdge e4 = graph.addEdge(v3, v4);
        graph.setEdgeWeight(e4, 1.0);
        DefaultWeightedEdge e5 = graph.addEdge(v2, v4);
        graph.setEdgeWeight(e5, 1.0);
        // 使用 Dijkstra 算法计算最短路径
        DijkstraShortestPath<String, DefaultWeightedEdge> dijkstraAlg = new DijkstraShortestPath<>(graph);
        GraphPath<String, DefaultWeightedEdge> path = dijkstraAlg.getPath(v1, v4);
        // 输出最短路径
        if (path != null) {
            System.out.println("最短路径: " + path.getVertexList());
            System.out.println("路径权重: " + path.getWeight());
        } else {
            System.out.println("没有找到从 " + v1 + " 到 " + v4 + " 的路径");
        }
    }
}
