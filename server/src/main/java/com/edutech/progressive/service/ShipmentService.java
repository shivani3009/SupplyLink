package com.edutech.progressive.service;

import java.util.List;

import com.edutech.progressive.entity.Shipment;

public interface ShipmentService {
    List<Shipment> getAllShipments();

    Shipment getShipmentById(int shipmentId);

    int addShipment(Shipment shipment);

    void updateShipment(Shipment shipment);

    void deleteShipment(int shipmentId);

}