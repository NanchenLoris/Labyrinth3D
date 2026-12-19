import hevs.graphics.FunGraphics
import java.awt.Toolkit //to get window size

object Main extends App {
  val SCREEN_SIZE = Toolkit.getDefaultToolkit.getScreenSize()
  val SCREEN_WIDTH = SCREEN_SIZE.width
  val SCREEN_HEIGTH = SCREEN_SIZE.height


  def play(): Unit = {
    //initialisation of the game window
    val fg: FunGraphics = new FunGraphics(SCREEN_WIDTH, SCREEN_HEIGTH)

    InputListener.listenKey(fg)
    InputListener.listenMouse(fg)

    startMenu(fg)

    val maps:Maps = new Maps(21,  15)
    maps.createMap()
    val position: Position = new Position(maps.width, maps.height, maps.map)
    val minimap: Minimap = new Minimap(20)

    //playing loop
    while (true) {
      position.handleInput(InputListener.lastKey)
      InputListener.lastKey = ' '

      fg.frontBuffer.synchronized( {
        fg.clear()
        minimap.draw(fg, maps, position)
      })

      fg.syncGameLogic(60)
    }
  }

  /*
  * game's Starting menu.
  * */
  def startMenu(fg: FunGraphics): Unit = {
    val BUTTON_WIDTH: Int = SCREEN_WIDTH/10
    val BUTTON_HEIGHT: Int = SCREEN_HEIGTH/10

    InputListener.resetMouse()

    var startButton: Boolean = false
    var quitButton: Boolean = false

    fg.drawRect((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2), (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT/2), BUTTON_WIDTH, BUTTON_HEIGHT)
    fg.drawRect((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2),(SCREEN_HEIGTH/2) - (BUTTON_HEIGHT*2),BUTTON_WIDTH, BUTTON_HEIGHT)

    fg.drawString((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2) + 20, (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT*2) + BUTTON_HEIGHT/2, "Start")
    fg.drawString((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2) + 20, (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT/2) + BUTTON_HEIGHT/2, "Quit")

    while(!startButton && !quitButton){
      var posx: Int = InputListener.mouseCoord(0)
      var posy: Int = InputListener.mouseCoord(1)

      if((posx >= (SCREEN_WIDTH/2)-(BUTTON_WIDTH/2)) && posx <= (SCREEN_WIDTH/2)-(BUTTON_WIDTH/2)+BUTTON_WIDTH){
        if ((posy >= (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT*2)) && posy <= ((SCREEN_HEIGTH/2) - (BUTTON_HEIGHT*2) + BUTTON_HEIGHT) ){
          println("mouse in start")
          startButton = true
        }
      }

      if((posx >= (SCREEN_WIDTH/2)-(BUTTON_WIDTH/2)) && posx <= (SCREEN_WIDTH/2)-(BUTTON_WIDTH/2)+BUTTON_WIDTH){
        if ((posy >= (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT/2)) && posy <= ((SCREEN_HEIGTH/2) - (BUTTON_HEIGHT/2) + BUTTON_HEIGHT) ){
          System.exit(0)
        }
      }
      fg.syncGameLogic(60)
    }



  }

  play()


}
