package com.backend.MCP.Server.Demo.service;

import com.backend.MCP.Server.Demo.entity.Purchase;
import com.backend.MCP.Server.Demo.repository.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;

    public Purchase save(Purchase purchase){
        return purchaseRepository.save(purchase);
    }

    public List<Purchase> findAll(){
        return purchaseRepository.findAll();
    }

}
