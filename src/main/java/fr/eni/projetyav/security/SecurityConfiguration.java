package fr.eni.projetyav.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
//@EnableWebSecurity
public class SecurityConfiguration {

    //Rien à changer
    @Bean
    UserDetailsManager userDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager jdbc = new JdbcUserDetailsManager(dataSource);

            //détermine quelle information utiliser pour la connexion
            //requête à utiliser pour l'utilisateur
            jdbc.setUsersByUsernameQuery("select pseudo, mot_de_passe, actif from utilisateur where pseudo = ?");

            //requête utiliser pour le role
            jdbc.setAuthoritiesByUsernameQuery("select pseudo, administrateur from utilisateur where pseudo = ?");

        return jdbc;
    }

    //mise en place de la gestion des droits en fonction des pages affichées
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, UserDetailsManager userDetailsManager) throws Exception {
        //c'est ici que l'on va autoriser les chemins en fonction des utilisateurs
        http
                .authorizeHttpRequests(auth -> {
                    //autoriser l'accès à la liste des glaces aux employés
                    //accès au chemin /icecream en Get pour les employés
                    auth
                            /* les changements sont ici le reste ne changent pas, car il n'y a pas de raison
                             *********************************************    */
                            //utilisateurs (ajouter l'élimination permanente des utilisateurs pour l'admin
                            .requestMatchers(HttpMethod.GET, "/utilisateur/profil").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/modificationProfil").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/delete").hasRole("USER")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers/profil").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/allUsers/delete").hasRole("ADMIN")
                            //Catégorie
//                            .requestMatchers(HttpMethod.GET,"/categorie").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/categorie/add").hasAnyRole("USER","ADMIN")
                            //Article

                            .requestMatchers(HttpMethod.GET,"/utilisateur/article/view").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/article/add").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.POST,"/utilisateur/article/add").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/article/create").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.POST,"/utilisateur/article/create").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/article/delete").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.POST,"/utilisateur/article/delete").hasAnyRole("USER","ADMIN")
                            .requestMatchers(HttpMethod.GET,"/utilisateur/mesVente").hasAnyRole("USER","ADMIN")




                            .requestMatchers(HttpMethod.POST,"/utilisateur/register").permitAll()
                            .requestMatchers(HttpMethod.POST,"/utilisateur/update").hasAnyRole("USER","ADMIN")


                            /* *********************************************
                             jusqu'à là */

                            //donne à tous la permission sur la page d'accueil
                            .requestMatchers("/*").permitAll()
                            .requestMatchers("/utilisateur/inscription").permitAll()
                            .requestMatchers("/login").permitAll()
                            //donner accès au css
                            .requestMatchers("/css/*").permitAll()
                            //donner accès au js
                            .requestMatchers("/js/*").permitAll()
                            //donner accès aux images
                            .requestMatchers("/image/*").permitAll()
                            .requestMatchers("/categorie").permitAll()
                            .requestMatchers("/article/details").permitAll()
                            //Tout ce qui n'est pas spécifié n'est pas accessible
                            .anyRequest().denyAll();

                    //déconnexion de la session automatique après 5 minutes
                }).sessionManagement(session-> session.invalidSessionUrl("/login?expired"));

        //gestion automatique du login
        http.formLogin(form -> {
                    form.loginPage("/login")
                            .permitAll()
                            .defaultSuccessUrl("/");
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
        // REMEMBER ME

        http.rememberMe(remember -> {remember.
                key("uniqueAndSecret").tokenValiditySeconds(1209600)
                .userDetailsService(userDetailsManager);
        });

        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
