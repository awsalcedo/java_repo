package ec.gob.sri.movil.core.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;

import org.junit.Test;

import ec.gov.sri.ruc.modelo.dto.HistoricoContribuyenteDTO;

public class ImprimirSerialVersionUID {
	
    @Test
    public void imprimirSerialVersionUID() throws IOException, ClassNotFoundException {
        try (final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            try (final ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
                objectOutputStream.writeObject(new HistoricoContribuyenteDTO());
                try (final ObjectInputStream objectInputStreams = new PrintUIDs(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()))) {
                    objectInputStreams.readObject();
                }
            }
        }
    }

    class PrintUIDs extends ObjectInputStream {

        public PrintUIDs(final InputStream inputStream) throws IOException {
            super(inputStream);
        }

        @Override
        protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
        	return super.readClassDescriptor();
        }
    }
}

