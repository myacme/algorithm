# 算法项目简介

这是一个Java算法项目，包含了多种经典算法的实现，涵盖排序算法、搜索算法、图论算法等。项目主要用于学习和实践各种算法，并提供实际应用示例。

## 项目结构

```
algorithm/
├── src/
│   ├── longestPath/          # 最长路径算法
│   │   ├── bean/             # 数据结构定义
│   │   │   ├── Line.java
│   │   │   ├── LineAndPoint.java
│   │   │   └── Point.java
│   │   └── LongestPathUtil.java
│   ├── shortestPath/         # 最短路径算法
│   │   ├── AStar.java       # A*算法
│   │   ├── BFS.java         # 广度优先搜索
│   │   ├── Dijkstra.java    # 迪杰斯特拉算法
│   │   └── JgraphTTest.java # JGraphT库测试
│   ├── ComputedExpression.java  # 表达式计算
│   ├── EightDigit.java      # 八数码问题（A*算法）
│   ├── LqClass.java         # 力扣相关算法
│   ├── Sort.java            # 排序算法集合
│   ├── Stairs.java          # 爬楼梯问题
│   ├── 多个重复两次数据找一个不重复的数据.java  # 数组查找问题
│   └── 滑动窗口.java        # 滑动窗口算法
├── pom.xml                  # Maven配置文件
└── algorithm.iml            # IntelliJ IDEA项目配置
```

## 功能模块

### 1. 排序算法 (Sort.java)
实现了多种经典排序算法：
- 冒泡排序 (Bubble Sort)
- 选择排序 (Selection Sort)  
- 插入排序 (Insertion Sort)
- 快速排序 (Quick Sort)
- 希尔排序 (Shell Sort)
- 归并排序 (Merge Sort)
- 基数排序 (Radix Sort)
- 计数排序 (Counting Sort)

### 2. 图论算法

#### 最短路径算法
- **Dijkstra算法**: 实现了经典的迪杰斯特拉最短路径算法
- **A*算法**: 启发式搜索算法，用于寻路和图遍历
- **BFS算法**: 广度优先搜索算法
- **JGraphT测试**: 使用JGraphT图论库进行测试

#### 最长路径算法
- **LongestPathUtil**: 实现了寻找图中最长路径的工具类
- 支持点只经过一次和边只经过一次的不同策略
- 提供深度优先和广度优先两种搜索方式

### 3. 搜索算法

#### 八数码问题 (EightDigit.java)
- 使用A*算法解决八数码（或N数码）问题
- 实现了启发式函数（曼哈顿距离）
- 包含完整的状态空间搜索和路径回溯

### 4. 经典算法问题
- **滑动窗口**: 实现滑动窗口相关算法
- **数组查找**: 寻找数组中只出现一次的数字
- **爬楼梯问题**: 动态规划解法
- **表达式计算**: 计算数学表达式的值

## 技术栈

- Java 8+
- Maven 3+
- JGraphT (图论算法库)

## 依赖管理

项目通过Maven进行依赖管理，在pom.xml中配置了JGraphT库：

```xml
<dependency>
    <groupId>org.jgrapht</groupId>
    <artifactId>jgrapht-core</artifactId>
    <version>1.5.2</version>
</dependency>
```

## 使用说明

1. 克隆项目到本地
2. 使用IDE导入Maven项目
3. 编译运行各个算法类中的main方法进行测试

## 学习价值

该项目涵盖了计算机科学中重要的算法类型，适合：
- 算法学习者巩固基础
- 准备技术面试
- 理解算法设计思想
- 实践编程技巧

每个算法都有详细的注释和清晰的实现，便于理解和学习。