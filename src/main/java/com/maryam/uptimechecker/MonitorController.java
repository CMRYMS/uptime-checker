package com.maryam.uptimechecker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/monitors")
public class MonitorController {

    private final List<Monitor> monitors = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Monitor create(@Valid @RequestBody NewMonitor request) {
        Monitor monitor = new Monitor(nextId.getAndIncrement(), request.url());
        monitors.add(monitor);
        return monitor;
    }

    @GetMapping
    public List<Monitor> list() {
        return monitors;
    }

    public record NewMonitor(
        @NotBlank
        @Pattern(regexp = "https?://.+", message = "must start with http:// or https://")
        String url) {
}
}