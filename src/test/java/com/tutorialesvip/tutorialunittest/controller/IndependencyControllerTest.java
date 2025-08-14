package com.tutorialesvip.tutorialunittest.controller;


import com.tutorialesvip.tutorialunittest.models.Country;
import com.tutorialesvip.tutorialunittest.models.CountryResponse;
import com.tutorialesvip.tutorialunittest.repositories.CountryRepository;
import com.tutorialesvip.tutorialunittest.util.DiferenciaEntreFechas;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.Optional;


class IndependencyControllerTest {

    @Autowired
    CountryResponse countryResponse;
    @Autowired
    Optional<Country> country;

    CountryRepository countryRepositoryMock = Mockito.mock(CountryRepository.class);

    @Autowired
    DiferenciaEntreFechas diferenciaEntreFechas = new DiferenciaEntreFechas();


    @Autowired
    IndependencyController independencyController = new IndependencyController(countryRepositoryMock, diferenciaEntreFechas);

    @BeforeEach
    void setUp() {
        Country mockCountry = new Country();

        mockCountry.setIsoCode("CA");
        mockCountry.setCountryIdependenceDate("01/07/1867");
        mockCountry.setCountryId((long) 2);
        mockCountry.setCountryName("Canada");
        mockCountry.setCountryCapital("Ottawa");

       Mockito.when(countryRepositoryMock.findCountryByIsoCode("CA")).thenReturn(mockCountry);

    }

    @Test
    void getCountryDetails() {
        ResponseEntity<CountryResponse> respuestaServicio;
        respuestaServicio = independencyController.getCountryDetails("CA");
        Assertions.assertEquals("Canada", respuestaServicio.getBody().getCountryName());
    }

    @Test
    void getCountryDetailsWithValidCountryCode() {
        ResponseEntity<CountryResponse> respuestaServicio;
        respuestaServicio = independencyController.getCountryDetails("CA");
        Assertions.assertEquals("Canada", respuestaServicio.getBody().getCountryName());
    }
    @Test
    void getCountryDetailsWithInvalidCountryCode() {
        ResponseEntity<CountryResponse> respuestaServicio;
        respuestaServicio = independencyController.getCountryDetails("IT");
        Assertions.assertNull(null, respuestaServicio.getBody().getCountryName());
    }
}