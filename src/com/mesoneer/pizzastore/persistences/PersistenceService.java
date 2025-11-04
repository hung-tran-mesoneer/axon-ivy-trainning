package com.mesoneer.pizzastore.persistences;

import javax.persistence.EntityManager;

import com.mesoneer.pizzastore.shared.AppUtils;

import ch.ivyteam.ivy.environment.Ivy;

public class PersistenceService {

    public EntityManager getEntityManager() {
        return Ivy.persistence().get(AppUtils.PERSISTENCE_UNIT).createEntityManager();
    }
    
}

