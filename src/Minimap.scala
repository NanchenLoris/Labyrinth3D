import hevs.graphics.FunGraphics

import java.awt.{Color, Polygon}

class Minimap (
              val cellSize: Int
              ){

  def draw(g: FunGraphics, maps: Maps, position: Position): Unit = {

    for (y <- 0 until maps.height) {
      for (x <- 0 until maps.width) {
        if (!position.discovered(y)(x)) g.setColor(Color.GRAY)
        else if (maps.map(y)(x) == '#') g.setColor(Color.BLACK)
        else if (maps.map(y)(x) == 'S') g.setColor(Color.BLUE)
        else if (maps.map(y)(x) == 'E') g.setColor(Color.GREEN)
        else g.setColor(Color.WHITE)
        g.drawFillRect(x * cellSize, y * cellSize, cellSize, cellSize)
      }
    }

    g.setColor(Color.RED)
    g.drawFillRect(position.positionX * cellSize, position.positionY * cellSize, cellSize, cellSize)

    drawArrow(g, position)
  }

  def drawArrow(g: FunGraphics, position: Position): Unit = {
    val centerX: Int = position.positionX * cellSize + cellSize / 2
    val centerY: Int = position.positionY * cellSize + cellSize / 2

    var tipX: Int = centerX
    var tipY: Int = centerY

    position.direction match {
      case 0 => tipX += cellSize
      case 1 => tipY += cellSize
      case 2 => tipX -= cellSize
      case 3 => tipY -= cellSize
    }

    g.setColor(Color.RED)
    g.drawLine(centerX, centerY, tipX, tipY)
    g.drawFillRect(tipX -2, tipY -2, 4, 4)
  }
}
