package com.tinbrains.backend.repositories;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.utils.ICRUD;

public abstract class EntityRepository<E extends _Entity> implements ICRUD<E> {

}
