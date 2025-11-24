package dao;

import entity.Vehicule;

import java.util.List;

public interface VehiculRepository {
    public void save(List<Vehicule>vehicules);
    public List<Vehicule> load();
}
