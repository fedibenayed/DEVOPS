package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private IClientRepository clientRepository;

    @InjectMocks
    private IClientService clientService;

    @Test
    void testFindAll() {
        when(clientRepository.findAll()).thenReturn(List.of(new Client(), new Client()));
        assertEquals(2, clientService.findAll().size());
    }

    @Test
    void testSave() {
        Client c = new Client();
        when(clientRepository.save(c)).thenReturn(c);
        assertSame(c, clientService.update(c));
    }

    @Test
    void testDelete() {
        clientService.deleteById(1L);
        verify(clientRepository).deleteById(1L);
    }
}