package tn.esprit._4se2.katarfehmi.pcafefehmikatar.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import io.swagger.v3.oas.models.ExternalDocumentation;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;


@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("☕ PCafé API")
                        .description("""
                                API du projet **PCafé**, permettant la gestion complète :
                                - des Adresses
                                - des Articles (boissons, snack, dessert)
                                - des Abonnements
                                - des Promotions
                                - des commandes
                                - des clients 
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Fehmi Katar")
                                .email("Fehmi.katar@esprit.tn")
                                .url("https://github.com/fehmikatar"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))

                .servers(List.of(
                        new Server()
                                .url("http://localhost:8085")
                                .description("Serveur local de développement")
                ))


                .tags(List.of(
                        new Tag().name("Adresse").description("Opérations liées aux adresses du café"),
                        new Tag().name("Article").description("Opérations liées aux articles du café"),
                        new Tag().name("Carte Fidelite").description("Opérations liées aux cartes de fidélité du café"),
                        new Tag().name("Clients").description("Gestion du profil client et fidélité"),
                        new Tag().name("Commandes").description("Gestion des commandes "),
                        new Tag().name("Détail Commandes").description("Gestion des détails du commandes "),
                        new Tag().name("Promotion").description("Gestion des promotions ")




                ))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentation complète du projet PCafé")
                        .url("https://github.com/fehmi/PCafe-Docs"));
    }
    @Bean
    public GroupedOpenApi adresseApi() {
        return GroupedOpenApi.builder()
                .group("Adresse API")
                .pathsToMatch("/Adresse/**")
                .build();
    }

    @Bean
    public GroupedOpenApi articleApi() {
        return GroupedOpenApi.builder()
                .group("Article API")
                .pathsToMatch("/Article/**")
                .build();
    }

    @Bean
    public GroupedOpenApi carteFideliteApi() {
        return GroupedOpenApi.builder()
                .group("Carte Fidelite API")
                .pathsToMatch("/CarteFidelite/**")
                .build();
    }

    @Bean
    public GroupedOpenApi clientApi() {
        return GroupedOpenApi.builder()
                .group("Clients API")
                .pathsToMatch("/Client/**")
                .build();
    }

    @Bean
    public GroupedOpenApi commandeApi() {
        return GroupedOpenApi.builder()
                .group("Commandes API")
                .pathsToMatch("/Commande/**")
                .build();
    }

    @Bean
    public GroupedOpenApi detailCommandeApi() {
        return GroupedOpenApi.builder()
                .group("Détail Commandes API")
                .pathsToMatch("/Detail_Commande/**")
                .build();
    }

    @Bean
    public GroupedOpenApi promotionApi() {
        return GroupedOpenApi.builder()
                .group("Promotion API")
                .pathsToMatch("/Promotion/**")
                .build();
    }
}



