package com.obracheck.config;

import com.obracheck.config.model.Obra;
import com.obracheck.repository.ObraRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/** Adds clearly fictional sample projects to an empty database for local evaluation. */
@Component
public class DemoDataInitializer implements CommandLineRunner {

    private final ObraRepository obraRepository;

    public DemoDataInitializer(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    @Override
    public void run(String... args) {
        if (obraRepository.count() > 0) {
            return;
        }

        obraRepository.saveAll(List.of(
                criarObra(
                        "Reforma da Escola Municipal Maria Antonieta",
                        "DADOS FICTÍCIOS PARA DEMONSTRAÇÃO: reforma das salas, instalações elétricas e acessibilidade.",
                        "Av. Conselheiro Aguiar, 1420", "Boa Viagem", "Em andamento",
                        "Educação", 75.0, LocalDate.of(2025, 2, 1),
                        LocalDate.of(2026, 12, 31), "Secretaria de Educação"),
                criarObra(
                        "Pavimentação e Drenagem da Rua das Ninfas",
                        "DADOS FICTÍCIOS PARA DEMONSTRAÇÃO: pavimentação e implantação de drenagem pluvial.",
                        "Rua das Ninfas, s/n", "Boa Vista", "Planejada",
                        "Infraestrutura", 0.0, LocalDate.of(2026, 9, 1),
                        LocalDate.of(2027, 4, 30), "URB Recife"),
                criarObra(
                        "Construção da Unidade de Saúde da Família",
                        "DADOS FICTÍCIOS PARA DEMONSTRAÇÃO: construção de unidade de atenção básica à saúde.",
                        "Av. Dois Rios, 890", "Ibura", "Suspensa",
                        "Saúde", 30.0, LocalDate.of(2025, 11, 15),
                        LocalDate.of(2027, 6, 30), "Secretaria de Saúde"),
                criarObra(
                        "Requalificação da Praça do Parque da Jaqueira",
                        "DADOS FICTÍCIOS PARA DEMONSTRAÇÃO: recuperação dos caminhos, bancos e áreas verdes.",
                        "Rua do Futuro, 959", "Jaqueira", "Concluída",
                        "Meio Ambiente", 100.0, LocalDate.of(2026, 1, 10),
                        LocalDate.of(2026, 9, 30), "Emlurb")
        ));
    }

    private Obra criarObra(String nome, String descricao, String endereco, String bairro,
                           String status, String tipo, Double percentual,
                           LocalDate inicio, LocalDate previsao, String orgao) {
        Obra obra = new Obra();
        obra.setNome(nome);
        obra.setDescricao(descricao);
        obra.setEndereco(endereco);
        obra.setBairro(bairro);
        obra.setStatus(status);
        obra.setTipoObra(tipo);
        obra.setPercentualConclusao(percentual);
        obra.setDataInicio(inicio);
        obra.setPrevisaoConclusao(previsao);
        obra.setOrgaoResponsavel(orgao);
        return obra;
    }
}
