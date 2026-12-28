class Position(
            val width: Int,
            val height: Int,
            var map: Array[Array[Char]]
          ) {

  var discovered: Array[Array[Boolean]] = Array.ofDim(height, width)

  var positionX: Int = 1
  var positionY: Int = 1
  var direction: Int = 0

  for (y <- 0 until height) {
    for (x <- 0 until width) {
      if (map(y)(x) == 'S') {
        positionX = x
        positionY = y
      }
    }
  }

  discover()


  def move(forward: Boolean): Unit = {
    var newX: Int = positionX
    var newY: Int = positionY

    direction match {
      case 0 => if (forward) newX += 1 else newX -=1
      case 1 => if (forward) newY += 1 else newY -=1
      case 2 => if (forward) newX -= 1 else newX +=1
      case 3 => if (forward) newY -= 1 else newY +=1
    }

    if (checkMove(newX, newY)) {
      positionX = newX
      positionY = newY
      discover()
    }
  }

  def rotate(right: Boolean): Unit = {
    if (right) {
      if (direction == 3) direction = 0
      else direction += 1
    } else {
      if (direction == 0) direction = 3
      else direction -= 1
    }
  }

  def handleInput(input: Char): Unit = {
    input match {
      case 'w' => move(true)
      case 'a' => rotate(false)
      case 's' => move(false)
      case 'd' => rotate(true)
      case _ =>
    }

  }

  def checkMove(dX: Int, dY: Int): Boolean = {

    if (dX < 0 || dX >= width || dY < 0 || dY >= height) return false
    return map(dY)(dX) != '#'
  }

  def discover(): Unit =  {
    for (dY <- -1 to 1) {
      for (dX <- -1 to 1) {
        val x: Int = positionX + dX
        val y: Int = positionY + dY

        if(x >= 0 && x < width && y >= 0 && y < height) discovered(y)(x) = true
      }
    }
  }

  def isFinished(): Boolean = {
    return map(positionY)(positionX) == 'E'
  }


}
