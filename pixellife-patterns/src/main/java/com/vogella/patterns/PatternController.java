package com.vogella.patterns;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/patterns")
public class PatternController {

    private final PatternService service;

    public PatternController(PatternService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pattern> all() {
        return service.all();
    }

    @GetMapping("/{name}")
    public Pattern find(@PathVariable String name) {
        return service.find(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown pattern " + name));
    }

    @GetMapping("/{name}/rotated")
    public Pattern rotated(@PathVariable String name) {
        return find(name).rotated();
    }

    @PostMapping
    public ResponseEntity<Pattern> add(@RequestBody Pattern pattern) {
        Pattern added = service.add(pattern);
        return ResponseEntity.created(UriComponentsBuilder.fromPath("/api/patterns/{name}")
                .buildAndExpand(added.name()).encode().toUri()).body(added);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ProblemDetail invalid(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    ProblemDetail duplicate(IllegalStateException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
