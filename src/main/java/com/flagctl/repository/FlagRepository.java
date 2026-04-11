package com.flagctl.repository;

import com.flagctl.model.Flag;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

public class FlagRepository implements PanacheRepository<Flag> {
}
