class Maps (
             val width: Int,
             val height: Int
           ) {

  val map: Array[Array[Char]] = Array.ofDim(height, width)

  def createMap(): Unit = {

    for (y <- 0 until height) {
      for (x <- 0 until width) {

        if (x == 0 || y == 0 || x == width - 1 || y == height - 1) map(y)(x) = '#'
        else map(y)(x) = '@'
      }
    }

    map(1)(1) = 'S'
    map(height -2)(width -2) = 'E'
  }
}