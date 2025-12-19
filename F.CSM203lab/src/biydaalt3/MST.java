package biydaalt3;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

class Vertex {
	int x, y;

	public Vertex(int x, int y) {
		this.x = x;
		this.y = y;
	}
}

class Edge implements Comparable<Edge> {
	public int src, dest;
	public int weight;

	public Edge(int s, int d, int w) {
		src = s;
		dest = d;
		weight = w;
	}

	@Override
	public int compareTo(Edge o) {
		return Integer.compare(this.weight, o.weight);
	}
}

public class MST extends JFrame {
	private static final long serialVersionUID = 1L;
	private static final int WIDTH = 800, HEIGHT = 600;

	private final java.util.List<Vertex> vertices = new ArrayList<>();
	private final java.util.List<Edge> mstEdges = new ArrayList<>();

	private final GraphPanel graphPanel;

	public MST() {
		setTitle("Prim MST Visualizer");
		setSize(new Dimension(WIDTH, HEIGHT));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		graphPanel = new GraphPanel();
		add(graphPanel, BorderLayout.CENTER);

		JButton run = new JButton("Prim Algorithm");
		run.addActionListener(_ -> {
			prim();
			graphPanel.repaint();
		});

		JButton clearBtn = new JButton("Clear All");
		clearBtn.addActionListener(_ -> {
			clearAll();
			graphPanel.repaint();
		});

		JPanel p = new JPanel();
		p.add(run);
		p.add(clearBtn);
		add(p, BorderLayout.SOUTH);

	}

	public void addVertex(int x, int y) {
		vertices.add(new Vertex(x, y));
		System.out.println("Added vertex " + (vertices.size() - 1));
	}

	public int dist(int i, int j) {
		Vertex a = vertices.get(i);
		Vertex b = vertices.get(j);
		return (int) Math.round(Math.hypot(a.x - b.x, a.y - b.y));
	}

	public java.util.List<Vertex> getVertices() {
		return vertices;
	}

	public java.util.List<Edge> getMstEdges() {
		return mstEdges;
	}

	public void clearAll() {
		vertices.clear();
		mstEdges.clear();
	}

	public void prim() {
		
		System.out.println("MST Completed:");
		for (Edge e : mstEdges)
			System.out.println(e.src + " - " + e.dest + " (" + e.weight + ")");
	}

	private class GraphPanel extends JPanel {
		private static final long serialVersionUID = 1L;

		public GraphPanel() {
			setBackground(Color.WHITE);

			addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {

					addVertex(e.getX(), e.getY());

					repaint();
				}
			});
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);

			g.setColor(Color.BLUE);
			for (int i = 0; i < vertices.size(); i++) {
				Vertex v = vertices.get(i);
				g.fillOval(v.x - 8, v.y - 8, 16, 16);
				g.setColor(Color.RED);
				g.drawString(Integer.toString(i), v.x - 4, v.y + 20);
				g.setColor(Color.BLUE);
			}

			g.setColor(Color.GREEN.darker());
			for (Edge e : mstEdges) {
				if (e.src < vertices.size() && e.dest < vertices.size()) {
					Vertex a = vertices.get(e.src);
					Vertex b = vertices.get(e.dest);
					g.drawLine(a.x, a.y, b.x, b.y);
					g.setColor(Color.BLACK);
					g.drawString(Integer.toString(e.weight), (a.x + b.x) / 2, (a.y + b.y) / 2);
					g.setColor(Color.GREEN.darker());
				}
			}
		}
	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {
			MST frame = new MST();
			frame.setVisible(true);
		});
	}
}
