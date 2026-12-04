package br.com.serverest.steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ApiSteps {
    private String baseUrl;
    private Response response;

    @Dado("a API ServeRest disponível")
    public void apiDisponivel() {
        baseUrl = System.getProperty("api.baseUrl", "https://serverest.dev");
    }

    @Quando("consulto os usuários")
    public void consultarUsuarios() {
        response = given().baseUri(baseUrl).when().get("/usuarios");
    }

    @Entao("a resposta contém uma lista de usuários válida")
    public void validarUsuarios() {
        response.then().statusCode(200).contentType("application/json");
        Object quantidade = response.jsonPath().get("quantidade");
        Object usuarios = response.jsonPath().get("usuarios");
        assertThat(quantidade, instanceOf(Integer.class));
        assertThat(usuarios, instanceOf(List.class));
        List<?> lista = (List<?>) usuarios;
        assertThat((Integer) quantidade, equalTo(lista.size()));
        for (Object item : lista) {
            assertThat(item, instanceOf(Map.class));
            Map<?, ?> usuario = (Map<?, ?>) item;
            for (String campo : List.of("_id", "nome", "email", "password", "administrador")) {
                assertThat(campo, usuario.get(campo), instanceOf(String.class));
            }
            assertThat(usuario.get("administrador"), anyOf(is("true"), is("false")));
        }
    }
}
