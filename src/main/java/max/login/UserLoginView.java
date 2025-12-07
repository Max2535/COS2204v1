/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.login;

/**
 *
 * @author Max
 */
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import max.bean.Member1Facade;

import org.primefaces.context.RequestContext;

@ManagedBean
public class UserLoginView {

    @EJB
    private Member1Facade member1Facade=new Member1Facade();

    private String username;

    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String login() {
        FacesMessage message = null;
        if (member1Facade.loginControl(username, password)) {
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("login", "pass");
            return "welcomePrimefaces.xhtml?faces-redirect=true";
        } else {
            RequestContext.getCurrentInstance().update("growl");
            FacesContext context = FacesContext.getCurrentInstance();
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Username and Password"));
            return null;
        }
    }
}
