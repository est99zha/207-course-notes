/**
 * Represents a rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with a width and a height.
   *
   * @param w the width of the rectangle.
   * @param h the height of the rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate the area of the rectangle.
   *
   * @return the area of this rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor by which both dimensions are scaled.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determines whether this rectangle has a larger area than anoth rectangle.
   *
   * @param other the rectangle to compare with.
   * @return true if this rectangle has a larger area, false otherwise.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
