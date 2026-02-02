package fr.eni.projetyav.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    ////configuration de l'utilisation de la base de donnée pour se connecter
    ////       JE METS EN PAUSE POUR TESTER VAN
    ////Rien à changer
    @Bean
    UserDetailsManager userDetailsManager(DataSource dataSource) {


        JdbcUserDetailsManager jdbc = new JdbcUserDetailsManager(dataSource);

        //détermine quelle information utiliser pour la connexion
        //requête à utiliser pour l'utilisateur
        jdbc.setUsersByUsernameQuery("select pseudo, password, actif from utilisateur where pseudo = ?");

        //requête utiliser pour le role
        jdbc.setAuthoritiesByUsernameQuery("select pseudo, role from roles where pseudo = ?");

        return jdbc;
    }

    //mise en place de la gestion des droits en fonction des pages affichées
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //c'est ici que l'on va autoriser les chemins en fonction des utilisateurs

        http.
                //gestion des autorisations
                        authorizeHttpRequests(auth -> {
                    //autoriser l'accès à la liste des glaces aux employés
                    //accès au chemin /icecream en Get pour les employés
                    auth
                            /* les changements sont ici le reste ne changent pas, car il n'y a pas de raison
                             *********************************************    */
                            //utilisateurs (ajouter l'élimination permanente des utilisateurs pour l'admin
                    .requestMatchers(HttpMethod.GET, "/utilisateur/profil").hasRole("EMPLOYE")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/modificationProfil").hasRole("EMPLOYE")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/delete").hasRole("EMPLOYE")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers/profil").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers/delete").hasRole("ADMIN")


                            //Catégorie
                            // JE RETIRE LE TEMPS DE TESTER
                            .requestMatchers(HttpMethod.GET,"/categorie").hasRole("EMPLOYE")
                            /*accès au chemin /icecream/add en Get pour les admins */
                            .requestMatchers(HttpMethod.GET, "/astronauts/add").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET, "/missions").hasRole("EMPLOYE")
                            /*accès au chemin /icecream/add en Get pour les admins */
                            .requestMatchers(HttpMethod.GET, "/missions/add").hasRole("ADMIN")
                            .requestMatchers("/utilisateur/profil").hasRole("EMPLOYE")

                            /* *********************************************
                             jusqu'à là */

                            //donne à tous la permission sur la page d'accueil
                            .requestMatchers("/*").permitAll()
                            .requestMatchers("/utilisateur/inscription").permitAll()


                            //JE TESTE ICI POUR l'UPLOAD PHOTO
                            .requestMatchers(HttpMethod.GET, "/article/add**").permitAll()
                            .requestMatchers(HttpMethod.POST, "/article/add/**").permitAll()
                            .requestMatchers(HttpMethod.GET, "/article/update/**").permitAll()
                            .requestMatchers(HttpMethod.POST, "/article/update/**").permitAll()
////POUR QUAND JE VEUX TESTER
//                            .requestMatchers(HttpMethod.POST, "/categorie/**").permitAll()
                            .requestMatchers(HttpMethod.GET, "/upload/**").permitAll()
                            .requestMatchers(HttpMethod.POST, "/upload/**").permitAll()
                            .requestMatchers(HttpMethod.GET, "/article/details").permitAll()
                            .requestMatchers(HttpMethod.POST, "/article/details").permitAll()

                            .requestMatchers("/login").permitAll()
                            //donner accès au css
                            .requestMatchers("/css/*").permitAll()
                            //donner accès aux images
                            .requestMatchers("/image/*").permitAll()
                            //Tout ce qui n'est pas spécifié n'est pas accessible
                            .anyRequest().denyAll();
                    //déconnexion de la session automatique après 5 minutes
                }).sessionManagement(session-> session.invalidSessionUrl("/login?expired")).
                //"se souvenir de moi"
                rememberMe(Customizer.withDefaults());

        //gestion automatique du login
        http.formLogin( form -> {
                    //donne l'accès à la page de login à tous
                    form.loginPage("/login").permitAll();
                    //redirige après le login sur la page d'accueil
                    form.defaultSuccessUrl("/");
                }
        );

        http.logout( logout -> {
            //supprimer la session du côté du serveur d'application
            logout.invalidateHttpSession(true)
                    .clearAuthentication(true)
                    //suppression du cookie sur le serveur web
                    .deleteCookies("JSESSIONID")
                    //déterminer la page à utiliser pour le logout
                    .logoutUrl("/logout")
                    //redirige après le logout sur la page d'accueil
                    .logoutSuccessUrl("/")
                    .permitAll();
        });

        return http.build();
    }



}

