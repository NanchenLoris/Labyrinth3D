import hevs.graphics.FunGraphics
import java.awt.event.{KeyAdapter, KeyEvent, MouseAdapter, MouseEvent}

object InputListener {

  var lastKey: Char = ' '
  val mouseCoord: Array[Int] = Array(-1, -1)

  def listenKey(fg: FunGraphics):Unit = {
    fg.setKeyManager(new KeyAdapter() {
      override def keyPressed(e: KeyEvent): Unit = {
        e.getKeyChar match {
          case 'w' => lastKey = 'w'
          case 's' => lastKey = 's'
          case 'a' => lastKey = 'a'
          case 'd' => lastKey = 'd'
          case _ => println("Invalid key pressed")
        }
      }
    })
  }

  def listenMouse(fg: FunGraphics): Unit = {

    fg.addMouseListener(new MouseAdapter() {
      override def mouseClicked(e: MouseEvent): Unit = {

        mouseCoord(0) = e.getX
        mouseCoord(1) = e.getY
      }
    })
  }


  def resetMouse(): Unit = {
    mouseCoord(0) = -1
    mouseCoord(1) = -1
  }




}
