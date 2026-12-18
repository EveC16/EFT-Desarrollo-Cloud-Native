package duoc.cl.consumerservice.service;

import java.io.IOException;

import org.springframework.amqp.core.Message;

import com.rabbitmq.client.Channel;

public interface ConsumerMgService {

        void recibirMensajeConAckManual(Message mensaje, Channel canal) throws IOException;

        String obtenerUltimoMensaje();

}
