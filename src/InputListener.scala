import hevs.graphics.FunGraphics
import java.awt.event.{KeyAdapter, KeyEvent}

class InputListener {
  val fg: FunGraphics = new FunGraphics(640, 480)
  var offset = 0


  fg.setKeyManager(new KeyAdapter() {
    override def keyPressed(e: KeyEvent): Unit = {
      if (e.getKeyChar == 'a') println("The key 'A' was pressed")
      if (e.getKeyCode == KeyEvent.VK_RIGHT) offset += 1
    }
  })

  while (true) {
    fg.clear()
    //draw our object
    fg.drawRect(50 + offset * 2, 50 + offset * 2, 75, 75)
    //refresh the screen at 60 FPS
    fg.syncGameLogic(60)
  }
}
