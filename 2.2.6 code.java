import javax.swing.JOptionPane;

public class EquationSolverFull {
    public static void main(String[] args) {
        String[] options = {
                "Linear (1 variable)",
                "Linear system (2 variables)",
                "Quadratic (1 variable)"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose the type of equation to solve:",
                "Equation Solver",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case 0 -> solveLinear1Var();
            case 1 -> solveLinear2Var();
            case 2 -> solveQuadratic();
            default -> JOptionPane.showMessageDialog(null, "No option selected.");
        }
    }

    static void solveLinear1Var() {
        double a = Double.parseDouble(JOptionPane.showInputDialog("Enter a:"));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Enter b:"));

        if (a == 0) {
            if (b == 0) {
                JOptionPane.showMessageDialog(null,
                        "Equation: " + a + "x + " + b + " = 0\n" +
                                "Equation has infinitely many solutions.");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Equation: " + a + "x + " + b + " = 0\n" +
                                "Equation has no solution.");
            }
        } else {
            double x = -b / a;
            JOptionPane.showMessageDialog(null,
                    "Equation: " + a + "x + " + b + " = 0\n" +
                            "Equation has one solution: x = " + x);
        }
    }

    static void solveLinear2Var() {
        double a11 = Double.parseDouble(JOptionPane.showInputDialog("Enter a11:"));
        double a12 = Double.parseDouble(JOptionPane.showInputDialog("Enter a12:"));
        double b1 = Double.parseDouble(JOptionPane.showInputDialog("Enter b1:"));
        double a21 = Double.parseDouble(JOptionPane.showInputDialog("Enter a21:"));
        double a22 = Double.parseDouble(JOptionPane.showInputDialog("Enter a22:"));
        double b2 = Double.parseDouble(JOptionPane.showInputDialog("Enter b2:"));

        double D = a11 * a22 - a21 * a12;
        double D1 = b1 * a22 - b2 * a12;
        double D2 = a11 * b2 - a21 * b1;

        String eq = "System:\n" +
                a11 + "x1 + " + a12 + "x2 = " + b1 + "\n" +
                a21 + "x1 + " + a22 + "x2 = " + b2 + "\n";

        if (D == 0) {
            if (D1 == 0 && D2 == 0) {
                JOptionPane.showMessageDialog(null, eq + "System has infinitely many solutions.");
            } else {
                JOptionPane.showMessageDialog(null, eq + "System has no solution.");
            }
        } else {
            double x1 = D1 / D;
            double x2 = D2 / D;
            JOptionPane.showMessageDialog(null,
                    eq + "System has one solution:\n" +
                            "x1 = " + x1 + "\n" +
                            "x2 = " + x2);
        }
    }

    static void solveQuadratic() {
        double a = Double.parseDouble(JOptionPane.showInputDialog("Enter a:"));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Enter b:"));
        double c = Double.parseDouble(JOptionPane.showInputDialog("Enter c:"));

        String eq = "Equation: " + a + "x^2 + " + b + "x + " + c + " = 0\n";

        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    JOptionPane.showMessageDialog(null, eq + "Equation has infinitely many solutions.");
                } else {
                    JOptionPane.showMessageDialog(null, eq + "Equation has no solution.");
                }
            } else {
                double x = -c / b;
                JOptionPane.showMessageDialog(null, eq + "Linear solution: x = " + x);
            }
            return;
        }

        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            JOptionPane.showMessageDialog(null, eq + "Equation has no real roots.");
        } else if (delta == 0) {
            double x = -b / (2 * a);
            JOptionPane.showMessageDialog(null, eq + "Equation has a double root: x = " + x);
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            JOptionPane.showMessageDialog(null,
                    eq + "Equation has two distinct roots:\n" +
                            "x1 = " + x1 + "\n" +
                            "x2 = " + x2);
        }
    }
}
