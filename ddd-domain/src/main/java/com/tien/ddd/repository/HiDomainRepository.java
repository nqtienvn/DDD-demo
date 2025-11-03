package com.tien.ddd.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface HiDomainRepository {
    String sayHi(String who);
}
