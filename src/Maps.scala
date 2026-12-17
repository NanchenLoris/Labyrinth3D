class Maps (
            val width: Int,
            val height: Int
          ) {

  var map: Array[Array[Char]] = Array.ofDim(width, height)

  def createMap(): Unit = {
    for (i <- 0 until width) {
      map(0)(i) = '#'
      map(height -1)(i) = '#'
    }
    for (i <- 1 until (height-1)) {
      for (j <- 1 until (width-1)) {
        map(i)(j) = '@'

        map(i)(0) = '#'
        map(i)(width -1) = '#'
      }
    }
  }
}
