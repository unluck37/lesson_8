package lesson8;

import org.junit.jupiter.api.Test;
import io.restassured.config.EncoderConfig;
import io.restassured.config.RestAssuredConfig;

import java.util.Collections;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostmanEchoTest {

    // 1. GET Request
    @Test
    public void testGetRequest() {

        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("https://postman-echo.com/get")
                .then()
                .log().body()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("args", aMapWithSize(2))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("url", equalTo(
                        "https://postman-echo.com/get?foo1=bar1&foo2=bar2"
                ))
                .body("$", aMapWithSize(3));
    }

    // 2. POST Raw Text
    @Test
    public void testPostRawText() {

        given()
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Collections.emptyMap()))
                .body("data", equalTo(
                        "This is expected to be sent back as part of response body."
                ))
                .body("files", equalTo(Collections.emptyMap()))
                .body("form", equalTo(Collections.emptyMap()))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("headers.content-type", startsWith("text/plain"))
                .body("headers.content-length", equalTo("58"))
                .body("json", nullValue())
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("$", aMapWithSize(7))
                .body("$", hasKey("json"));
    }

    // 3. POST Form Data
    @Test
    public void testPostFormData() {

        given()
                .config(RestAssuredConfig.config()
                        .encoderConfig(EncoderConfig.encoderConfig()
                                .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .contentType("application/x-www-form-urlencoded")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Collections.emptyMap()))
                .body("data", equalTo(""))
                .body("files", equalTo(Collections.emptyMap()))
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("form", aMapWithSize(2))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("headers.content-type", equalTo(
                        "application/x-www-form-urlencoded"
                ))
                .body("headers.content-length", equalTo("19"))
                .body("json.foo1", equalTo("bar1"))
                .body("json.foo2", equalTo("bar2"))
                .body("json", aMapWithSize(2))
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("$", aMapWithSize(7))
                .body("$", hasKey("json"));
    }

    // 4. PUT Request
    @Test
    public void testPutRequest() {

        given()
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .put("https://postman-echo.com/put")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Collections.emptyMap()))
                .body("data", equalTo(
                        "This is expected to be sent back as part of response body."
                ))
                .body("files", equalTo(Collections.emptyMap()))
                .body("form", equalTo(Collections.emptyMap()))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("headers.content-type", startsWith("text/plain"))
                .body("headers.content-length", equalTo("58"))
                .body("json", nullValue())
                .body("url", equalTo("https://postman-echo.com/put"))
                .body("$", aMapWithSize(7))
                .body("$", hasKey("json"));
    }

    // 5. PATCH Request
    @Test
    public void testPatchRequest() {

        given()
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .patch("https://postman-echo.com/patch")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Collections.emptyMap()))
                .body("data", equalTo(
                        "This is expected to be sent back as part of response body."
                ))
                .body("files", equalTo(Collections.emptyMap()))
                .body("form", equalTo(Collections.emptyMap()))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("headers.content-type", startsWith("text/plain"))
                .body("headers.content-length", equalTo("58"))
                .body("json", nullValue())
                .body("url", equalTo("https://postman-echo.com/patch"))
                .body("$", aMapWithSize(7))
                .body("$", hasKey("json"));
    }

    // 6. DELETE Request
    @Test
    public void testDeleteRequest() {

        given()
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .delete("https://postman-echo.com/delete")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Collections.emptyMap()))
                .body("data", equalTo(
                        "This is expected to be sent back as part of response body."
                ))
                .body("files", equalTo(Collections.emptyMap()))
                .body("form", equalTo(Collections.emptyMap()))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", startsWith("Apache-HttpClient/"))
                .body("headers.content-type", startsWith("text/plain"))
                .body("headers.content-length", equalTo("58"))
                .body("json", nullValue())
                .body("url", equalTo("https://postman-echo.com/delete"))
                .body("$", aMapWithSize(7))
                .body("$", hasKey("json"));
    }
}