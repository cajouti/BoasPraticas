package br.com.etec.BoasPraticas.config;

import br.com.etec.BoasPraticas.model.Conceito;
import br.com.etec.BoasPraticas.repository.ConceitoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CargaInicial {

    @Bean
    CommandLineRunner iniciarBanco(ConceitoRepository repository) {
        return args -> {
            // Só insere se a tabela estiver vazia (evita duplicar ao reiniciar)
            if (repository.count() == 0) {
                Conceito c1 = new Conceito();
                c1.setTitulo("Responsabilidade Única (SRP)");
                c1.setCategoria("Clean Code / SOLID");
                c1.setDescricao("Uma classe deve ter apenas um motivo para mudar, mantendo o código modular e fácil de testar.");

                Conceito c2 = new Conceito();
                c2.setTitulo("Chave Primária e Estrangeira");
                c2.setCategoria("MER / Banco de Dados");
                c2.setDescricao("Garantem a integridade referencial entre tabelas no MySQL, evitando registros órfãos.");

                Conceito c3 = new Conceito();
                c3.setTitulo("DTO (Data Transfer Object)");
                c3.setCategoria("API REST");
                c3.setDescricao("Padrão usado para trafegar apenas os dados necessários entre o Frontend e o Backend, protegendo a Entidade.");

                repository.save(c1);
                repository.save(c2);
                repository.save(c3);
            }
        };
    }
}
