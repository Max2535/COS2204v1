/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.bean;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import max.cos2204v1.Member1;

/**
 *
 * @author Max
 */
@Stateless
public class Member1Facade extends AbstractFacade<Member1> {

    @PersistenceContext(unitName = "Max_COS2204v1_war_DevPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public Member1Facade() {
        super(Member1.class);
    }

    public boolean loginControl(String username, String password) {
        try {
            Member1 m = em.createNamedQuery("Member1.control", Member1.class).setParameter("memberUsername", username).setParameter("memberPassword", password).getSingleResult();
            if (m != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;

        }
    }

}
