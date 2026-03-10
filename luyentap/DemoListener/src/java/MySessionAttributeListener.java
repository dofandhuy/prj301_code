import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;

@WebListener
public class MySessionAttributeListener implements HttpSessionAttributeListener {

    @Override
    public void attributeAdded(HttpSessionBindingEvent e) {
        System.out.println("Session attribute added: "+ e.getName()+"="+e.getValue());
        
    }
     @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {

        Object newVal = event.getSession().getAttribute(event.getName()); 
        System.out.println("session attribute replaced " + event.getName() + " from " + event.getValue() + " to " + newVal);
    }
    @Override
    public void attributeRemoved(HttpSessionBindingEvent e) {
        String name = e.getName();
        System.out.println("session attribute removed: " + name + ", value: " + e.getValue());
    }
      
   
}