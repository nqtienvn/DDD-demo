package com.tien.ddd.service.impl;

import com.tien.ddd.repository.HiDomainRepository;
import com.tien.ddd.service.HiDomainService;
import org.springframework.stereotype.Service;

@Service
public class HiDomainServiceImplements implements HiDomainService {
    private final HiDomainRepository hiDomainRepository;
    public HiDomainServiceImplements(HiDomainRepository hiDomainRepository) {
        this.hiDomainRepository = hiDomainRepository;
    }
    @Override
    public String sayHi(String who) {
        return hiDomainRepository.sayHi(who);
    }
}
