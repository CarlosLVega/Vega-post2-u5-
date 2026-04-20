package com.universidad.patrones.controller;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.universidad.patrones.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class LibroControllerV2Tests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LibroRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void crearLibroConDatosValidosRetornaCreated() throws Exception {
        mockMvc.perform(post("/api/v2/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Refactoring",
                                  "autor": "Martin Fowler",
                                  "isbn": "978-0201485677",
                                  "anioPublicacion": 1999,
                                  "categoria": "Software"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titulo").value("Refactoring"))
                .andExpect(jsonPath("$.isbn").value("978-0201485677"));
    }

    @Test
    void crearLibroConIsbnDuplicadoRetornaBadRequest() throws Exception {
        String body = """
                {
                  "titulo": "Refactoring",
                  "autor": "Martin Fowler",
                  "isbn": "978-0201485677",
                  "anioPublicacion": 1999
                }
                """;

        mockMvc.perform(post("/api/v2/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/v2/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Otro libro",
                                  "autor": "Autor",
                                  "isbn": "978-0201485677",
                                  "anioPublicacion": 2020
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error", containsString("Ya existe un libro con el ISBN")));
    }

    @Test
    void buscarLibroInexistenteRetornaNotFoundConMensaje() throws Exception {
        mockMvc.perform(get("/api/v2/libros/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Libro no encontrado: 999"));
    }

    @Test
    void crearLibroConTituloVacioRetornaErroresDeValidacion() throws Exception {
        mockMvc.perform(post("/api/v2/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "",
                                  "autor": "X",
                                  "isbn": "123",
                                  "anioPublicacion": 2020
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores[0]", containsString("titulo")));
    }
}

