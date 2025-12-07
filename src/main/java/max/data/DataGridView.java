/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.data;

/**
 *
 * @author Max
 */
import java.io.Serializable;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.inject.Named;
import max.cos2204v1.Drone;

@Named("DataGridView")
@ManagedBean
@ViewScoped
public class DataGridView implements Serializable {

    private List<Drone> Drones;

    public List<Drone> getDrones() {
        return Drones;
    }

    public String show(List<Drone> Drones) {
        for (int i = 0; i < Drones.size(); i++) {
            return Drones.get(i).getDroneName();
        }
        return null;
    }
}
