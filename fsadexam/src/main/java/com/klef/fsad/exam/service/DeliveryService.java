package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.repository.DeliveryRepository;
import com.klef.fsad.exam.model.Delivery;

@Service
public class DeliveryService
{
    @Autowired
    private DeliveryRepository repository;

    public Delivery addDelivery(Delivery delivery)
    {
        return repository.save(delivery);
    }

    public String deleteDelivery(int id)
    {
        repository.deleteById(id);
        return "Deleted Successfully";
    }
}