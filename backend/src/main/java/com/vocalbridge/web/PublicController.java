
package com.vocalbridge.web;

import org.springframework.web.bind.annotation.*;
import com.vocalbridge.domain.*;
import com.vocalbridge.repo.*;

import java.util.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    private final TenantRepository t;

    public PublicController(TenantRepository t) {
        this.t = t;
    }

    @PostMapping("/tenant")
    public Tenant create(@RequestParam String name) {
        Tenant x = new Tenant();
        x.setName(name);
        x.setApiKey(UUID.randomUUID().toString());
        return t.save(x);
    }
}
