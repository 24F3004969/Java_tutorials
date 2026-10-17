package org.java_tutorials.dsa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class LudoGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Ludo");
            BoardPanel bp = new BoardPanel();
            f.setLayout(new BorderLayout());
            f.add(bp, BorderLayout.CENTER);
            f.add(bp.controlsPanel, BorderLayout.SOUTH);
            f.pack();
            f.setResizable(true);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
        });
    }

    // =========================================================
    //  BOARD PANEL
    // =========================================================
    static class BoardPanel extends JPanel {

        static final int N = 15;
        static final int CELL = 38;
        static final int MARGIN = 26;
        static final int BOARD = N * CELL;
        static final int W = BOARD + 2 * MARGIN;
        static final int H = BOARD + 2 * MARGIN;

        // 52-cell main track (row, col)
        static final int[][] PATH = {
                {6,1},{6,2},{6,3},{6,4},{6,5},
                {5,6},{4,6},{3,6},{2,6},{1,6},{0,6},
                {0,7},
                {0,8},{1,8},{2,8},{3,8},{4,8},{5,8},
                {6,9},{6,10},{6,11},{6,12},{6,13},{6,14},
                {7,14},
                {8,14},{8,13},{8,12},{8,11},{8,10},{8,9},
                {9,8},{10,8},{11,8},{12,8},{13,8},{14,8},
                {14,7},
                {14,6},{13,6},{12,6},{11,6},{10,6},{9,6},
                {8,5},{8,4},{8,3},{8,2},{8,1},{8,0},
                {7,0},
                {6,0}
        };

        // 5 home-column cells per player (index = player*5 + k)
        static final int[][] HOME_COL = {
                {7,1},{7,2},{7,3},{7,4},{7,5},      // Red
                {1,7},{2,7},{3,7},{4,7},{5,7},      // Green
                {7,13},{7,12},{7,11},{7,10},{7,9},  // Yellow
                {13,7},{12,7},{11,7},{10,7},{9,7}   // Blue
        };

        static final int[] START_IDX = {0, 13, 26, 39};

        static final Color[] COLORS = {
                new Color(215, 60, 60),
                new Color(60, 175, 90),
                new Color(240, 190, 50),
                new Color(70, 120, 220)
        };
        static final String[] NAMES = {"Red", "Green", "Yellow", "Blue"};

        // Safe squares (cannot be captured on)
        static final Set<Integer> SAFE =
                new HashSet<>(Arrays.asList(0, 8, 13, 21, 26, 34, 39, 47));

        // Top-left corner (row, col) of each 6x6 home yard
        static final int[][] CORNER = {{0,0},{0,9},{9,9},{9,0}};

        // 4 token slot positions per player inside the yard
        static final int[][][] YARD = {
                {{2,2},{2,3},{3,2},{3,3}},
                {{2,11},{2,12},{3,11},{3,12}},
                {{11,11},{11,12},{12,11},{12,12}},
                {{11,2},{11,3},{12,2},{12,3}}
        };

        // tokens[p*4 + i] = steps taken:
        //   -1  = in yard
        //   0..50 = on main track
        //   51..55 = on home column
        //   56 = reached home
        int[] tokens = new int[16];

        int current = 0;
        int dice = 0;
        boolean rolled = false;
        boolean gameOver = false;
        int sixCount = 0;
        Random rnd = new Random();

        boolean[] isAI = {false, true, true, true};

        JButton rollBtn;
        JLabel statusLabel;
        DicePanel dicePanel;
        JPanel controlsPanel;

        BoardPanel() {
            setPreferredSize(new Dimension(W, H));
            setBackground(new Color(245, 242, 235));
            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    handleClick(e.getX(), e.getY());
                }
            });
            buildControls();
            newGame();
        }

        void buildControls() {
            controlsPanel = new JPanel(new BorderLayout(8, 8));
            controlsPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 10, 12));
            controlsPanel.setBackground(new Color(240, 236, 226));

            JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
            left.setOpaque(false);

            rollBtn = new JButton("Roll Dice");
            rollBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
            rollBtn.setFocusPainted(false);
            rollBtn.addActionListener(e -> {
                if (!isAI[current] && !gameOver) rollDice();
            });

            JButton newBtn = new JButton("New Game");
            newBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
            newBtn.setFocusPainted(false);
            newBtn.addActionListener(e -> newGame());

            left.add(rollBtn);
            left.add(newBtn);

            statusLabel = new JLabel("Red's turn. Press Roll.", SwingConstants.CENTER);
            statusLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

            dicePanel = new DicePanel();
            dicePanel.setPreferredSize(new Dimension(52, 52));

            controlsPanel.add(left, BorderLayout.WEST);
            controlsPanel.add(statusLabel, BorderLayout.CENTER);
            controlsPanel.add(dicePanel, BorderLayout.EAST);
        }

        void newGame() {
            Arrays.fill(tokens, -1);
            current = 0;
            dice = 0;
            rolled = false;
            gameOver = false;
            sixCount = 0;
            dicePanel.setValue(0);
            setStatus("Red's turn. Press Roll.");
            rollBtn.setEnabled(!isAI[current]);
            repaint();
        }

        void setStatus(String s) {
            statusLabel.setText(s);
        }

        int px(int col) { return MARGIN + col * CELL; }
        int py(int row) { return MARGIN + row * CELL; }

        // ===================== GAME LOGIC =====================

        void rollDice() {
            if (gameOver || rolled) return;

            dice = 1 + rnd.nextInt(6);
            rolled = true;
            dicePanel.setValue(dice);
            repaint();

            List<int[]> moves = validMoves(current, dice);

            if (moves.isEmpty()) {
                setStatus(NAMES[current] + " rolled " + dice + " — no valid move.");
                repaint();
                javax.swing.Timer t =
                        new javax.swing.Timer(900, e -> endTurn());
                t.setRepeats(false);
                t.start();
                return;
            }

            if (isAI[current]) {
                setStatus(NAMES[current] + " rolled " + dice + " ...");
                repaint();
                javax.swing.Timer t = new javax.swing.Timer(650, e -> {
                    if (gameOver) return;
                    List<int[]> mv = validMoves(current, dice);
                    if (mv.isEmpty()) { endTurn(); return; }
                    int[] choice = aiChoose(mv);
                    applyMove(choice[0], choice[1]);
                });
                t.setRepeats(false);
                t.start();
            } else {
                setStatus(NAMES[current] + " rolled " + dice + ". Click a token to move.");
                repaint();
            }
        }

        List<int[]> validMoves(int p, int d) {
            List<int[]> res = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                int s = tokens[p * 4 + i];
                if (s == -1) {
                    if (d == 6) res.add(new int[]{i, 0});
                } else if (s < 56 && s + d <= 56) {
                    res.add(new int[]{i, s + d});
                }
            }
            return res;
        }

        int[] aiChoose(List<int[]> moves) {
            int best = 0;
            int bestScore = Integer.MIN_VALUE;
            for (int k = 0; k < moves.size(); k++) {
                int[] mv = moves.get(k);
                int ti = mv[0], target = mv[1];
                int score = 0;

                // Capture bonus
                if (target <= 50) {
                    int idx = (START_IDX[current] + target) % 52;
                    if (!SAFE.contains(idx)) {
                        for (int q = 0; q < 4; q++) {
                            if (q == current) continue;
                            for (int j = 0; j < 4; j++) {
                                int s = tokens[q * 4 + j];
                                if (s >= 0 && s <= 50 &&
                                        (START_IDX[q] + s) % 52 == idx) {
                                    score += 200;
                                }
                            }
                        }
                    }
                }

                if (target == 56) score += 150;         // reach home
                else if (target >= 51) score += 60;     // enter home column
                if (tokens[current * 4 + ti] == -1) score += 50; // leave yard

                score += target; // prefer advancing

                if (score > bestScore) {
                    bestScore = score;
                    best = k;
                }
            }
            return moves.get(best);
        }

        void applyMove(int ti, int target) {
            int p = current;
            tokens[p * 4 + ti] = target;

            // Capture opponents on the same main-track square
            if (target <= 50) {
                int idx = (START_IDX[p] + target) % 52;
                if (!SAFE.contains(idx)) {
                    for (int q = 0; q < 4; q++) {
                        if (q == p) continue;
                        for (int j = 0; j < 4; j++) {
                            int s = tokens[q * 4 + j];
                            if (s >= 0 && s <= 50 &&
                                    (START_IDX[q] + s) % 52 == idx) {
                                tokens[q * 4 + j] = -1;
                            }
                        }
                    }
                }
            }

            repaint();

            if (allHome(p)) {
                gameOver = true;
                setStatus(NAMES[p] + " wins!  Congratulations!");
                rollBtn.setEnabled(false);
                repaint();
                return;
            }

            javax.swing.Timer t = new javax.swing.Timer(380, e -> {
                if (gameOver) return;
                if (dice == 6) {
                    sixCount++;
                    if (sixCount >= 3) {
                        setStatus(NAMES[p] + " rolled three 6s — turn forfeited.");
                        javax.swing.Timer t2 = new javax.swing.Timer(700, e2 -> endTurn());
                        t2.setRepeats(false);
                        t2.start();
                    } else {
                        rolled = false;
                        dice = 0;
                        dicePanel.setValue(0);
                        setStatus(NAMES[p] + " gets another turn (rolled 6).");
                        repaint();
                        if (isAI[p]) {
                            javax.swing.Timer t2 = new javax.swing.Timer(650, e2 -> rollDice());
                            t2.setRepeats(false);
                            t2.start();
                        }
                    }
                } else {
                    endTurn();
                }
            });
            t.setRepeats(false);
            t.start();
        }

        boolean allHome(int p) {
            for (int i = 0; i < 4; i++)
                if (tokens[p * 4 + i] != 56) return false;
            return true;
        }

        void endTurn() {
            if (gameOver) return;
            sixCount = 0;
            rolled = false;
            dice = 0;
            dicePanel.setValue(0);

            int guard = 0;
            do {
                current = (current + 1) % 4;
                guard++;
            } while (allHome(current) && guard < 8);

            setStatus(NAMES[current] + "'s turn. Press Roll.");
            rollBtn.setEnabled(!isAI[current]);
            repaint();

            if (isAI[current]) {
                javax.swing.Timer t = new javax.swing.Timer(700, e -> rollDice());
                t.setRepeats(false);
                t.start();
            }
        }

        // ===================== POSITION HELPERS =====================

        List<double[]> tokenPositions() {
            List<double[]> list = new ArrayList<>();

            for (int p = 0; p < 4; p++) {
                for (int i = 0; i < 4; i++) {
                    int s = tokens[p * 4 + i];
                    double x, y;

                    if (s == -1) {
                        int r = YARD[p][i][0], c = YARD[p][i][1];
                        x = px(c) + CELL / 2.0;
                        y = py(r) + CELL / 2.0;
                    } else if (s <= 50) {
                        int idx = (START_IDX[p] + s) % 52;
                        x = px(PATH[idx][1]) + CELL / 2.0;
                        y = py(PATH[idx][0]) + CELL / 2.0;
                    } else if (s <= 55) {
                        int k = s - 51;
                        int[] hc = HOME_COL[p * 5 + k];
                        x = px(hc[1]) + CELL / 2.0;
                        y = py(hc[0]) + CELL / 2.0;
                    } else {
                        double cx = MARGIN + 7.5 * CELL;
                        double cy = MARGIN + 7.5 * CELL;
                        double off = CELL * 0.55;
                        if (p == 0)      { x = cx - off; y = cy; }
                        else if (p == 1) { x = cx; y = cy - off; }
                        else if (p == 2) { x = cx + off; y = cy; }
                        else             { x = cx; y = cy + off; }
                    }
                    list.add(new double[]{x, y, p, i});
                }
            }

            // Offset stacked tokens so they don't overlap
            Map<String, List<double[]>> groups = new HashMap<>();
            for (double[] d : list) {
                String key = ((int) (d[0] / 6)) + ":" + ((int) (d[1] / 6));
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(d);
            }
            for (List<double[]> grp : groups.values()) {
                int n = grp.size();
                if (n <= 1) continue;
                for (int k = 0; k < n; k++) {
                    double[] d = grp.get(k);
                    double ang = 2 * Math.PI * k / n - Math.PI / 2;
                    double off = CELL * 0.20;
                    d[0] += Math.cos(ang) * off;
                    d[1] += Math.sin(ang) * off;
                }
            }
            return list;
        }

        void handleClick(int mx, int my) {
            if (gameOver || !rolled || isAI[current]) return;

            List<int[]> moves = validMoves(current, dice);
            if (moves.isEmpty()) return;

            List<double[]> positions = tokenPositions();
            int chosen = -1;
            double bestDist = CELL * 0.65;

            for (int[] mv : moves) {
                int ti = mv[0];
                for (double[] pos : positions) {
                    if ((int) pos[2] == current && (int) pos[3] == ti) {
                        double dx = pos[0] - mx, dy = pos[1] - my;
                        double dist = Math.sqrt(dx * dx + dy * dy);
                        if (dist < bestDist) {
                            bestDist = dist;
                            chosen = ti;
                        }
                    }
                }
            }

            if (chosen >= 0) {
                for (int[] mv : moves) {
                    if (mv[0] == chosen) {
                        applyMove(mv[0], mv[1]);
                        return;
                    }
                }
            }
        }

        // ===================== PAINTING =====================

        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            drawBoard(g);
            drawTokens(g);
        }

        void drawBoard(Graphics2D g) {
            // Board background
            g.setColor(Color.WHITE);
            g.fillRect(MARGIN, MARGIN, BOARD, BOARD);

            // Yards
            for (int p = 0; p < 4; p++) {
                int r = CORNER[p][0], c = CORNER[p][1];
                g.setColor(COLORS[p]);
                g.fillRect(px(c), py(r), 6 * CELL, 6 * CELL);
                g.setColor(Color.WHITE);
                g.fillRect(px(c + 1), py(r + 1), 4 * CELL, 4 * CELL);
                g.setColor(COLORS[p].darker());
                g.setStroke(new BasicStroke(2f));
                g.drawRect(px(c), py(r), 6 * CELL, 6 * CELL);
                g.setStroke(new BasicStroke(1f));
            }

            // Token slots inside yards
            for (int p = 0; p < 4; p++) {
                for (int i = 0; i < 4; i++) {
                    int r = YARD[p][i][0], c = YARD[p][i][1];
                    int cx = px(c) + CELL / 2, cy = py(r) + CELL / 2;
                    int rad = (int) (CELL * 0.38);
                    g.setColor(new Color(255, 255, 255, 220));
                    g.fillOval(cx - rad, cy - rad, 2 * rad, 2 * rad);
                }
            }

            // Main track cells
            for (int[] cell : PATH) {
                g.setColor(Color.WHITE);
                g.fillRect(px(cell[1]), py(cell[0]), CELL, CELL);
                g.setColor(new Color(160, 160, 160));
                g.drawRect(px(cell[1]), py(cell[0]), CELL, CELL);
            }

            // Colored start cells
            for (int p = 0; p < 4; p++) {
                int idx = START_IDX[p];
                int r = PATH[idx][0], c = PATH[idx][1];
                g.setColor(COLORS[p]);
                g.fillRect(px(c) + 1, py(r) + 1, CELL - 1, CELL - 1);
                g.setColor(new Color(80, 80, 80));
                g.drawRect(px(c), py(r), CELL, CELL);
            }

            // Home columns
            for (int p = 0; p < 4; p++) {
                for (int k = 0; k < 5; k++) {
                    int[] hc = HOME_COL[p * 5 + k];
                    g.setColor(COLORS[p]);
                    g.fillRect(px(hc[1]) + 1, py(hc[0]) + 1, CELL - 1, CELL - 1);
                    g.setColor(new Color(255, 255, 255, 90));
                    g.drawRect(px(hc[1]), py(hc[0]), CELL, CELL);
                }
            }

            // Center triangles
            int cx = MARGIN + 7 * CELL + CELL / 2;
            int cy = MARGIN + 7 * CELL + CELL / 2;
            int x0 = px(6), y0 = py(6), x1 = px(9), y1 = py(9);

            g.setColor(COLORS[0]);
            g.fillPolygon(new int[]{x0, x0, cx}, new int[]{y0, y1, cy}, 3);
            g.setColor(COLORS[1]);
            g.fillPolygon(new int[]{x0, x1, cx}, new int[]{y0, y0, cy}, 3);
            g.setColor(COLORS[2]);
            g.fillPolygon(new int[]{x1, x1, cx}, new int[]{y0, y1, cy}, 3);
            g.setColor(COLORS[3]);
            g.fillPolygon(new int[]{x0, x1, cx}, new int[]{y1, y1, cy}, 3);

            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(2f));
            g.drawRect(x0, y0, 3 * CELL, 3 * CELL);
            g.setStroke(new BasicStroke(1f));

            // Safe-square stars
            for (int idx : SAFE) {
                int r = PATH[idx][0], c = PATH[idx][1];
                drawStar(g, px(c) + CELL / 2, py(r) + CELL / 2, CELL * 0.32);
            }

            // Outer border
            g.setColor(new Color(60, 40, 20));
            g.setStroke(new BasicStroke(3f));
            g.drawRect(MARGIN, MARGIN, BOARD, BOARD);
            g.setStroke(new BasicStroke(1f));
        }

        void drawStar(Graphics2D g, int cx, int cy, double radius) {
            int n = 5;
            int[] xs = new int[2 * n];
            int[] ys = new int[2 * n];
            for (int i = 0; i < 2 * n; i++) {
                double r = (i % 2 == 0) ? radius : radius * 0.45;
                double a = -Math.PI / 2 + i * Math.PI / n;
                xs[i] = (int) (cx + r * Math.cos(a));
                ys[i] = (int) (cy + r * Math.sin(a));
            }
            g.setColor(new Color(120, 90, 30, 170));
            g.fillPolygon(xs, ys, 2 * n);
        }

        void drawTokens(Graphics2D g) {
            List<double[]> positions = tokenPositions();

            // Highlight tokens that the human can move
            Set<Integer> highlight = new HashSet<>();
            if (!gameOver && rolled && !isAI[current]) {
                for (int[] mv : validMoves(current, dice))
                    highlight.add(current * 4 + mv[0]);
            }

            for (double[] pos : positions) {
                int p = (int) pos[2];
                double x = pos[0], y = pos[1];
                int tokenKey = p * 4 + (int) pos[3];
                boolean hl = highlight.contains(tokenKey);
                double radius = CELL * 0.36;

                if (hl) {
                    g.setColor(new Color(255, 240, 0, 180));
                    g.fillOval((int) (x - radius - 5), (int) (y - radius - 5),
                            (int) (2 * radius + 10), (int) (2 * radius + 10));
                }

                // Shadow
                g.setColor(new Color(0, 0, 0, 60));
                g.fillOval((int) (x - radius + 2), (int) (y - radius + 3),
                        (int) (2 * radius), (int) (2 * radius));

                // Body
                g.setColor(COLORS[p].darker());
                g.fillOval((int) (x - radius), (int) (y - radius),
                        (int) (2 * radius), (int) (2 * radius));
                g.setColor(COLORS[p]);
                g.fillOval((int) (x - radius + 2), (int) (y - radius + 2),
                        (int) (2 * radius - 4), (int) (2 * radius - 4));

                // Shine
                g.setColor(new Color(255, 255, 255, 200));
                g.fillOval((int) (x - radius * 0.45), (int) (y - radius * 0.45),
                        (int) (radius * 0.9), (int) (radius * 0.9));
            }
        }
    }

    // =========================================================
    //  DICE PANEL
    // =========================================================
    static class DicePanel extends JPanel {
        int value = 0;

        DicePanel() { setOpaque(false); }

        void setValue(int v) { value = v; repaint(); }

        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int size = Math.min(w, h) - 4;
            int x = (w - size) / 2, y = (h - size) / 2;

            g.setColor(Color.WHITE);
            g.fillRoundRect(x, y, size, size, 12, 12);
            g.setColor(new Color(60, 60, 60));
            g.setStroke(new BasicStroke(2f));
            g.drawRoundRect(x, y, size, size, 12, 12);

            if (value == 0) return;

            int r = Math.max(3, size / 11);
            int cx = x + size / 2, cy = y + size / 2;
            int d = size / 4;

            int[][] pips;
            switch (value) {
                case 1: pips = new int[][]{{cx, cy}}; break;
                case 2: pips = new int[][]{{cx - d, cy - d}, {cx + d, cy + d}}; break;
                case 3: pips = new int[][]{{cx - d, cy - d}, {cx, cy}, {cx + d, cy + d}}; break;
                case 4: pips = new int[][]{{cx - d, cy - d}, {cx + d, cy - d},
                        {cx - d, cy + d}, {cx + d, cy + d}}; break;
                case 5: pips = new int[][]{{cx - d, cy - d}, {cx + d, cy - d}, {cx, cy},
                        {cx - d, cy + d}, {cx + d, cy + d}}; break;
                default:
                    pips = new int[][]{{cx - d, cy - d}, {cx + d, cy - d},
                            {cx - d, cy},     {cx + d, cy},
                            {cx - d, cy + d}, {cx + d, cy + d}}; break;
            }

            g.setColor(new Color(200, 40, 40));
            for (int[] pp : pips)
                g.fillOval(pp[0] - r, pp[1] - r, 2 * r, 2 * r);
        }
    }
} 