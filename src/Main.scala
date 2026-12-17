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


    //playing loop
    while (true) {
      startMenu(fg)
      //refresh the screen at 60 FPS
      fg.syncGameLogic(60)
    }
  }

  /*
  * game's Starting menu.
  * */
  def startMenu(fg: FunGraphics): Unit = {
    val BUTTON_WIDTH: Int = SCREEN_WIDTH/10
    val BUTTON_HEIGHT: Int = SCREEN_HEIGTH/10
    var mousePosition: Array[Int] = InputListener.listenMouse(fg)
    var startButton: Boolean = false
    var quitButton: Boolean = false

    fg.drawRect((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2), (SCREEN_HEIGTH/2) - (BUTTON_HEIGHT/2), BUTTON_WIDTH, BUTTON_HEIGHT)
    fg.drawRect((SCREEN_WIDTH/2)-(BUTTON_WIDTH/2),(SCREEN_HEIGTH/2) - (BUTTON_HEIGHT*2),BUTTON_WIDTH, BUTTON_HEIGHT)

    while(!startButton && !quitButton){
      var posx: Int = mousePosition(0)
      var posy: Int = mousePosition(1)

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
