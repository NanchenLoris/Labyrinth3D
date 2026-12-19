import hevs.graphics.FunGraphics
import java.awt.Color

class Minimap (
              val cellSize: Int
              ){

  def draw(g: FunGraphics, maps: Maps, position: Position): Unit = {

    for (y <- 0 until maps.height) {
      for (x <- 0 until maps.width) {
        if (maps.map(y)(x) == '#') g.setColor(Color.BLACK)
        else g.setColor(Color.WHITE)
        g.drawFillRect(x * cellSize, y * cellSize, cellSize, cellSize)
      }
    }

    g.setColor(Color.RED)
    g.drawFillRect(position.positionX * cellSize, position.positionY * cellSize, cellSize, cellSize)
  }
}
