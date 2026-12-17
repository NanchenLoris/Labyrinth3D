class Position(
            val width: Int,
            val height: Int,
            var map: Array[Array[Char]]
          ) {

  var discovered: Array[Array[Boolean]] = Array.ofDim(width, height)

  var positionX: Int = 0
  var positionY: Int = 0
  var direction: Int = 0

  private var tmpX: Int = 0
  private var tmpY: Int = 0
  private var tmpDir: Int = 0


  def move(forward: Boolean): Unit = {
    direction match {
      case 0 => if (forward) tmpX += 1 else tmpX -=1
      case 1 => if (forward) tmpY += 1 else tmpY -=1
      case 2 => if (forward) tmpX -= 1 else tmpX +=1
      case 3 => if (forward) tmpY -= 1 else tmpY +=1
      case _ => println("bruh")
    }

  }

  def rotate(right: Boolean): Unit = {
    if (right) {
      if (tmpDir == 3) tmpDir = 0
      else tmpDir += 1
    } else {
      if (tmpDir == 0) tmpDir = 3
      else tmpDir -= 1
    }
  }

  def handleInput(input: Char): Unit = {
    input match {
      case 'w' => move(true)
      case 'a' => rotate(true)
      case 's' => move(false)
      case 'd' => rotate(false)
      case _ => println("bruh")
    }

    if (checkMove(tmpX, tmpY, tmpDir)) {
      positionX = tmpX
      positionY = tmpY
      direction = tmpDir
      discovered(positionX)(positionY) = true
    } else {
      tmpX = positionX
      tmpY = positionY
      tmpDir = direction
    }

  }

  def checkMove(dX: Int, dY: Int, dir: Int): Boolean = {

    if (map(dX)(dY) == '#') return false
    else return true
  }


}
