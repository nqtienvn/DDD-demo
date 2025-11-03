package com.tien.ddd.service.event.impl;

import com.tien.ddd.service.HiDomainService;
import com.tien.ddd.service.event.EventAppService;
import org.springframework.stereotype.Service;

@Service
public class EventAppServiceImplements implements EventAppService {
    private final HiDomainService hiDomainService;

    public EventAppServiceImplements(HiDomainService hiDomainService) {
        this.hiDomainService = hiDomainService;
    }

    @Override
    public String sayHi(String who) {
        return hiDomainService.sayHi(who);
    }
}
