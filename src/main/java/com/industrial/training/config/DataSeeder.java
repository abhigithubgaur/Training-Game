package com.industrial.training.config;

import com.industrial.training.model.CatalogItem;
import com.industrial.training.repository.CatalogItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initCatalog(CatalogItemRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new CatalogItem("COMPONENT", "Dummy Seal", "/images/dummy-seal.png", "Seals unused connector cavities against moisture and dust."));
                repo.save(new CatalogItem("COMPONENT", "PVC Cap", "/images/pvc-cap.png", "Protective vinyl cap for terminal ends and ports."));
                repo.save(new CatalogItem("COMPONENT", "6 Pole Red Connector", "/images/six-pole-red-connector.png", "6-way red multi-pin automotive wire harness connector."));
                repo.save(new CatalogItem("COMPONENT", "Slit Sleeve", "/images/slit-sleeve.png", "Split corrugated conduit for easy wire bundle routing."));
                repo.save(new CatalogItem("COMPONENT", "ECU Connector", "/images/ecu-connector.png", "High-density Electronic Control Unit harness plug."));
                repo.save(new CatalogItem("COMPONENT", "PVC Tape", "/images/pvc-tape.png", "Insulating and bundling polyvinyl chloride electrical tape."));
                repo.save(new CatalogItem("COMPONENT", "Clamp", "/images/clamp.png", "Mounting clip/clamp securing harness to chassis."));
                repo.save(new CatalogItem("COMPONENT", "Ring Terminal", "/images/ring-terminal.png", "Circular crimp lug for bolted ground or stud connections."));
                repo.save(new CatalogItem("COMPONENT", "Unslit Sleeve", "/images/unslit-sleeve.png", "Continuous closed corrugated sleeve for extra protection."));
                repo.save(new CatalogItem("COMPONENT", "Transparent Cap", "/images/transparent-cap.png", "Clear protective cover allowing visual inspection."));
                repo.save(new CatalogItem("COMPONENT", "Joint Crimping", "/images/joint-crimping.png", "Splice crimp joint joining multiple wire conductors."));
                repo.save(new CatalogItem("COMPONENT", "Grommet", "/images/grommet.png", "Rubber bulkhead grommet protecting wires through panels."));

                repo.save(new CatalogItem("DEFECT", "High Core", "/images/high-core.png", "Conductor strands protrude too far forward into the crimp barrel/contact zone."));
                repo.save(new CatalogItem("DEFECT", "Low Insulation", "/images/low-insulation.png", "Wire insulation falls short of the insulation crimp wings, exposing bare strands."));
            }
        };
    }
}
