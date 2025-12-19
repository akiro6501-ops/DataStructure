package biydaalt3l;

import java.util.*;

class Edge {

	int src, dest, weight;

	Edge(int s, int d, int w) {

		src = s;

		dest = d;

		weight = w;

	}

}

public class BoruvkaMST {

	class Subset {

		int parent, rank;

	}

	int find(Subset[] subsets, int i) {

		if (subsets[i].parent != i)

			subsets[i].parent = find(subsets, subsets[i].parent);

		return subsets[i].parent;

	}

	void union(Subset[] subsets, int x, int y) {

		int rootX = find(subsets, x);

		int rootY = find(subsets, y);

		if (subsets[rootX].rank < subsets[rootY].rank)

			subsets[rootX].parent = rootY;

		else if (subsets[rootX].rank > subsets[rootY].rank)

			subsets[rootY].parent = rootX;

		else {

			subsets[rootY].parent = rootX;

			subsets[rootX].rank++;

		}

	}

	public List<Edge> boruvka(int V, List<Edge> edges) {

		List<Edge> mst = new ArrayList<>();

		Subset[] s = new Subset[V];

		for (int i = 0; i < V; i++) {

			s[i] = new Subset();

			s[i].parent = i;

		}

		int trees = V;

		while (trees > 1) {

			Edge[] cheap = new Edge[V];

			boolean merged = false;

			for (Edge e : edges) {

				int a = find(s, e.src), b = find(s, e.dest);

				if (a == b)
					continue;

				if (cheap[a] == null || e.weight < cheap[a].weight)
					cheap[a] = e;

				if (cheap[b] == null || e.weight < cheap[b].weight)
					cheap[b] = e;

			}

			for (Edge e : cheap) {

				if (e != null) {

					int a = find(s, e.src), b = find(s, e.dest);

					if (a != b) {

						mst.add(e);

						union(s, a, b);

						trees--;

						merged = true;

					}

				}

			}

			if (!merged)
				break;

		}

		return mst;

	}

// Нийт жинг тооцоолох

	public int totalWeight(List<Edge> mst) {

		return mst.stream().mapToInt(e -> e.weight).sum();

	}

	public static void main(String[] args) {

		int V = 6;

		List<Edge> edges = new ArrayList<>();

		edges.add(new Edge(0, 1, 4));

		edges.add(new Edge(0, 2, 4));

		edges.add(new Edge(1, 2, 2));

		edges.add(new Edge(1, 0, 4));

		edges.add(new Edge(2, 0, 4));

		edges.add(new Edge(2, 1, 2));

		edges.add(new Edge(2, 3, 3));

		edges.add(new Edge(2, 5, 2));

		edges.add(new Edge(2, 4, 4));

		edges.add(new Edge(3, 2, 3));

		edges.add(new Edge(3, 4, 3));

		edges.add(new Edge(4, 2, 4));

		edges.add(new Edge(4, 3, 3));

		edges.add(new Edge(5, 2, 2));

		edges.add(new Edge(5, 4, 3));

		BoruvkaMST boruvka = new BoruvkaMST();

		List<Edge> mst = boruvka.boruvka(V, edges);

		System.out.println("\nМинимум Бүрхэгч Мод(MST)");

		for (Edge e : mst) {

			System.out.println(e.src + " -- " + e.dest + " == " + e.weight);

		}

		System.out.println("Нийт жин = " + boruvka.totalWeight(mst));

	}

}