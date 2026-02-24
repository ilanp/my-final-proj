package ilanp.my_final_proj.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import ilanp.my_final_proj.datamodels.User;
import ilanp.my_final_proj.services.UserService;

/**
 * @author ILAN PERETZ | 24.02.2026
 */
@Route("/")
public class UserView extends VerticalLayout
{
   private UserService userService;
   private Button btnInsert;
   private TextField txfUN;
   private TextField txfPW;

   public UserView(UserService userService)
   {
      this.userService = userService;

      add(new H1("UserView"));
      HorizontalLayout layout = new HorizontalLayout(Alignment.BASELINE);
      layout.add(txfUN = new TextField("Username"));
      layout.add(txfPW = new TextField("Password"));
      layout.add(btnInsert = new Button("Insert User to DB"));
      btnInsert.addClickListener(clickEvent -> inserUserToDB());
      add(layout);
   }  
   
   private void inserUserToDB()
   {
      String un = txfUN.getValue();
      String pw = txfPW.getValue();

      // validation check
      if(un==null || pw==null || un.length()<6)
         return;

      try
      {
         userService.insertUser(new User(un, pw));
         Notification.show("User inserted OK!", 3000, Position.MIDDLE);
      }
      catch(Exception exp)
      {
         exp.printStackTrace();
         // update user by notification for this error
         Notification.show("User NOT inserted! " + exp.getMessage(), 5000, Position.MIDDLE);
      }
   }
}
