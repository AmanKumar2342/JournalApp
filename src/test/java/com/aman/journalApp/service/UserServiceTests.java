package com.aman.journalApp.service;

import com.aman.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByUserName(){

//        assertNotNull(userRepository.findByUserName("ram"));
//        assertEquals(3,2+1);
    }

    @ParameterizedTest
    @CsvSource({
            "1,1,3"
    })
    public void testAdd(int a){
        assertEquals(a,a-10+10);
    }

}
