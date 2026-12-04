package com.tinbrains.backend.services;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.repositories.EntityRepository;
import com.tinbrains.backend.utils.ICRUD;

public abstract class EntityService<R extends EntityRepository<E>, E extends _Entity>implements ICRUD<E> {

}
