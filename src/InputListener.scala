import hevs.graphics.FunGraphics
import java.awt.event.{KeyAdapter, KeyEvent, MouseAdapter, MouseEvent}

object InputListener extends App{

  def listenKey(fg: FunGraphics):Unit = {
    fg.setKeyManager(new KeyAdapter() {
      override def keyPressed(e: KeyEvent): Unit = {
        e.getKeyChar match {
          case 'w' => println("The key 'W' was pressed")
          case 's' => println("The key 'S' was pressed")
          case 'a' => println("The key 'A' was pressed")
          case 'd' => println("The key 'D' was pressed")
          case _ => println("Invalid key pressed")
        }
      }
    })
  }

  def listenMouse(fg: FunGraphics): Array[Int] = {
    var mouseCoordinate: Array[Int] = new Array(2)
    fg.addMouseListener(new MouseAdapter() {
      override def mouseClicked(e: MouseEvent): Unit = {
        val event = e

        // Get the mouse position from the event
        val posx = event.getX
        val posy = event.getY

        mouseCoordinate(0) = posx
        mouseCoordinate(1) = posy

      }
    })
    return mouseCoordinate
  }




}
