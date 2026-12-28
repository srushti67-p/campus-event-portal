package com.campus.eventportal;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import com.campus.eventportal.exception.DuplicateRegistrationException;
import com.campus.eventportal.model.*;
import com.campus.eventportal.repository.*;
import com.campus.eventportal.service.RegistrationService;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class RegistrationServiceTest {
    @Test void rejectsDuplicate() {
        var regs = mock(RegistrationRepository.class);
        var events = mock(EventRepository.class);
        var users = mock(UserRepository.class);
        var user = mock(User.class);
        when(user.getId()).thenReturn(1L);
        when(users.findByEmail("a@b.com")).thenReturn(Optional.of(user));
        when(events.lockById(2L)).thenReturn(Optional.of(new Event()));
        when(regs.existsByUserIdAndEventId(1L, 2L)).thenReturn(true);

        var service = new RegistrationService(regs, events, users);
        assertThrows(DuplicateRegistrationException.class, () -> service.register("a@b.com", 2L));
        verify(regs, never()).save(any());
    }
}
