package org.amanda.ee_demo_3;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public interface DuckService {
    Mono<Duck> getDuck();
}
