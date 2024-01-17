package de.hbrs.inf_se2_wise23_teamname_not_found.it;

import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;


@ActiveProfiles("local")
@Rollback(false)
@TestPropertySource(
        properties = {
                "spring.datasource.url=jdbc:h2:mem:testdb;INIT=CREATE SCHEMA IF NOT EXISTS dbs_se2\\\\;SET SCHEMA dbs_se2;",
                "spring.jpa.properties.hibernate.default_schema=dbs_se2"
        }
)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ITEntitiesRepositoryH2 extends ITEntitiesRepository {

}
