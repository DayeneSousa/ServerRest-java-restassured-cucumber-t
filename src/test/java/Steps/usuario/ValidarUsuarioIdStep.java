package Steps.usuario;

import config.TestConfig;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class ValidarUsuarioIdStep {

    private Response response;
    private String emailUsuario;
    private static final String url_base = TestConfig.getBaseUrl();

    @Given("que o usuario deseja validar a lista de usuarios pelo _id e nome")
    public void queOUsuarioDesejaValidarAListaDeUsuariosPelo_id() {
    }

    @When("ele envia uma requisicao GET para o endpoint {string} com id {string} e nome {string}")
    public void eleEnviaUmaRequisicaoGETParaOEndpointComIdENome(String endpoint, String id, String nome) {
        response = given()
                .queryParam("_id", id)
                .queryParam("nome", nome)
                .when()
                .get(url_base + endpoint)
                .then()
                .extract().response();

        // Salva o email do primeiro usuario retornado para usar nos proximos passos
        emailUsuario = response.jsonPath().getString("usuarios[0].email");

        System.out.println("Resposta da API: " + response.getBody().asPrettyString());
        System.out.println("Email capturado: " + emailUsuario);
    }

    @Then("ele deve receber uma resposta com status code {int} com a lista de usuarios")
    public void eleDeveReceberUmaRespostaComStatusCodeComAListaDeUsuarios(int statusCode) {
        assertThat(response.getStatusCode(), equalTo(statusCode));
        assertThat(emailUsuario, not(emptyOrNullString()));
        System.out.println("Status code recebido: " + response.getStatusCode());
    }

}