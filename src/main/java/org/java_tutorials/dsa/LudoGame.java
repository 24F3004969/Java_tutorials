package org.java_tutorials.dsa;

import javax.swing.*;
import javax.swing.Timer;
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
            f.add(bp.niyantranPanel, BorderLayout.SOUTH);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
        });
    }

    static class BoardPanel extends JPanel {
        static final int N = 15, CELL = 38, MARGIN = 26;
        static final int BOARD = N * CELL, W = BOARD + 2 * MARGIN, H = BOARD + 2 * MARGIN;

        static final int[][] raasta = {
                {6,1},{6,2},{6,3},{6,4},{6,5},{5,6},{4,6},{3,6},{2,6},{1,6},{0,6},{0,7},
                {0,8},{1,8},{2,8},{3,8},{4,8},{5,8},{6,9},{6,10},{6,11},{6,12},{6,13},{6,14},{7,14},
                {8,14},{8,13},{8,12},{8,11},{8,10},{8,9},{9,8},{10,8},{11,8},{12,8},{13,8},{14,8},{14,7},
                {14,6},{13,6},{12,6},{11,6},{10,6},{9,6},{8,5},{8,4},{8,3},{8,2},{8,1},{8,0},{7,0},{6,0}
        };
        static final int[][] gharColumn = {
                {7,1},{7,2},{7,3},{7,4},{7,5},
                {1,7},{2,7},{3,7},{4,7},{5,7},
                {7,13},{7,12},{7,11},{7,10},{7,9},
                {13,7},{12,7},{11,7},{10,7},{9,7}
        };
        static final int[] shuruIndex = {0, 13, 26, 39};
        static final Color[] rang = {
                new Color(215,60,60), new Color(60,175,90),
                new Color(240,190,50), new Color(70,120,220)
        };
        static final String[] naam = {"Red","Green","Yellow","Blue"};
        static final Set<Integer> surakshit =
                new HashSet<>(Arrays.asList(0,8,13,21,26,34,39,47));
        static final int[][] kona = {{0,0},{0,9},{9,9},{9,0}};
        static final int[][][] aangan = {
                {{2,2},{2,3},{3,2},{3,3}}, {{2,11},{2,12},{3,11},{3,12}},
                {{11,11},{11,12},{12,11},{12,12}}, {{11,2},{11,3},{12,2},{12,3}}
        };

        int[] goti = new int[16];
        int abhiKaun = 0, pasa = 0, chhakkaGinti = 0;
        boolean pasaFeka = false, khelKhatam = false;
        Random rnd = new Random();
        boolean[] aiHai = {false, true, true, true};
        JButton pasaButton;
        JLabel statusLabel;
        DicePanel pasaPanel;
        JPanel niyantranPanel;

        BoardPanel() {
            setPreferredSize(new Dimension(W, H));
            setBackground(new Color(245,242,235));
            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) { clickSambhalo(e.getX(), e.getY()); }
            });
            niyantranBanao();
            nayaKhel();
        }

        void niyantranBanao() {
            niyantranPanel = new JPanel(new BorderLayout(8,8));
            niyantranPanel.setBorder(BorderFactory.createEmptyBorder(8,12,10,12));
            niyantranPanel.setBackground(new Color(240,236,226));
            JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
            left.setOpaque(false);
            pasaButton = new JButton("Roll Dice");
            pasaButton.setFont(new Font("SansSerif", Font.BOLD, 15));
            pasaButton.setFocusPainted(false);
            pasaButton.addActionListener(e -> { if (!aiHai[abhiKaun] && !khelKhatam) pasaFeko(); });
            JButton nayaBtn = new JButton("New Game");
            nayaBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
            nayaBtn.setFocusPainted(false);
            nayaBtn.addActionListener(e -> nayaKhel());
            left.add(pasaButton);
            left.add(nayaBtn);
            statusLabel = new JLabel("Red's turn. Press Roll.", SwingConstants.CENTER);
            statusLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
            pasaPanel = new DicePanel();
            pasaPanel.setPreferredSize(new Dimension(52,52));
            niyantranPanel.add(left, BorderLayout.WEST);
            niyantranPanel.add(statusLabel, BorderLayout.CENTER);
            niyantranPanel.add(pasaPanel, BorderLayout.EAST);
        }

        void nayaKhel() {
            Arrays.fill(goti, -1);
            abhiKaun = 0; pasa = 0; pasaFeka = false; khelKhatam = false; chhakkaGinti = 0;
            pasaPanel.setValue(0);
            statusSet("Red's turn. Press Roll.");
            pasaButton.setEnabled(!aiHai[abhiKaun]);
            repaint();
        }

        void statusSet(String s) { statusLabel.setText(s); }
        int xNikalo(int col) { return MARGIN + col * CELL; }
        int yNikalo(int row) { return MARGIN + row * CELL; }

        void pasaFeko() {
            if (khelKhatam || pasaFeka) return;
            pasa = 1 + rnd.nextInt(6);
            pasaFeka = true;
            pasaPanel.setValue(pasa);
            repaint();
            List<int[]> chaal = sahiChaal(abhiKaun, pasa);
            if (chaal.isEmpty()) {
                statusSet(naam[abhiKaun] + " rolled " + pasa + " — no valid move.");
                repaint();
                Timer t = new Timer(900, e -> baariKhatam());
                t.setRepeats(false); t.start();
                return;
            }
            if (aiHai[abhiKaun]) {
                statusSet(naam[abhiKaun] + " rolled " + pasa + " ...");
                repaint();
                Timer t = new Timer(650, e -> {
                    if (khelKhatam) return;
                    List<int[]> mv = sahiChaal(abhiKaun, pasa);
                    if (mv.isEmpty()) { baariKhatam(); return; }
                    int[] chun = aiChuno(mv);
                    chaalChalo(chun[0], chun[1]);
                });
                t.setRepeats(false); t.start();
            } else {
                statusSet(naam[abhiKaun] + " rolled " + pasa + ". Click a token to move.");
                repaint();
            }
        }

        List<int[]> sahiChaal(int p, int d) {
            List<int[]> res = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                int s = goti[p*4+i];
                if (s == -1) { if (d == 6) res.add(new int[]{i, 0}); }
                else if (s < 56 && s + d <= 56) res.add(new int[]{i, s + d});
            }
            return res;
        }

        int[] aiChuno(List<int[]> chaal) {
            int best = 0, bestScore = Integer.MIN_VALUE;
            for (int k = 0; k < chaal.size(); k++) {
                int[] mv = chaal.get(k);
                int ti = mv[0], target = mv[1], score = 0;
                if (target <= 50) {
                    int idx = (shuruIndex[abhiKaun] + target) % 52;
                    if (!surakshit.contains(idx))
                        for (int q = 0; q < 4; q++) {
                            if (q == abhiKaun) continue;
                            for (int j = 0; j < 4; j++) {
                                int s = goti[q*4+j];
                                if (s >= 0 && s <= 50 && (shuruIndex[q] + s) % 52 == idx) score += 200;
                            }
                        }
                }
                if (target == 56) score += 150;
                else if (target >= 51) score += 60;
                if (goti[abhiKaun*4+ti] == -1) score += 50;
                score += target;
                if (score > bestScore) { bestScore = score; best = k; }
            }
            return chaal.get(best);
        }

        void chaalChalo(int ti, int target) {
            int p = abhiKaun;
            goti[p*4+ti] = target;
            if (target <= 50) {
                int idx = (shuruIndex[p] + target) % 52;
                if (!surakshit.contains(idx))
                    for (int q = 0; q < 4; q++) {
                        if (q == p) continue;
                        for (int j = 0; j < 4; j++) {
                            int s = goti[q*4+j];
                            if (s >= 0 && s <= 50 && (shuruIndex[q] + s) % 52 == idx) goti[q*4+j] = -1;
                        }
                    }
            }
            repaint();
            if (sabGharPahunche(p)) {
                khelKhatam = true;
                statusSet(naam[p] + " wins!  Congratulations!");
                pasaButton.setEnabled(false);
                repaint();
                return;
            }
            Timer t = new Timer(380, e -> {
                if (khelKhatam) return;
                if (pasa == 6) {
                    chhakkaGinti++;
                    if (chhakkaGinti >= 3) {
                        statusSet(naam[p] + " rolled three 6s — turn forfeited.");
                        Timer t2 = new Timer(700, e2 -> baariKhatam());
                        t2.setRepeats(false); t2.start();
                    } else {
                        pasaFeka = false; pasa = 0; pasaPanel.setValue(0);
                        statusSet(naam[p] + " gets another turn (rolled 6).");
                        repaint();
                        if (aiHai[p]) {
                            Timer t2 = new Timer(650, e2 -> pasaFeko());
                            t2.setRepeats(false); t2.start();
                        }
                    }
                } else baariKhatam();
            });
            t.setRepeats(false); t.start();
        }

        boolean sabGharPahunche(int p) {
            for (int i = 0; i < 4; i++) if (goti[p*4+i] != 56) return false;
            return true;
        }

        void baariKhatam() {
            if (khelKhatam) return;
            chhakkaGinti = 0; pasaFeka = false; pasa = 0; pasaPanel.setValue(0);
            int guard = 0;
            do { abhiKaun = (abhiKaun + 1) % 4; guard++; }
            while (sabGharPahunche(abhiKaun) && guard < 8);
            statusSet(naam[abhiKaun] + "'s turn. Press Roll.");
            pasaButton.setEnabled(!aiHai[abhiKaun]);
            repaint();
            if (aiHai[abhiKaun]) {
                Timer t = new Timer(700, e -> pasaFeko());
                t.setRepeats(false); t.start();
            }
        }

        List<double[]> gotiJagah() {
            List<double[]> list = new ArrayList<>();
            for (int p = 0; p < 4; p++)
                for (int i = 0; i < 4; i++) {
                    int s = goti[p*4+i];
                    double x, y;
                    if (s == -1) {
                        x = xNikalo(aangan[p][i][1]) + CELL/2.0;
                        y = yNikalo(aangan[p][i][0]) + CELL/2.0;
                    } else if (s <= 50) {
                        int idx = (shuruIndex[p] + s) % 52;
                        x = xNikalo(raasta[idx][1]) + CELL/2.0;
                        y = yNikalo(raasta[idx][0]) + CELL/2.0;
                    } else if (s <= 55) {
                        int[] hc = gharColumn[p*5 + (s-51)];
                        x = xNikalo(hc[1]) + CELL/2.0;
                        y = yNikalo(hc[0]) + CELL/2.0;
                    } else {
                        double cx = MARGIN + 7.5*CELL, cy = MARGIN + 7.5*CELL, off = CELL*0.55;
                        if (p == 0)      { x = cx - off; y = cy; }
                        else if (p == 1) { x = cx; y = cy - off; }
                        else if (p == 2) { x = cx + off; y = cy; }
                        else             { x = cx; y = cy + off; }
                    }
                    list.add(new double[]{x, y, p, i});
                }
            Map<String, List<double[]>> samooh = new HashMap<>();
            for (double[] d : list)
                samooh.computeIfAbsent(((int)(d[0]/6)) + ":" + ((int)(d[1]/6)),
                        k -> new ArrayList<>()).add(d);
            for (List<double[]> grp : samooh.values()) {
                int n = grp.size();
                if (n <= 1) continue;
                for (int k = 0; k < n; k++) {
                    double[] d = grp.get(k);
                    double ang = 2*Math.PI*k/n - Math.PI/2, off = CELL*0.20;
                    d[0] += Math.cos(ang)*off;
                    d[1] += Math.sin(ang)*off;
                }
            }
            return list;
        }

        void clickSambhalo(int mx, int my) {
            if (khelKhatam || !pasaFeka || aiHai[abhiKaun]) return;
            List<int[]> chaal = sahiChaal(abhiKaun, pasa);
            if (chaal.isEmpty()) return;
            List<double[]> jagah = gotiJagah();
            int chuniGayi = -1;
            double sabseNazdik = CELL * 0.65;
            for (int[] mv : chaal) {
                int ti = mv[0];
                for (double[] pos : jagah) {
                    if ((int)pos[2] == abhiKaun && (int)pos[3] == ti) {
                        double dx = pos[0] - mx, dy = pos[1] - my;
                        double dist = Math.sqrt(dx*dx + dy*dy);
                        if (dist < sabseNazdik) { sabseNazdik = dist; chuniGayi = ti; }
                    }
                }
            }
            if (chuniGayi >= 0)
                for (int[] mv : chaal)
                    if (mv[0] == chuniGayi) { chaalChalo(mv[0], mv[1]); return; }
        }

        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boardBanao(g);
            gotiBanao(g);
        }

        void boardBanao(Graphics2D g) {
            g.setColor(Color.WHITE);
            g.fillRect(MARGIN, MARGIN, BOARD, BOARD);
            for (int p = 0; p < 4; p++) {
                int r = kona[p][0], c = kona[p][1];
                g.setColor(rang[p]);
                g.fillRect(xNikalo(c), yNikalo(r), 6*CELL, 6*CELL);
                g.setColor(Color.WHITE);
                g.fillRect(xNikalo(c+1), yNikalo(r+1), 4*CELL, 4*CELL);
                g.setColor(rang[p].darker());
                g.setStroke(new BasicStroke(2f));
                g.drawRect(xNikalo(c), yNikalo(r), 6*CELL, 6*CELL);
                g.setStroke(new BasicStroke(1f));
            }
            for (int p = 0; p < 4; p++)
                for (int i = 0; i < 4; i++) {
                    int r = aangan[p][i][0], c = aangan[p][i][1];
                    int cx = xNikalo(c) + CELL/2, cy = yNikalo(r) + CELL/2, rad = (int)(CELL*0.38);
                    g.setColor(new Color(255,255,255,220));
                    g.fillOval(cx-rad, cy-rad, 2*rad, 2*rad);
                }
            for (int[] cell : raasta) {
                g.setColor(Color.WHITE);
                g.fillRect(xNikalo(cell[1]), yNikalo(cell[0]), CELL, CELL);
                g.setColor(new Color(160,160,160));
                g.drawRect(xNikalo(cell[1]), yNikalo(cell[0]), CELL, CELL);
            }
            for (int p = 0; p < 4; p++) {
                int idx = shuruIndex[p], r = raasta[idx][0], c = raasta[idx][1];
                g.setColor(rang[p]);
                g.fillRect(xNikalo(c)+1, yNikalo(r)+1, CELL-1, CELL-1);
                g.setColor(new Color(80,80,80));
                g.drawRect(xNikalo(c), yNikalo(r), CELL, CELL);
            }
            for (int p = 0; p < 4; p++)
                for (int k = 0; k < 5; k++) {
                    int[] hc = gharColumn[p*5+k];
                    g.setColor(rang[p]);
                    g.fillRect(xNikalo(hc[1])+1, yNikalo(hc[0])+1, CELL-1, CELL-1);
                    g.setColor(new Color(255,255,255,90));
                    g.drawRect(xNikalo(hc[1]), yNikalo(hc[0]), CELL, CELL);
                }
            int cx = MARGIN + 7*CELL + CELL/2, cy = MARGIN + 7*CELL + CELL/2;
            int x0 = xNikalo(6), y0 = yNikalo(6), x1 = xNikalo(9), y1 = yNikalo(9);
            g.setColor(rang[0]); g.fillPolygon(new int[]{x0,x0,cx}, new int[]{y0,y1,cy}, 3);
            g.setColor(rang[1]); g.fillPolygon(new int[]{x0,x1,cx}, new int[]{y0,y0,cy}, 3);
            g.setColor(rang[2]); g.fillPolygon(new int[]{x1,x1,cx}, new int[]{y0,y1,cy}, 3);
            g.setColor(rang[3]); g.fillPolygon(new int[]{x0,x1,cx}, new int[]{y1,y1,cy}, 3);
            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(2f));
            g.drawRect(x0, y0, 3*CELL, 3*CELL);
            g.setStroke(new BasicStroke(1f));
            for (int idx : surakshit) {
                int r = raasta[idx][0], c = raasta[idx][1];
                sitaraBanao(g, xNikalo(c) + CELL/2, yNikalo(r) + CELL/2, CELL*0.32);
            }
            g.setColor(new Color(60,40,20));
            g.setStroke(new BasicStroke(3f));
            g.drawRect(MARGIN, MARGIN, BOARD, BOARD);
            g.setStroke(new BasicStroke(1f));
        }

        void sitaraBanao(Graphics2D g, int cx, int cy, double radius) {
            int n = 5;
            int[] xs = new int[2*n], ys = new int[2*n];
            for (int i = 0; i < 2*n; i++) {
                double r = (i % 2 == 0) ? radius : radius * 0.45;
                double a = -Math.PI/2 + i*Math.PI/n;
                xs[i] = (int)(cx + r*Math.cos(a));
                ys[i] = (int)(cy + r*Math.sin(a));
            }
            g.setColor(new Color(120,90,30,170));
            g.fillPolygon(xs, ys, 2*n);
        }

        void gotiBanao(Graphics2D g) {
            List<double[]> jagah = gotiJagah();
            Set<Integer> chamkao = new HashSet<>();
            if (!khelKhatam && pasaFeka && !aiHai[abhiKaun])
                for (int[] mv : sahiChaal(abhiKaun, pasa))
                    chamkao.add(abhiKaun*4 + mv[0]);
            for (double[] pos : jagah) {
                int p = (int)pos[2];
                double x = pos[0], y = pos[1];
                boolean hl = chamkao.contains(p*4 + (int)pos[3]);
                double radius = CELL * 0.36;
                if (hl) {
                    g.setColor(new Color(255,240,0,180));
                    g.fillOval((int)(x-radius-5), (int)(y-radius-5),
                            (int)(2*radius+10), (int)(2*radius+10));
                }
                g.setColor(new Color(0,0,0,60));
                g.fillOval((int)(x-radius+2), (int)(y-radius+3),
                        (int)(2*radius), (int)(2*radius));
                g.setColor(rang[p].darker());
                g.fillOval((int)(x-radius), (int)(y-radius),
                        (int)(2*radius), (int)(2*radius));
                g.setColor(rang[p]);
                g.fillOval((int)(x-radius+2), (int)(y-radius+2),
                        (int)(2*radius-4), (int)(2*radius-4));
                g.setColor(new Color(255,255,255,200));
                g.fillOval((int)(x-radius*0.45), (int)(y-radius*0.45),
                        (int)(radius*0.9), (int)(radius*0.9));
            }
        }
    }

    static class DicePanel extends JPanel {
        int ankh = 0;
        DicePanel() { setOpaque(false); }
        void setValue(int v) { ankh = v; repaint(); }

        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            int size = Math.min(w,h)-4, x = (w-size)/2, y = (h-size)/2;
            g.setColor(Color.WHITE);
            g.fillRoundRect(x, y, size, size, 12, 12);
            g.setColor(new Color(60,60,60));
            g.setStroke(new BasicStroke(2f));
            g.drawRoundRect(x, y, size, size, 12, 12);
            if (ankh == 0) return;
            int r = Math.max(3, size/11), cx = x+size/2, cy = y+size/2, d = size/4;
            int[][] bindu;
            switch (ankh) {
                case 1: bindu = new int[][]{{cx,cy}}; break;
                case 2: bindu = new int[][]{{cx-d,cy-d},{cx+d,cy+d}}; break;
                case 3: bindu = new int[][]{{cx-d,cy-d},{cx,cy},{cx+d,cy+d}}; break;
                case 4: bindu = new int[][]{{cx-d,cy-d},{cx+d,cy-d},{cx-d,cy+d},{cx+d,cy+d}}; break;
                case 5: bindu = new int[][]{{cx-d,cy-d},{cx+d,cy-d},{cx,cy},{cx-d,cy+d},{cx+d,cy+d}}; break;
                default: bindu = new int[][]{{cx-d,cy-d},{cx+d,cy-d},{cx-d,cy},{cx+d,cy},{cx-d,cy+d},{cx+d,cy+d}}; break;
            }
            g.setColor(new Color(200,40,40));
            for (int[] pp : bindu) g.fillOval(pp[0]-r, pp[1]-r, 2*r, 2*r);
        }
    }
}