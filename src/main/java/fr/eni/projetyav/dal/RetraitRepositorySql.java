package fr.eni.projetyav.dal;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Profile("dev")
@Repository
public class RetraitRepositorySql {
}
