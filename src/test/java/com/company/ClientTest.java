package com.company;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {
    private Client client;
    @BeforeEach
    void setUp(){
        client = new Client(1L,"Sirbu","Maria","s.maria@gmail.com","+37324357681",22,false,GenderClient.FEMALE);
    }

    @Test
    void createNullClient(){
        Client clientTest = new Client();
        assertAll(
                ()-> assertNull(clientTest.isVip()),
                ()->assertNull(clientTest.getFirstName()),
                ()->assertNull(clientTest.getEmail())
        );
    }

    @Test
    void createClient(){
       assertAll(
                ()->assertEquals(1L,client.getId()),
                ()->assertEquals("Sirbu",client.getFirstName()),
                ()->assertEquals("Maria",client.getLastName()),
                ()->assertEquals("s.maria@gmail.com",client.getEmail()),
                ()->assertEquals("+37324357681",client.getPhoneNumber()),
                ()->assertEquals(22, client.getAge()),
                ()->assertEquals(false, client.isVip()),
                ()->assertEquals(GenderClient.FEMALE, client.getGender())
        );
    }

    @Test
    void changeVipClient(){
        client.changeVip();
        assertTrue(client.isVip());
    }

    @Test
    void changePhoneNumberClient(){
        client.changePhoneNumber("+37300001111");
        assertEquals("+37300001111",client.getPhoneNumber());
    }
    @Test
    void changePhoneNumberClientInvalid(){
        assertAll(
                ()-> assertEquals("+37324357681",client.getPhoneNumber()),
                ()->assertThrows(IllegalArgumentException.class, () -> client.changePhoneNumber(""))
        );
    }
    @Test
    void changePhoneNumberClientInvalidPhoneNumber(){
        assertAll(
                ()-> assertEquals("+37324357681",client.getPhoneNumber()),
                ()->assertThrows(IllegalArgumentException.class, () -> client.changePhoneNumber("+37300001111000"))
        );
    }

    @Test
    void changeEmailClient(){
        client.changeEmail("si_ma@gmail.com");
        assertEquals("si_ma@gmail.com",client.getEmail());
    }
    @Test
    void changeEmailClientInvalid(){
        assertThrows(IllegalArgumentException.class, () -> client.changeEmail(""));
    }
    @Test
    void changeEmailClientInvalidEmail(){
        assertThrows(IllegalArgumentException.class, () -> client.changeEmail("jfbsksdnkgmail.com"));
    }


}