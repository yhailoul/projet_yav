package fr.eni.projetyav.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfiguration {


        //configuration de l'utilisation de la base de donnée pour se connecter

        //Rien à changer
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
            http
                    //  déconnexion automatique suite à 5 min d'inactivité
                    .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                            .maximumSessions(1)
                            .maxSessionsPreventsLogin(false)
                            .expiredUrl("/login?expired")
                    ).
                     //gestion des autorisations
                    authorizeHttpRequests(auth -> {
                //autoriser l'accès à la liste des glaces aux employés
                //accès au chemin /icecream en Get pour les employés
                auth.
                        /* les changements sont ici le reste ne changent pas, car il n'y a pas de raison
                         *********************************************    */

                                requestMatchers(HttpMethod.GET, "/astronauts").hasRole("EMPLOYE")
                        /*accès au chemin /icecream/add en Get pour les admins */
                        .requestMatchers(HttpMethod.GET, "/astronauts/add").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/missions").hasRole("EMPLOYE")
                        /*accès au chemin /icecream/add en Get pour les admins */
                        .requestMatchers(HttpMethod.GET, "/missions/add").hasRole("ADMIN")

                        /* *********************************************
                         jusqu'à là */

                        //donne à tous la permission sur la page d'accueil
                        .requestMatchers("/*").permitAll()
                        //donner accès au css
                        .requestMatchers("/css/*").permitAll()
                        //donner accès aux images
                        .requestMatchers("/image/*").permitAll()
                        //Tout ce qui n'est pas spécifié n'est pas accessible
                        .anyRequest().denyAll();
            });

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

        //pour hashage du mot de passe
        @Bean
    public PasswordEncoder passwordEncoder(){
            return new BCryptPasswordEncoder();
        }

    }
