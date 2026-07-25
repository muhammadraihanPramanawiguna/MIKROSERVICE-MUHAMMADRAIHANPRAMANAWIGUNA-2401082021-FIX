package raihan.mahasiswa.mahasiswa;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class rabbitMQConfiq {

    @Bean
    public Queue mahasiswaQueue() {
        return new Queue("mahasiswaQueue", false);
    }
}