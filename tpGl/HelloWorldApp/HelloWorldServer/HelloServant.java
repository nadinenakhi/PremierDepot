package HelloWorldApp.HelloWorldServer;

import org.omg.CORBA.ORB;
import HelloWorldApp.HelloWorldPOA;  // <-- nom exact de la classe générée par idlj

public class HelloServant extends HelloWorldPOA {  // <-- étendre HelloPOA, pas Hello
    private String message = "Bonjour tous Le monde !!";
    private ORB orb;

    public void setOrb(ORB orb) {
        this.orb = orb;
    }

    @Override
    public String HelloMessage() {
        return message;
    }

    @Override
    public void HelloMessage(String newHelloMessage) {
        message = newHelloMessage;
    }
}
