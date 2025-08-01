package com.ticket.backend;

import org.springframework.web.bind.annotation.*;
import java.util.*;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class TicketToolController {

    private static final Map<String, List<String>> appFields = Map.of(
        "pao", List.of("Offering Name", "SoldTo", "Account Executive"),
        "nikeApp", List.of("Product ID", "Customer ID", "Environment", "Issue Summary"),
        "sapBilling", List.of("Invoice Number", "Customer Name", "Billing Date")
    );

    @PostMapping("/mandatory-fields")
    public Map<String, Object> getMandatoryFields(@RequestBody Map<String, String> request) {
        String app = request.get("application");
        String desc = request.get("description");

        if (!appFields.containsKey(app)) {
            return Map.of("error", "Unknown application");
        }

        return Map.of("fields", appFields.get(app));
    }
}