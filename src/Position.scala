class Position(
            val width: Int,
            val height: Int,
            var map: Array[Array[Char]]
          ) {

  var discovered: Array[Array[Boolean]] = Array.ofDim(width, height)

  var positionX: Int = 1
  var positionY: Int = 1
  var direction: Int = 0

  discovered(positionX)(positionY) = true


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
      discovered(positionX)(positionY) = true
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

    if (dX < 0 || dX >= width || dY < 0 || dX >= height) return false
    return map(dX)(dY) != '#'
  }


}
