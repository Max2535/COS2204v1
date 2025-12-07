

import java.io.Serializable;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Max
 */
@Named("Cherck")
@ViewScoped
public class Cherck implements Serializable{
    private FacesContext context = FacesContext.getCurrentInstance();
    public void CherckLogin()
    {
        try{
            String login=(String) context.getExternalContext().getSessionMap().get("login");
            if(login==null){
                context.getExternalContext().redirect("login.xhtml");
            }
        }catch(Exception e)
        {
        }
    }
    
}
