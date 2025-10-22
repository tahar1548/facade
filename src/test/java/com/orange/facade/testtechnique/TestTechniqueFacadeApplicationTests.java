package com.orange.facade.testtechnique;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
class TestTechniqueFacadeApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createCustomerPost_ShouldReturn201() throws Exception {
        mockMvc.perform(
                        post("/createCustomer")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "idCustomer": 1234,
                                          "firstname": "Jean",
                                          "lastname": "Dupont",
                                          "address": "42 avenue Aristide Briand 92220 Bagneux",
                                          "birthDate": "1990-05-15",
                                          "birthCity": "Bagneux",
                                          "birthDepartment": 92,
                                          "emailAddress": "jean.dupont@example.com",
                                          "phoneNumber": "061    xwxcw2345678",
                                          "contractType": "OPEN",
                                          "offers": [
                                            {
                                              "offerId": 1,
                                              "offerName": "Offre Fibre + Mobile",
                                              "options": [
                                                {
                                                  "optionId": 10,
                                                  "optionName": "Internet",
                                                  "@type": "InternetOption",
                                                  "@baseType": "Options",
                                                  "discounts": [
                                                    {
                                                      "discountId": 100,
                                                      "discountName": "Promo 1"
                                                    },
                                                    {
                                                      "discountId": 101,
                                                      "discountName": "Promo 2"
                                                    }
                                                  ]
                                                },
                                                {
                                                  "optionId": 20,
                                                  "optionName": "Mobile",
                                                  "@type": "MobileOption",
                                                  "@baseType": "Options",
                                                  "discounts": [
                                                    {
                                                      "discountId": 200,
                                                      "discountName": "Promo Mobile"
                                                    }
                                                  ]
                                                }
                                              ]
                                            }
                                          ]
                                        }
                                        """))

                .andExpect(status().isCreated());
    }

}
