package edu.uoc.epcsd.productcatalog;

import edu.uoc.epcsd.productcatalog.infrastructure.kafka.KafkaConstants;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {"spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}"})
@EmbeddedKafka(topics = {KafkaConstants.PRODUCT_TOPIC + KafkaConstants.SEPARATOR + KafkaConstants.UNIT_AVAILABLE}, partitions = KafkaConstants.PARTITIONS)
class ProductCatalogApplicationIT {

    @Test
    void contextLoads() {
        assertTrue(true, "context loads successful");
    }

}
