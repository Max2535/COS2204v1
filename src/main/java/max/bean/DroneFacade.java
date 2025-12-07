/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.bean;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import max.cos2204v1.Drone;

/**
 *
 * @author Max
 */
@Stateless
public class DroneFacade extends AbstractFacade<Drone> {

    @PersistenceContext(unitName = "Max_COS2204v1_war_DevPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DroneFacade() {
        super(Drone.class);
    }
    
}
