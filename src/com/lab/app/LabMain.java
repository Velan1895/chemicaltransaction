package com.lab.app;

import com.lab.bean.Chemical;
import com.lab.service.LabInventoryService;
import com.lab.util.ValidationException;

import java.math.BigDecimal;
import java.sql.Date;

public class LabMain {

    public static void main(String[] args) {

        LabInventoryService service = new LabInventoryService();

        try {
            Chemical ch = new Chemical();
            ch.setChemicalID("CH5001");
            ch.setChemicalName("Potassium Iodide");
            ch.setCategory("SALT");
            ch.setUnitOfMeasure("GRAM");
            ch.setReorderLevel(new BigDecimal("100"));
            ch.setHazardLevel("LOW");
            ch.setShelfLocation("R4-S1");
            ch.setStatus("ACTIVE");

            boolean ok = service.registerNewChemicalWithOpeningStock(
                    ch,
                    new BigDecimal("300"),
                    new Date(System.currentTimeMillis())
            );

            System.out.println(ok ? "Chemical Registered" : "Failed");

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e);
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }
}
