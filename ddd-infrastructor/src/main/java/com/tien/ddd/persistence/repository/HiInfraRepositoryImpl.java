package com.tien.ddd.persistence.repository;

import com.tien.ddd.repository.HiDomainRepository;
import org.springframework.stereotype.Repository;

@Repository
public class HiInfraRepositoryImpl implements HiDomainRepository {
    @Override
    public String sayHi(String who) {
        return "Say " + who + " in Infra";
    }
}
