package paintapp.utils;

/**
 * Provides geometry calculations for generating stars and four-point diamond shapes.
 */
public final class StarGeometry {

    private StarGeometry() {}

    /**
     * Calculates the vertices of a star centered at the given coordinates.
     * Four points produce a diamond, while larger point counts alternate
     * between inner and outer vertices.
     *
     * @param centerX the horizontal center of the shape
     * @param centerY the vertical center of the shape
     * @param radius the distance from the center to an outer vertex
     * @param startAngle the starting angle in radians
     * @param points the number of star points, between 4 and 100
     * @return an array containing the x and y coordinates of the vertices
     * @throws IllegalArgumentException if the point count or radius is invalid
     */
    public static double[][] createVertices(
            double centerX,
            double centerY,
            double radius,
            double startAngle,
            int points) {

        if (points < 4 || points > 100) {
            throw new IllegalArgumentException(
                "Choose between 4 and 100 star points."
            );
        }

        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException(
                "Radius must be finite and non-negative."
            );
        }

        int vertexCount = points == 4 ? 4 : points * 2;
        double[] xPoints = new double[vertexCount];
        double[] yPoints = new double[vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            double angle = startAngle
                + i * 2 * Math.PI / vertexCount;

            double vertexRadius = points == 4 || i % 2 == 0
                ? radius
                : radius * 0.45;

            xPoints[i] = centerX + vertexRadius * Math.cos(angle);
            yPoints[i] = centerY + vertexRadius * Math.sin(angle);
        }

        return new double[][] { xPoints, yPoints };
    }
}