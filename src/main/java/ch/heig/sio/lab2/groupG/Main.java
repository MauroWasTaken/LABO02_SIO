package ch.heig.sio.lab2.groupG;

import ch.heig.sio.lab2.coloring.Coloring;
import ch.heig.sio.lab2.coloring.ColoringAlgorithm;
import ch.heig.sio.lab2.graph.Graph;
import ch.heig.sio.lab2.graph.GraphReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class Main {

  private static final int WARMUP_RUNS = 5;
  private static final int MEASURED_RUNS = 10;

  public static void main(String[] args) throws IOException {
    Path dataDir = Path.of(args.length > 0 ? args[0] : "data");

    //ColoringAlgorithm algorithm = new TrivialColoring();
    ArrayList<ColoringAlgorithm> algorithms = new ArrayList<>();
    algorithms.add(new DSATURColoring());
    algorithms.add(new LargestFirstColoring());

    //lecture des fichiers
    List<Path> files;
    try (Stream<Path> stream = Files.list(dataDir)) {
      files = stream.filter(p -> p.toString().endsWith(".txt")).sorted().toList();
    }
    //traitemenet
    for (Path file : files) {
      Graph graph;
      //verification de validité du graph
      try {
        graph = GraphReader.read(file);
      } catch (IOException e) {
        System.err.println(file.getFileName() + " : " + e.getMessage());
        continue;
      }

      System.out.println(file.getFileName().toString().split("\\.")[0] + " " + getInfo(graph));
      double[] times = new double[2];
      int[] colors = new int[2];
      for (int i = 0 ; i < algorithms.toArray().length; i++){
        //warmup runs
        for (int w = 0; w < WARMUP_RUNS; w++) {
          algorithms.get(i).color(graph);
        }
        //prise des mesures
        long totalTime = 0;
        Coloring coloring = null;
        for (int r = 0; r < MEASURED_RUNS; r++) {
          long start = System.nanoTime();
          coloring = algorithms.get(i).color(graph);
          totalTime += System.nanoTime() - start;
        }
        times[i] = (double) totalTime / MEASURED_RUNS / 1_000.0;
        colors[i] = coloring.colorCount();
        System.out.printf("  %-16s %5d couleurs  %8.2f µs  %s%n",
            algorithms.get(i).name(), colors[i], times[i],
            coloring.isProperFor(graph) ? "OK" : "INVALIDE");

      }
      System.out.printf("  Gain relatif de DSATUR sur LF sur les couleurs      : %f%% \n", (double)(colors[1]-colors[0])/colors[1] * 100) ;
      System.out.printf("  Augmentation relative entre DSATUR sur le temps     : %f%% \n\n", (times[0]-times[1])/times[1] * 100);
    }
  }

  /**
   * Helper function pour afficher informations sur le graphe
   * @param g le graphe en question
   * @return string formaté avec les informations du graphe
   */
  private static String getInfo(Graph g){
    int n = g.vertexCount();
    int m =  g.edgeCount();
    double density = 0;
    if (n >= 2) {
      density = (2 * (double)m) / (n * (n-1));
    }
    return "[n=" + n + ", m=" + m + ", ∆=" + g.maxDegree() + ", D=" + density + "]";
  }
}
