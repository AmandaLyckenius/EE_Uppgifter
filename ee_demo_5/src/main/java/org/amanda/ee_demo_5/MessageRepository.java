package org.amanda.ee_demo_5;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface MessageRepository extends R2dbcRepository<Message, Long> {
}
